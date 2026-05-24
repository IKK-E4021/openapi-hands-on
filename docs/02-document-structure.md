# OpenAPI ドキュメントの構造

最小構成は `openapi`、`info`、`paths` です。

```yaml
openapi: 3.2.0
info:
  title: Example API
  version: 1.0.0
paths: {}
```

## 主要トップレベルフィールド

- `openapi`: OpenAPI Specification のバージョン
- `info`: API のタイトル、説明、バージョン、ライセンス、連絡先
- `servers`: API サーバーの URL
- `paths`: HTTP パスと操作
- `webhooks`: 外部から呼び出されるイベント入口
- `components`: 再利用可能な部品
- `security`: API 全体の認証要件
- `tags`: 操作の分類
- `externalDocs`: 外部ドキュメント

## YAML と JSON

OpenAPI は YAML でも JSON でも記述できます。人間が編集する場合は YAML が読みやすく、機械処理や生成物としては JSON もよく使われます。
