# 小米 MiMo · 语音合成

![开通服务、填入凭据、在 KIGTTS 中验证](setup-flow)

## 开通服务与准备凭据

使用小米账号登录 **MiMo API 开放平台**，在控制台创建普通按量计费 API Key，并确认可调用对应语音模型。把密钥填入插件的 `API Key`。

[厂商控制台](https://platform.xiaomimimo.com/) · [官方开通说明](https://mimo.mi.com/docs/zh-CN/quick-start/summary/first-api-call)

## 在 KIGTTS 中接入

打开「云端语音合成」插件设置，添加对应厂商账户并启用。创建语音包，在其中添加声音。

**待填凭据** · `API Key`

默认地址为 `https://api.xiaomimimo.com/v1/chat/completions`，标准预设音色模型为 `mimo-v2.5-tts`。在“添加声音”中选择预设声音，服务商声音 ID 填 `mimo_default` 或官方列表中的音色 ID，例如 `茉莉` 或 `Mia`。

[接口文档](https://mimo.mi.com/docs/zh-CN/api/audio/tts-post)

「预设声音」可选填朗读风格。「音色设计」用一段描述指定声音，「克隆声音」可选取 WAV 或 MP3 参考音频（最大 7 MiB）。使用克隆声音朗读时，样本会随请求发送给 MiMo。三种模式共用同一个账户。

## 试一次

在 KIGTTS 的「朗读设置」中选用云端语音合成和刚添加的声音，输入一句短句并点击朗读。

## 排查连接

鉴权失败时，核对密钥所属账号、服务是否开通，以及服务地址和地域。遇到限额时，到厂商控制台查看用量。请勿在截图、分享或反馈中附上密钥。
