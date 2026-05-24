# Examples、Encoding、Media Types

OpenAPI ではメディアタイプごとに schema と example を分けられます。

## メディアタイプ例

- `application/json`
- `application/problem+json`
- `application/x-www-form-urlencoded`
- `multipart/form-data`
- `text/csv`
- `application/octet-stream`

## Example と Examples

単一例なら `example`、複数例なら `examples` を使います。再利用したい例は `components.examples` に置きます。
