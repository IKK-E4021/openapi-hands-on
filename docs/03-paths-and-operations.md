# Paths と Operations

`paths` は API の URL パスを定義します。各パスの中に `get`、`post`、`put`、`patch`、`delete` などの Operation を置きます。

## Operation で書けること

- `operationId`: コード生成や参照で使う一意な名前
- `summary`: 短い説明
- `description`: 詳細説明
- `tags`: 分類
- `parameters`: パス、クエリ、ヘッダー、Cookie パラメータ
- `requestBody`: リクエストボディ
- `responses`: レスポンス定義
- `callbacks`: 非同期コールバック
- `security`: 操作単位の認証
- `deprecated`: 非推奨フラグ

## パスパラメータ

```yaml
/pets/{petId}:
  get:
    operationId: getPet
    parameters:
      - name: petId
        in: path
        required: true
        schema:
          type: string
```
