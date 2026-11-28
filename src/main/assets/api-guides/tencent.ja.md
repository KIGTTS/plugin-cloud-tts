# Tencent Cloud · 音声合成

![サービスを有効化して認証情報を入力し、KIGTTS で確認する](setup-flow)

## サービスを有効にして認証情報を取得

Tencent Cloud にログインして本人確認を済ませます。対象の音声サービスを有効にし、API キー管理で利用権限のあるキーを作成します。`SecretId` と `SecretKey` を控えてください。

[サービスのコンソール](https://console.cloud.tencent.com/cam/capi)

## KIGTTS に接続

クラウド音声合成プラグインの設定を開き、このサービスのアカウントを追加して有効にします。音声パックを作成し、音声を追加します。

**入力する認証情報** · `SecretId` · `SecretKey`

**音声合成**を有効にし、サービス URL は `https://tts.tencentcloudapi.com` のままにします。基本音声合成の一覧から利用可能な数値の `VoiceType` を指定します。一文クローン音声を利用できる場合は、クローン音声を選択して `FastVoiceType` を入力します。

[API リファレンス](https://cloud.tencent.com/document/product/1073/37995) · [公式の音声一覧](https://cloud.tencent.com/document/product/1073/92668)

## 動作確認

KIGTTS の読み上げ設定でクラウド音声合成と追加した音声を選びます。短い文を入力して読み上げます。

## 接続できないとき

認証に失敗した場合は、キーのアカウント、サービスの利用権限、URL、リージョンを確認します。上限に達した場合はコンソールで使用状況を確認します。画面キャプチャや共有ファイル、問い合わせにキーを含めないでください。
