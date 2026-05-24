# Spring Boot Kotlin Sample

Kotlin と Java 21、Spring Boot 4 で、実装を SSoT にしながら OpenAPI を生成するサンプルです。

## 使っているもの

- Java 21
- Kotlin
- Spring Boot 4.0.6
- springdoc-openapi 3.0.3
- Gradle Wrapper

## VS Code で起動する

1. VS Code で `spring-boot-kotlin` ディレクトリを開きます。
2. Extension Pack for Java と Kotlin 拡張を入れます。
3. `OpenApiLabKotlinApplication.kt` を開いて実行します。

起動後に以下を開きます。

- Swagger UI: http://localhost:8083/swagger-ui.html
- OpenAPI JSON: http://localhost:8083/v3/api-docs
- OpenAPI YAML: http://localhost:8083/v3/api-docs.yaml
- Health API: http://localhost:8083/health

## コマンドで起動する

```bash
./gradlew bootRun
```

## 設計方針

- Controller は実装だけを書きます。
- API interface に routing と OpenAPI 補足を書きます。
- DTO に型、必須、文字数などの validation を書きます。
- `OpenApiConfig` に API 全体の情報、servers、security schemes を書きます。
- Swagger UI の表示設定は `application.yml` に書きます。
