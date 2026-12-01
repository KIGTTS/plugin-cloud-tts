# 百度智慧雲 · 語音合成

![開通服務、填入驗證資料、在 KIGTTS 裡測試](setup-flow)

## 開通服務與準備驗證資料

註冊百度智慧雲帳號並完成實名驗證，到語音技術主控台建立應用程式，為它開通所需的語音功能。在應用程式詳細資料中複製 `API Key` 和 `Secret Key`。外掛會用這組驗證資料換取存取權杖。

[廠商主控台](https://console.bce.baidu.com/ai/#/ai/speech/overview/index) · [官方開通說明](https://cloud.baidu.com/discover/guide-speech-auth.html)

## 在 KIGTTS 設定服務

開啟「雲端語音合成」外掛設定，新增對應廠商的帳戶並啟用。建立語音套件後，在套件中新增聲音。

**需填寫的欄位** · `API Key` · `Secret Key`

開通 **線上語音合成**，保留服務網址 `https://tsn.baidu.com/text2audio`。選一個已開通音色的數字 `per` 作為服務提供者的聲音 ID。若呼叫時出現權限錯誤，請確認應用程式已開通該音色所屬的服務。

[API 文件](https://cloud.baidu.com/doc/SPEECH/s/Glcisrlne)

## 測試連線

在 KIGTTS 的「朗讀設定」選用雲端語音合成與剛新增的聲音，輸入一句短句後點「朗讀」。

## 連線問題排解

如果驗證失敗，請核對金鑰所屬的帳號、服務是否已開通，以及服務的網址和區域。若達到用量上限，請到廠商主控台查看用量。請勿在螢幕截圖、分享內容或回報問題時附上金鑰。
