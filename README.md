# OpenAPI Swagger Lab

OpenAPI 3.2 を Docker だけで学ぶためのハンズオンリポジトリです。

このリポジトリでは、OpenAPI Specification v3.2.0 に絞って、API 設計、ドキュメント表示、バリデーション、Components、Security、Callbacks、Links、Webhooks などを段階的に学びます。

## 目標

- OpenAPI の仕様ファイルを読めるようになる
- YAML/JSON で API 契約を設計できるようになる
- Schema Object と JSON Schema の関係を理解する
- 認証、エラー、ページング、ファイルアップロード、Webhook などの実務パターンを表現できるようになる
- Docker だけで lint、preview、editor を使えるようになる

## リポジトリ構成

```text
.
├── docs/                    # 学習ノート
├── exercises/               # 演習
├── examples/                # テーマ別サンプル
├── spring-boot-java/        # Java 21 / Spring Boot 4 実装 SSoT サンプル
├── spring-boot-kotlin/      # Kotlin / Java 21 / Spring Boot 4 実装 SSoT サンプル
├── specs/                   # 完成版・比較用 OpenAPI 定義
├── tools/                   # 補助メモ
└── docker-compose.yml       # Redocly CLI / Swagger UI / Swagger Editor
```

## はじめかた

Docker image を取得します。

```bash
docker compose pull
```

Docker から読める場所に OpenAPI 定義を同期します。

```bash
sh tools/sync-runtime.sh
```

OpenAPI 定義を検証します。

```bash
docker compose run --rm redocly lint openapi.yaml
```

Swagger UI を単一 HTML として生成します。

```bash
ruby tools/build-standalone-swagger-ui.rb
```

生成物:

- `dist/swagger-ui-standalone.html`

Spring Boot が生成する OpenAPI YAML から単一 HTML を生成する場合は、Java アプリを起動した状態で実行します。

```bash
curl -sS -o specs/openapi-generated-from-java.yaml http://127.0.0.1:8082/v3/api-docs.yaml
ruby tools/build-standalone-swagger-ui-from-springdoc.rb specs/openapi-generated-from-java.yaml dist/swagger-ui-from-java.html
```

生成物:

- `dist/swagger-ui-from-java.html`

Swagger UI を起動します。

```bash
docker compose up swagger-ui
```

ブラウザで開きます。

- http://localhost:8080

Swagger Editor を起動します。

```bash
docker compose up swagger-editor
```

ブラウザで開きます。

- http://localhost:8081

## Docker Images

- `redocly/cli`: OpenAPI 3.2 の lint、検証、bundle
- `docker.swagger.io/swaggerapi/swagger-ui`: OpenAPI ドキュメント表示
- `docker.swagger.io/swaggerapi/swagger-editor:latest-unprivileged`: ブラウザ上で OpenAPI を編集

## Docker Desktop のファイル共有について

このリポジトリが macOS の `Documents` 配下にある場合、Docker Desktop が bind mount を拒否することがあります。そのため、このハンズオンでは `tools/sync-runtime.sh` で `/private/tmp/openapi_swagger/specs` に spec をコピーし、コンテナにはそのコピーを read-only mount します。

`specs/openapi.yaml` を編集した後は、もう一度同期してください。

```bash
sh tools/sync-runtime.sh
```

## 学習ロードマップ

0. [OpenAPI 機能マップ](docs/00-capability-map.md)
1. [OpenAPI 全体像](docs/01-overview.md)
2. [OpenAPI ドキュメントの構造](docs/02-document-structure.md)
3. [Paths と Operations](docs/03-paths-and-operations.md)
4. [Parameters と Request Bodies](docs/04-parameters-and-request-bodies.md)
5. [Responses と Errors](docs/05-responses-and-errors.md)
6. [Components と Reuse](docs/06-components-and-reuse.md)
7. [Schemas と JSON Schema](docs/07-schemas-and-json-schema.md)
8. [Security Schemes](docs/08-security.md)
9. [Callbacks、Links、Webhooks](docs/09-async-and-workflows.md)
10. [Examples、Encoding、Media Types](docs/10-examples-and-media-types.md)
11. [Tags、External Docs、Extensions](docs/11-metadata-and-extensions.md)
12. [Validation、Mock、Codegen](docs/12-tooling.md)

## 主要サンプル

- [specs/openapi.yaml](specs/openapi.yaml): 最初に触るハンズオン用 API
- [specs/learning-api.openapi.yaml](specs/learning-api.openapi.yaml): ほぼ全要素を詰め込んだ学習用 API
- [examples/petstore-v3.2/openapi.yaml](examples/petstore-v3.2/openapi.yaml): 小さめの実践サンプル
- [exercises/README.md](exercises/README.md): 演習一覧

## 公式リファレンス

- [OpenAPI Specification](https://spec.openapis.org/oas/)
- [OpenAPI Specification v3.2.0](https://spec.openapis.org/oas/v3.2.0.html)
- [Learn OpenAPI](https://learn.openapis.org/)

## 会社端末への配布

会社端末で確認してもらう場合は、[会社端末向け OpenAPI サンプル導入手順](docs/company-handover-guide.md) を参照してください。

## Spring Boot 実装 SSoT サンプル

Java 21 と Spring Boot 4 で、実装から OpenAPI を生成するサンプルは [spring-boot-java](spring-boot-java) にあります。

VS Code で `spring-boot-java` ディレクトリを開き、`OpenApiLabApplication.java` を実行すると、以下で確認できます。

- Swagger UI: http://localhost:8082/swagger-ui.html
- OpenAPI JSON: http://localhost:8082/v3/api-docs
- OpenAPI YAML: http://localhost:8082/v3/api-docs.yaml

コマンドで起動する場合:

```bash
cd spring-boot-java
./gradlew bootRun
```

Kotlin と Java 21、Spring Boot 4 で同じ構成を確認するサンプルは [spring-boot-kotlin](spring-boot-kotlin) にあります。

VS Code で `spring-boot-kotlin` ディレクトリを開き、`OpenApiLabKotlinApplication.kt` を実行すると、以下で確認できます。

- Swagger UI: http://localhost:8083/swagger-ui.html
- OpenAPI JSON: http://localhost:8083/v3/api-docs
- OpenAPI YAML: http://localhost:8083/v3/api-docs.yaml

コマンドで起動する場合:

```bash
cd spring-boot-kotlin
./gradlew bootRun
```
