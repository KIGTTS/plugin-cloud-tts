# 騰訊雲 · 語音合成

![開通服務、填入驗證資料、在 KIGTTS 裡測試](setup-flow)

## 開通服務與準備驗證資料

登入騰訊雲並完成實名驗證。在語音產品主控台開通所需服務，再到 API 金鑰管理建立具有相應權限的金鑰。記下 `SecretId` 和 `SecretKey`。

[廠商主控台](https://console.cloud.tencent.com/cam/capi)

## 在 KIGTTS 設定服務

開啟「雲端語音合成」外掛設定，新增對應廠商的帳戶並啟用。建立語音套件後，在套件中新增聲音。

**需填寫的欄位** · `SecretId` · `SecretKey`

開通 **語音合成**，保留服務網址 `https://tts.tencentcloudapi.com`。在基礎語音合成的音色清單中選一個可用的數字 `VoiceType` 作為服務提供者的聲音 ID。若已開通一句話復刻，可選擇複製聲音並填入服務提供者給的 `FastVoiceType`。

[API 文件](https://cloud.tencent.com/document/product/1073/37995) · [官方音色清單](https://cloud.tencent.com/document/product/1073/92668)

## 測試連線

在 KIGTTS 的「朗讀設定」選用雲端語音合成與剛新增的聲音，輸入一句短句後點「朗讀」。

## 連線問題排解

如果驗證失敗，請核對金鑰所屬的帳號、服務是否已開通，以及服務的網址和區域。若達到用量上限，請到廠商主控台查看用量。請勿在螢幕截圖、分享內容或回報問題時附上金鑰。
