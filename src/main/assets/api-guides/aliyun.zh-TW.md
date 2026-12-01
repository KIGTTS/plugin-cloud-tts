# 阿里雲 · 語音合成

![開通服務、填入驗證資料、在 KIGTTS 裡測試](setup-flow)

## 開通服務與準備驗證資料

開通 **智慧語音互動（ISI）**，在主控台建立專案並記下專案的 `AppKey`。在存取控制（RAM）中建立具有 `CreateToken` 權限的 `AccessKey ID` 和 `AccessKey Secret`。外掛會用這組驗證資料取得短期權杖。

[廠商主控台](https://nls-portal.console.aliyun.com/) · [官方開通說明](https://help.aliyun.com/zh/isi/getting-started/start-here)

## 在 KIGTTS 設定服務

開啟「雲端語音合成」外掛設定，新增對應廠商的帳戶並啟用。建立語音套件後，在套件中新增聲音。

**需填寫的欄位** · `AppKey` · `AccessKey ID` · `AccessKey Secret`

在專案內開通 **語音合成**，預設使用上海公網網址 `https://nls-gateway-cn-shanghai.aliyuncs.com/stream/v1/tts`。參考 RESTful API 的音色清單，填入服務提供者的聲音 ID，例如 `xiaoyun`。

[API 文件](https://help.aliyun.com/zh/isi/user-guide/restful-api-3)

## 測試連線

在 KIGTTS 的「朗讀設定」選用雲端語音合成與剛新增的聲音，輸入一句短句後點「朗讀」。

## 連線問題排解

如果驗證失敗，請核對金鑰所屬的帳號、服務是否已開通，以及服務的網址和區域。若達到用量上限，請到廠商主控台查看用量。請勿在螢幕截圖、分享內容或回報問題時附上金鑰。
