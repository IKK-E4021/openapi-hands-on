#!/usr/bin/env ruby
# frozen_string_literal: true

require "json"
require "yaml"
require "fileutils"
require "open3"

ROOT = File.expand_path("..", __dir__)
SPEC_PATH = File.join(ROOT, "specs", "openapi.yaml")
OUT_DIR = File.join(ROOT, "dist")
OUT_PATH = File.join(OUT_DIR, "swagger-ui-standalone.html")

ASSETS = {
  css: "/usr/share/nginx/html/swagger-ui.css",
  bundle_js: "/usr/share/nginx/html/swagger-ui-bundle.js",
  preset_js: "/usr/share/nginx/html/swagger-ui-standalone-preset.js"
}.freeze

def docker_asset(path)
  command = ["docker", "compose", "exec", "-T", "swagger-ui", "cat", path]
  output, status = Open3.capture2e(*command, chdir: ROOT)
  abort "failed to read #{path} from swagger-ui container:\n#{output}" unless status.success?

  output
end

spec_json = JSON.pretty_generate(YAML.load_file(SPEC_PATH))
css = docker_asset(ASSETS.fetch(:css))
bundle_js = docker_asset(ASSETS.fetch(:bundle_js))
preset_js = docker_asset(ASSETS.fetch(:preset_js))

html = <<~HTML
  <!doctype html>
  <html lang="ja">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>#{YAML.load_file(SPEC_PATH).fetch("info").fetch("title")}</title>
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

FileUtils.mkdir_p(OUT_DIR)
File.write(OUT_PATH, html)
puts "generated #{OUT_PATH}"
