# 小米 MiMo · 語音合成

![開通服務、填入驗證資料、在 KIGTTS 裡測試](setup-flow)

## 開通服務與準備驗證資料

使用小米帳號登入 **MiMo API 開放平台**，在主控台建立按用量計費的 API Key，並確認可呼叫所需的語音模型。將金鑰填入外掛的 `API Key`。

[廠商主控台](https://platform.xiaomimimo.com/) · [官方開通說明](https://mimo.mi.com/docs/zh-CN/quick-start/summary/first-api-call)

## 在 KIGTTS 設定服務

開啟「雲端語音合成」外掛設定，新增對應廠商的帳戶並啟用。建立語音套件後，在套件中新增聲音。

**需填寫的欄位** · `API Key`

預設網址為 `https://api.xiaomimimo.com/v1/chat/completions`，標準預設音色模型為 `mimo-v2.5-tts`。在「新增聲音」選擇預設聲音，將服務提供者的聲音 ID 填為 `mimo_default`，或填入官方清單中的音色 ID，例如 `茉莉` 或 `Mia`。

[API 文件](https://mimo.mi.com/docs/zh-CN/api/audio/tts-post)

「預設聲音」可選填朗讀風格。「音色設計」可用文字描述聲音，「複製聲音」可選擇 WAV 或 MP3 參考音訊，大小上限為 7 MiB。使用複製聲音朗讀時，樣本會隨請求傳送至 MiMo。三種模式共用同一個帳戶。

## 測試連線

在 KIGTTS 的「朗讀設定」選用雲端語音合成與剛新增的聲音，輸入一句短句後點「朗讀」。

## 連線問題排解

如果驗證失敗，請核對金鑰所屬的帳號、服務是否已開通，以及服務的網址和區域。若達到用量上限，請到廠商主控台查看用量。請勿在螢幕截圖、分享內容或回報問題時附上金鑰。
