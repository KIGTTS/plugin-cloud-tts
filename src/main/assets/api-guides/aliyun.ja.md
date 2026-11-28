# Alibaba Cloud · 音声合成

![サービスを有効化して認証情報を入力し、KIGTTS で確認する](setup-flow)

## サービスを有効にして認証情報を取得

**Intelligent Speech Interaction（ISI）**を有効にし、プロジェクトを作成して `AppKey` を取得します。RAM で `CreateToken` 権限のある `AccessKey ID` と `AccessKey Secret` を作成します。プラグインがこれらを使い、一時トークンを取得します。

[サービスのコンソール](https://nls-portal.console.aliyun.com/) · [公式の設定ガイド](https://help.aliyun.com/zh/isi/getting-started/start-here)

## KIGTTS に接続

クラウド音声合成プラグインの設定を開き、このサービスのアカウントを追加して有効にします。音声パックを作成し、音声を追加します。

**入力する認証情報** · `AppKey` · `AccessKey ID` · `AccessKey Secret`

プロジェクトで**音声合成**を有効にします。既定の上海公開 URL は `https://nls-gateway-cn-shanghai.aliyuncs.com/stream/v1/tts` です。REST API の音声一覧にある `xiaoyun` などの音声 ID を入力します。

[API リファレンス](https://help.aliyun.com/zh/isi/user-guide/restful-api-3)

## 動作確認

KIGTTS の読み上げ設定でクラウド音声合成と追加した音声を選びます。短い文を入力して読み上げます。

## 接続できないとき

認証に失敗した場合は、キーのアカウント、サービスの利用権限、URL、リージョンを確認します。上限に達した場合はコンソールで使用状況を確認します。画面キャプチャや共有ファイル、問い合わせにキーを含めないでください。
