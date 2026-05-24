# Callbacks、Links、Webhooks

OpenAPI は単純な同期 HTTP API だけでなく、非同期的な API ワークフローも一部表現できます。

## Callbacks

Callback は、API 呼び出し後にサーバーからクライアント指定 URL へ呼び返す処理を表します。

## Links

Link は、あるレスポンスから次に呼べる操作への関係を表します。

## Webhooks

Webhook は、API 提供者が利用者側に送るイベントを表します。トップレベルの `webhooks` に定義できます。
