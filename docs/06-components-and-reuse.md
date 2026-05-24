# Components と Reuse

`components` は再利用可能な部品を置く場所です。

## 主な components

- `schemas`
- `responses`
- `parameters`
- `examples`
- `requestBodies`
- `headers`
- `securitySchemes`
- `links`
- `callbacks`
- `pathItems`

## `$ref`

`$ref` を使うと、同じ定義を複数箇所から参照できます。

```yaml
schema:
  $ref: '#/components/schemas/Pet'
```
