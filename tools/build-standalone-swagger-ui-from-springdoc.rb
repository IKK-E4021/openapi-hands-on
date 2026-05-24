#!/usr/bin/env ruby
# frozen_string_literal: true

require "json"
require "yaml"
require "fileutils"
require "date"
require "net/http"
require "uri"

ROOT = File.expand_path("..", __dir__)
SPEC_SOURCE = ARGV.fetch(0, "http://127.0.0.1:8082/v3/api-docs.yaml")
OUT_PATH = File.expand_path(ARGV.fetch(1, File.join(ROOT, "dist", "swagger-ui-from-java.html")), ROOT)
ASSET_BASE_URL = ARGV.fetch(2, "http://127.0.0.1:8082/swagger-ui")

def read_source(source)
  uri = URI(source)
  return File.read(File.expand_path(source, ROOT)) unless uri.is_a?(URI::HTTP)

  response = Net::HTTP.get_response(uri)
  abort "failed to fetch #{source}: #{response.code} #{response.message}" unless response.is_a?(Net::HTTPSuccess)

  response.body
rescue URI::InvalidURIError
  File.read(File.expand_path(source, ROOT))
end

def fetch_asset(base_url, filename)
  uri = URI("#{base_url}/#{filename}")
  response = Net::HTTP.get_response(uri)
  abort "failed to fetch #{uri}: #{response.code} #{response.message}" unless response.is_a?(Net::HTTPSuccess)

  response.body.force_encoding(Encoding::UTF_8)
end

def pointer_value(document, ref)
  ref.delete_prefix("#/").split("/").reduce(document) do |node, token|
    key = token.gsub("~1", "/").gsub("~0", "~")
    node.fetch(key)
  end
end

def expand_internal_refs(node, document, stack = [])
  case node
  when Array
    node.map { |item| expand_internal_refs(item, document, stack) }
  when Hash
    ref = node["$ref"]
    if ref&.start_with?("#/")
      abort "circular $ref detected: #{(stack + [ref]).join(' -> ')}" if stack.include?(ref)

      resolved = expand_internal_refs(Marshal.load(Marshal.dump(pointer_value(document, ref))), document, stack + [ref])
      siblings = node.reject { |key, _| key == "$ref" }
      return resolved.merge(expand_internal_refs(siblings, document, stack)) if resolved.is_a?(Hash)

      return resolved
    end

    node.transform_values { |value| expand_internal_refs(value, document, stack) }
  else
    node
  end
end

spec = YAML.safe_load(read_source(SPEC_SOURCE), permitted_classes: [Date, Time], aliases: true)
expanded_spec = expand_internal_refs(spec, spec)
spec_json = JSON.pretty_generate(expanded_spec).gsub("</", '<\/')
css = fetch_asset(ASSET_BASE_URL, "swagger-ui.css")
bundle_js = fetch_asset(ASSET_BASE_URL, "swagger-ui-bundle.js")
preset_js = fetch_asset(ASSET_BASE_URL, "swagger-ui-standalone-preset.js")
title = spec.fetch("info", {}).fetch("title", "Swagger UI")

html = <<~HTML
  <!doctype html>
  <html lang="ja">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>#{title}</title>
    <style>
  #{css}
    </style>
  </head>
  <body>
    <div id="swagger-ui"></div>
    <script>
  #{bundle_js}
    </script>
    <script>
  #{preset_js}
    </script>
    <script type="application/json" id="openapi-spec">
  #{spec_json}
    </script>
    <script>
      window.onload = function () {
        const spec = JSON.parse(document.getElementById("openapi-spec").textContent);

        window.ui = SwaggerUIBundle({
          spec: spec,
          dom_id: "#swagger-ui",
          deepLinking: true,
          supportedSubmitMethods: [],
          defaultModelsExpandDepth: -1,
          presets: [
            SwaggerUIBundle.presets.apis,
            SwaggerUIStandalonePreset
          ],
          plugins: [
            SwaggerUIBundle.plugins.DownloadUrl
          ],
          layout: "StandaloneLayout"
        });
      };
    </script>
  </body>
  </html>
HTML

FileUtils.mkdir_p(File.dirname(OUT_PATH))
File.write(OUT_PATH, html)
puts "generated #{OUT_PATH}"
