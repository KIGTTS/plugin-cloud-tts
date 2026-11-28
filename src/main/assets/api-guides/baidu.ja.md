# Baidu AI Cloud · 音声合成

![サービスを有効化して認証情報を入力し、KIGTTS で確認する](setup-flow)

## サービスを有効にして認証情報を取得

Baidu AI Cloud の本人確認を済ませ、音声技術コンソールでアプリを作成し、必要な音声機能を有効にします。アプリ詳細から `API Key` と `Secret Key` を取得します。プラグインがこれらでアクセストークンを発行します。

[サービスのコンソール](https://console.bce.baidu.com/ai/#/ai/speech/overview/index) · [公式の設定ガイド](https://cloud.baidu.com/discover/guide-speech-auth.html)

## KIGTTS に接続

クラウド音声合成プラグインの設定を開き、このサービスのアカウントを追加して有効にします。音声パックを作成し、音声を追加します。

**入力する認証情報** · `API Key` · `Secret Key`

**オンライン音声合成**を有効にし、`https://tsn.baidu.com/text2audio` を使用します。アプリで利用できる音声の数値 `per` を入力します。権限エラーが出たら、その音声のサービスが有効か確認してください。

[API リファレンス](https://cloud.baidu.com/doc/SPEECH/s/Glcisrlne)

## 動作確認

KIGTTS の読み上げ設定でクラウド音声合成と追加した音声を選びます。短い文を入力して読み上げます。

## 接続できないとき

認証に失敗した場合は、キーのアカウント、サービスの利用権限、URL、リージョンを確認します。上限に達した場合はコンソールで使用状況を確認します。画面キャプチャや共有ファイル、問い合わせにキーを含めないでください。
