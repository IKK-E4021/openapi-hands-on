# OpenAPI 全体像

OpenAPI は HTTP API の契約を機械可読に記述する仕様です。人間向けドキュメントだけでなく、バリデーション、モック、SDK 生成、サーバースタブ生成、テスト、API ゲートウェイ設定、LLM 用ツール定義などに利用できます。

## OpenAPI でできること

- API ドキュメントを生成する
- リクエストとレスポンスを検証する
- モックサーバーを立てる
- クライアント SDK を生成する
- サーバースタブを生成する
- API テストを契約から作る
- 認証方式を明示する
- エラー形式を標準化する
- Webhook や Callback を表現する
- API の変更差分をレビューする
- API Gateway や Developer Portal と連携する
- LLM が呼び出せるツール仕様として使う

## Swagger との関係

Swagger は元々 API 仕様の名前でしたが、現在の仕様名は OpenAPI Specification です。Swagger という名前は、Swagger UI、Swagger Editor、Swagger Codegen などのツール名としてよく使われます。

## このリポジトリの方針

最新仕様の v3.2.0 を中心に学びます。ただし、現場では v3.0.x や v3.1.x のツールも多いため、バージョン差分も別章で扱います。
