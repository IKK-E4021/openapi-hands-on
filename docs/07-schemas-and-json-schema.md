# Schemas と JSON Schema

OpenAPI 3.1 以降の Schema Object は JSON Schema 2020-12 と整合する方向に変わりました。OpenAPI 3.2.0 でも schema の表現力は重要な学習ポイントです。

## よく使うキーワード

- `type`
- `properties`
- `required`
- `items`
- `enum`
- `const`
- `oneOf`
- `anyOf`
- `allOf`
- `not`
- `format`
- `pattern`
- `minimum`
- `maximum`
- `minLength`
- `maxLength`
- `additionalProperties`
- `unevaluatedProperties`
- `$ref`
- `$defs`

## Nullable

OpenAPI 3.1 以降では `nullable: true` ではなく、JSON Schema と同じように `type` に `null` を含めます。

```yaml
type:
  - string
  - 'null'
```
