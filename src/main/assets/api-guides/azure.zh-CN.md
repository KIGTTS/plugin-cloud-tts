# Microsoft Azure · 语音合成

![开通服务、填入凭据、在 KIGTTS 中验证](setup-flow)

## 开通服务与准备凭据

登录 Azure 门户，在订阅中创建一个 Speech 语音资源。在资源的 **密钥和终结点** 里查到 `Key 1` 或 `Key 2` 和区域短名。将其中一个 Key 填入插件的 `Speech Key`。

[厂商控制台](https://portal.azure.com/) · [官方开通说明](https://learn.microsoft.com/azure/ai-services/speech-service/regions)

## 在 KIGTTS 中接入

打开「云端语音合成」插件设置，添加对应厂商账户并启用。创建语音包，在其中添加声音。

**待填凭据** · `Speech Key`

将地址中的 `eastasia` 换成资源的区域短名，地址格式为 `https://<region>.tts.speech.microsoft.com/cognitiveservices/v1`。把音色的 `ShortName`（例如 `zh-CN-XiaoxiaoNeural`）填入服务商声音 ID。若已部署自定义声音，填入对应部署 ID，并使用部署提供的地址和声音名。

[接口文档](https://learn.microsoft.com/azure/ai-services/speech-service/rest-text-to-speech)

## 试一次

在 KIGTTS 的「朗读设置」中选用云端语音合成和刚添加的声音，输入一句短句并点击朗读。

## 排查连接

鉴权失败时，核对密钥所属账号、服务是否开通，以及服务地址和地域。遇到限额时，到厂商控制台查看用量。请勿在截图、分享或反馈中附上密钥。
