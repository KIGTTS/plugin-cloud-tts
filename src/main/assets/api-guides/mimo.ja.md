# Xiaomi MiMo · 音声合成

![サービスを有効化して認証情報を入力し、KIGTTS で確認する](setup-flow)

## サービスを有効にして認証情報を取得

小米アカウントで **MiMo API オープンプラットフォーム**にログインします。従量課金用 API キーを作成し、対象の音声モデルを利用できることを確認して `API Key` に入力します。

[サービスのコンソール](https://platform.xiaomimimo.com/) · [公式の設定ガイド](https://mimo.mi.com/docs/zh-CN/quick-start/summary/first-api-call)

## KIGTTS に接続

クラウド音声合成プラグインの設定を開き、このサービスのアカウントを追加して有効にします。音声パックを作成し、音声を追加します。

**入力する認証情報** · `API Key`

既定の URL は `https://api.xiaomimimo.com/v1/chat/completions` です。標準プリセットモデル `mimo-v2.5-tts` を使います。プリセット音声を追加し、`mimo_default` または公式一覧の `茉莉`、`Mia` などを指定します。

[API リファレンス](https://mimo.mi.com/docs/zh-CN/api/audio/tts-post)

## 動作確認

KIGTTS の読み上げ設定でクラウド音声合成と追加した音声を選びます。短い文を入力して読み上げます。

## 接続できないとき

認証に失敗した場合は、キーのアカウント、サービスの利用権限、URL、リージョンを確認します。上限に達した場合はコンソールで使用状況を確認します。画面キャプチャや共有ファイル、問い合わせにキーを含めないでください。
