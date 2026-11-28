# Microsoft Azure · 音声合成

![サービスを有効化して認証情報を入力し、KIGTTS で確認する](setup-flow)

## サービスを有効にして認証情報を取得

Azure ポータルにログインし、サブスクリプションに Speech リソースを作成します。**キーとエンドポイント**で `Key 1` または `Key 2` とリージョン ID を確認し、いずれかのキーを `Speech Key` に入力します。

[サービスのコンソール](https://portal.azure.com/) · [公式の設定ガイド](https://learn.microsoft.com/azure/ai-services/speech-service/regions)

## KIGTTS に接続

クラウド音声合成プラグインの設定を開き、このサービスのアカウントを追加して有効にします。音声パックを作成し、音声を追加します。

**入力する認証情報** · `Speech Key`

`https://<region>.tts.speech.microsoft.com/cognitiveservices/v1` の `<region>` にリソースのリージョン ID を入れます。音声 ID には `zh-CN-XiaoxiaoNeural` などの `ShortName` を指定します。デプロイ済みのカスタム音声には、デプロイ ID、音声名、専用 URL を使用します。

[API リファレンス](https://learn.microsoft.com/azure/ai-services/speech-service/rest-text-to-speech)

## 動作確認

KIGTTS の読み上げ設定でクラウド音声合成と追加した音声を選びます。短い文を入力して読み上げます。

## 接続できないとき

認証に失敗した場合は、キーのアカウント、サービスの利用権限、URL、リージョンを確認します。上限に達した場合はコンソールで使用状況を確認します。画面キャプチャや共有ファイル、問い合わせにキーを含めないでください。
