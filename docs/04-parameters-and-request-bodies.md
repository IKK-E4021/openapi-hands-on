# Parameters と Request Bodies

OpenAPI では、URL、ヘッダー、Cookie に入る値を `parameters`、HTTP ボディに入る値を `requestBody` で表現します。

## Parameter の場所

- `path`: `/users/{userId}` のようなパス変数
- `query`: `?limit=20` のようなクエリ
- `header`: `X-Request-Id` などの HTTP ヘッダー
- `cookie`: Cookie 値

## Request Body

`requestBody` は `content` の下にメディアタイプごとの schema を定義します。

```yaml
requestBody:
  required: true
  content:
    application/json:
      schema:
        $ref: '#/components/schemas/CreatePetRequest'
```

## ファイルアップロード

```yaml
multipart/form-data:
  schema:
    type: object
    properties:
      file:
        type: string
        format: binary
```
