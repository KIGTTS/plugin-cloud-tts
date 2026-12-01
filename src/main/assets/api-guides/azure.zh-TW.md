# Microsoft Azure · 語音合成

![開通服務、填入驗證資料、在 KIGTTS 裡測試](setup-flow)

## 開通服務與準備驗證資料

登入 Azure 入口網站，在訂閱中建立 Speech 語音資源。到資源的 **金鑰和端點** 查詢 `Key 1` 或 `Key 2` 及區域簡稱。將任一金鑰填入外掛的 `Speech Key`。

[廠商主控台](https://portal.azure.com/) · [官方開通說明](https://learn.microsoft.com/azure/ai-services/speech-service/regions)

## 在 KIGTTS 設定服務

開啟「雲端語音合成」外掛設定，新增對應廠商的帳戶並啟用。建立語音套件後，在套件中新增聲音。

**需填寫的欄位** · `Speech Key`

將網址中的 `eastasia` 換成資源的區域簡稱。網址格式為 `https://<region>.tts.speech.microsoft.com/cognitiveservices/v1`。將音色的 `ShortName`（例如 `zh-CN-XiaoxiaoNeural`）填入服務提供者的聲音 ID。如果已部署自訂聲音，請填入對應部署 ID，並使用部署提供的網址和聲音名稱。

[API 文件](https://learn.microsoft.com/azure/ai-services/speech-service/rest-text-to-speech)

## 測試連線

在 KIGTTS 的「朗讀設定」選用雲端語音合成與剛新增的聲音，輸入一句短句後點「朗讀」。

## 連線問題排解

如果驗證失敗，請核對金鑰所屬的帳號、服務是否已開通，以及服務的網址和區域。若達到用量上限，請到廠商主控台查看用量。請勿在螢幕截圖、分享內容或回報問題時附上金鑰。
