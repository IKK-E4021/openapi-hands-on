# Validation、Mock、Codegen

OpenAPI はツールと組み合わせて価値が出ます。このリポジトリでは npm ではなく Docker image だけを使います。

## このリポジトリで使うツール

- Redocly CLI: lint、validate、bundle
- Swagger UI: ドキュメント表示
- Swagger Editor: ブラウザ上の編集と preview

## コマンド

```bash
sh tools/sync-runtime.sh
docker compose run --rm redocly lint openapi.yaml
docker compose up swagger-ui
docker compose up swagger-editor
```

## 追加で試したいツール

- OpenAPI Generator
- Kiota
- Schemathesis
- Dredd
