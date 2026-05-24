# 演習

## Exercise 01: 最小 OpenAPI

`exercises/01-minimal.openapi.yaml` を作り、`GET /health` が `200` を返す API を定義してください。

確認:

```bash
npm run lint
```

## Exercise 02: CRUD API

`GET /tasks`、`POST /tasks`、`GET /tasks/{taskId}`、`PATCH /tasks/{taskId}`、`DELETE /tasks/{taskId}` を定義してください。

学ぶこと:

- path parameter
- query parameter
- request body
- response schema
- reusable components

## Exercise 03: エラー標準化

全操作に `400`、`401`、`404`、`500` の共通レスポンスを追加してください。

## Exercise 04: 認証

Bearer JWT と API Key の両方を定義し、操作ごとに必要な認証を変えてください。

## Exercise 05: ファイルアップロード

`POST /files` で `multipart/form-data` のファイルアップロードを定義してください。

## Exercise 06: Callback

ジョブ作成 API に callback URL を渡し、完了時に呼ばれる callback を定義してください。

## Exercise 07: Webhook

`webhooks` に `task.completed` イベントを定義してください。

## Exercise 08: Codegen

OpenAPI Generator や Kiota を使って好きな言語のクライアントを生成してください。
