#!/usr/bin/env ruby
# frozen_string_literal: true

require "json"
require "yaml"
require "fileutils"
require "open3"

ROOT = File.expand_path("..", __dir__)
SPEC_PATH = File.expand_path(ARGV.fetch(0, File.join(ROOT, "specs", "openapi.yaml")), ROOT)
OUT_DIR = File.join(ROOT, "dist")
OUT_PATH = File.expand_path(ARGV.fetch(1, File.join(OUT_DIR, "swagger-ui-standalone.html")), ROOT)

def node_eval(script)
  output, status = Open3.capture2e("node", "-e", script, chdir: ROOT)
  abort "node command failed:\n#{output}" unless status.success?

  output.strip
end

swagger_ui_dist = node_eval("process.stdout.write(require('swagger-ui-dist').getAbsoluteFSPath())")

def read_asset(base_dir, filename)
  path = File.join(base_dir, filename)
  abort "missing asset: #{path}" unless File.file?(path)

  File.read(path)
end

spec = YAML.load_file(SPEC_PATH)
spec_json = JSON.pretty_generate(spec)
css = read_asset(swagger_ui_dist, "swagger-ui.css")
bundle_js = read_asset(swagger_ui_dist, "swagger-ui-bundle.js")
preset_js = read_asset(swagger_ui_dist, "swagger-ui-standalone-preset.js")

html = <<~HTML
  <!doctype html>
  <html lang="ja">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>#{spec.fetch("info").fetch("title")}</title>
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
