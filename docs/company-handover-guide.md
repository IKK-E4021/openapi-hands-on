# 会社端末向け OpenAPI サンプル導入手順

この手順書は、OpenAPI 3.2.0 のサンプル仕様書を会社端末で確認するためのものです。

## 配布物

最低限必要なファイルは次のどちらかです。

### すぐ見るだけの場合

- `dist/swagger-ui-standalone.html`

この HTML には Swagger UI の CSS/JavaScript と OpenAPI 仕様が埋め込まれています。ブラウザで開くだけで仕様書を確認できます。

### 編集・検証もする場合

リポジトリ全体を渡してください。

主なファイル:

- `specs/openapi.yaml`: OpenAPI 3.2.0 のサンプル仕様
- `docker-compose.yml`: Swagger UI / Swagger Editor / Redocly CLI の起動設定
- `tools/sync-runtime.sh`: Docker から読める場所へ設定ファイルを同期するスクリプト
- `tools/build-standalone-swagger-ui.rb`: 単一 HTML を生成するスクリプト
- `dist/swagger-ui-standalone.html`: 配布用の単一 HTML

## 方法1: 単一 HTML で確認する

一番簡単な確認方法です。Docker は不要です。

1. `dist/swagger-ui-standalone.html` を受け取ります。
2. ブラウザで開きます。
3. API 仕様を確認します。

この HTML は閲覧専用です。`Try it out` は無効化されています。

## 方法2: Docker で Swagger UI を起動する

Docker Desktop が利用できる端末向けです。

### 前提

- Docker Desktop がインストールされていること
- `docker compose` が使えること

確認:

```bash
docker compose version
```

### 起動手順

リポジトリのルートで実行します。

```bash
docker compose pull
sh tools/sync-runtime.sh
docker compose up -d swagger-ui
```

ブラウザで開きます。

```text
http://localhost:8080
```

停止:

```bash
docker compose down
```

## 方法3: Swagger Editor で編集する

OpenAPI YAML をブラウザ上で試し書きしたい場合に使います。

```bash
docker compose up -d swagger-editor
```

ブラウザで開きます。

```text
http://localhost:8081
```

`specs/openapi.yaml` の内容をコピーして、Swagger Editor の左側に貼り付けてください。

注意:

- Swagger Editor で編集しても、リポジトリ内の `specs/openapi.yaml` は自動更新されません。
- 残したい変更は `specs/openapi.yaml` に反映してください。

## 方法4: OpenAPI の検証を実行する

Redocly CLI コンテナで OpenAPI 仕様を検証します。

```bash
sh tools/sync-runtime.sh
docker compose run --rm redocly lint openapi.yaml
```

成功時は次のように表示されます。

```text
Woohoo! Your API description is valid.
```

## 単一 HTML を再生成する

`specs/openapi.yaml` を編集したあと、配布用 HTML を作り直す場合は次を実行します。

```bash
sh tools/sync-runtime.sh
docker compose up -d swagger-ui
ruby tools/build-standalone-swagger-ui.rb
```

生成先:

```text
dist/swagger-ui-standalone.html
```

Docker を使わず npm の `swagger-ui-dist` から生成する場合は、次のスクリプトを使います。

```bash
npm install --save-dev swagger-ui-dist
ruby tools/build-standalone-swagger-ui-from-npm.rb
```

AWS CodeBuild で npm 版を使う場合は `buildspec.npm.yml` を指定してください。

## このサンプルで確認できること

- OpenAPI 3.2.0 の基本構造
- `GET /tasks` の query parameter
- `POST /tasks` の request body
- response body の field description
- 複数 response examples
- Bearer 認証の種類分け
- 認証不要 API
- 社内向け API / パートナー向け API / 共有 API の分類
- 共通エラーレスポンス
- Swagger UI の閲覧専用化

## 認証表示について

このサンプルには2種類の Bearer 認証を定義しています。

- `internalIdpBearer`: 社内 IdP が発行する access token
- `partnerIdpBearer`: パートナー IdP が発行する access token

Swagger UI の `Authorize` ボタンは表示されますが、`Try it out` は無効化しています。そのため、この画面は実際に API を呼び出すためではなく、認証方式の定義を確認するための補助表示です。

各 API の summary / description にも、必要な認証方式を明記しています。

## macOS / Docker Desktop の注意

会社端末でリポジトリを `Documents` 配下に置いた場合、Docker Desktop のファイル共有設定により bind mount が拒否されることがあります。

このリポジトリでは、その問題を避けるために `tools/sync-runtime.sh` で次の場所へファイルを同期します。

```text
/private/tmp/openapi_swagger
```

`specs/openapi.yaml` を編集した後は、必ず再同期してください。

```bash
sh tools/sync-runtime.sh
```

## トラブルシュート

### Swagger UI に変更が反映されない

次を実行してください。

```bash
sh tools/sync-runtime.sh
docker compose restart swagger-ui
```

ブラウザ側はハードリロードしてください。

### 日本語が文字化けする

このリポジトリでは Swagger UI の nginx 設定で UTF-8 を明示しています。

確認:

```bash
curl -I http://localhost:8080/openapi.yaml
```

次のように表示されれば正常です。

```text
Content-Type: text/plain; charset=utf-8
```

### Docker が起動しない

Docker Desktop が起動しているか確認してください。

```bash
docker compose ps
```

### Redocly lint が失敗する

エラー行を確認し、`specs/openapi.yaml` を修正してください。修正後は再同期してから再実行します。

```bash
sh tools/sync-runtime.sh
docker compose run --rm redocly lint openapi.yaml
```

## 推奨する渡し方

まずは次の2つを渡すのがおすすめです。

- `dist/swagger-ui-standalone.html`
- `specs/openapi.yaml`

相手が Docker で編集・検証したい場合だけ、リポジトリ全体を渡してください。
