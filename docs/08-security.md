# Security Schemes

OpenAPI では `components.securitySchemes` で認証方式を定義し、`security` で適用します。

## 表現できる認証方式

- API Key
- HTTP Basic
- HTTP Bearer
- OAuth 2.0
- OpenID Connect
- Mutual TLS

## 例

```yaml
components:
  securitySchemes:
    bearerAuth:
      type: http
      scheme: bearer
      bearerFormat: JWT

security:
  - bearerAuth: []
```
