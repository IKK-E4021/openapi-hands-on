# OpenAPI 機能マップ

OpenAPI で表現・実現できることを俯瞰するための一覧です。細部は公式仕様を読み、ここでは「何を学べばよいか」を掴みます。

## API 契約

- API の名前、説明、バージョン、ライセンス、連絡先を定義する
- 本番、検証、ローカルなど複数 server を定義する
- server URL に変数を持たせる
- パス、HTTP メソッド、操作 ID、説明を定義する
- deprecated な操作を示す
- API 全体・操作単位の認証要件を定義する

## 入力

- path parameter を定義する
- query parameter を定義する
- header parameter を定義する
- cookie parameter を定義する
- JSON request body を定義する
- form-urlencoded body を定義する
- multipart file upload を定義する
- media type ごとに schema を変える
- parameter serialization を指定する
- required、default、enum、example を指定する

## 出力

- HTTP status code ごとの response を定義する
- response headers を定義する
- JSON、CSV、binary など複数 media type を定義する
- 共通 error response を再利用する
- Problem Details 形式を定義する
- response から次の operation への link を定義する

## Schema

- object、array、string、number、integer、boolean、null を表現する
- required properties を定義する
- min/max、pattern、format などの制約を定義する
- enum、const を定義する
- oneOf、anyOf、allOf、not を使う
- nullable を JSON Schema 形式で表現する
- readOnly、writeOnly を定義する
- additionalProperties、unevaluatedProperties を制御する
- recursive schema や `$defs` を扱う

## 再利用

- schemas を components に置く
- parameters を components に置く
- responses を components に置く
- requestBodies を components に置く
- examples を components に置く
- headers、links、callbacks、pathItems を components に置く
- `$ref` でファイル内外の定義を参照する

## 認証・認可

- API Key を定義する
- HTTP Basic を定義する
- HTTP Bearer JWT を定義する
- OAuth 2.0 flows と scopes を定義する
- OpenID Connect Discovery URL を定義する
- Mutual TLS を定義する
- 操作ごとに必要 scope を変える

## 非同期・ワークフロー

- callback URL に対する callback request を定義する
- webhook event をトップレベルで定義する
- response link で次に呼ぶ操作を示す
- long-running job の `202 Accepted` パターンを表現する

## ドキュメント体験

- tags で分類する
- Markdown description を書く
- externalDocs を設定する
- examples を複数用意する
- summary と description を使い分ける
- specification extension `x-*` でツール固有情報を足す

## ツール連携

- lint する
- HTML ドキュメントを生成する
- API mock server を起動する
- SDK を生成する
- server stub を生成する
- contract test を実行する
- API 差分を検出する
- CI で仕様の破壊的変更を検出する
