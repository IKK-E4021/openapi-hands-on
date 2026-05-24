#!/usr/bin/env sh
set -eu

runtime_dir="${OPENAPI_SPEC_DIR:-/private/tmp/openapi_swagger/specs}"
swagger_ui_dir="${OPENAPI_RUNTIME_DIR:-/private/tmp/openapi_swagger}/swagger-ui"

mkdir -p "$runtime_dir"
mkdir -p "$swagger_ui_dir"
cp specs/openapi.yaml "$runtime_dir/openapi.yaml"
cp specs/learning-api.openapi.yaml "$runtime_dir/learning-api.openapi.yaml"
cp docker/swagger-ui/default.conf.template "$swagger_ui_dir/default.conf.template"

printf 'synced specs to %s\n' "$runtime_dir"
printf 'synced swagger-ui config to %s\n' "$swagger_ui_dir"
