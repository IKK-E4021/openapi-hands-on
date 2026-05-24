# バージョン差分と移行

## Swagger 2.0 / OpenAPI 2.0

- `swagger: '2.0'`
- `definitions` に schema を置く
- `host`、`basePath`、`schemes` を使う
- request body は `parameters` の `in: body`

## OpenAPI 3.0

- `openapi: 3.0.x`
- `components` が導入された
- `requestBody` が導入された
- `servers` が導入された
- `oneOf`、`anyOf`、`allOf` などが使いやすくなった

## OpenAPI 3.1

- JSON Schema 2020-12 との整合性が大きく改善された
- `nullable` ではなく `type: ['string', 'null']` のように書ける
- トップレベル `webhooks` が追加された

## OpenAPI 3.2

- 3.1 からの進化版として扱う
- 新しい仕様やツール対応状況は必ず公式仕様と利用ツールの対応表を確認する
