# 百度智能云 · 语音合成

![开通服务、填入凭据、在 KIGTTS 中验证](setup-flow)

## 开通服务与准备凭据

注册百度智能云账号并完成实名认证，进入语音技术控制台创建应用，为应用开通所需的语音能力。在应用详情里复制 `API Key` 和 `Secret Key`。插件会用这组凭据换取访问令牌。

[厂商控制台](https://console.bce.baidu.com/ai/#/ai/speech/overview/index) · [官方开通说明](https://cloud.baidu.com/discover/guide-speech-auth.html)

## 在 KIGTTS 中接入

打开「云端语音合成」插件设置，添加对应厂商账户并启用。创建语音包，在其中添加声音。

**待填凭据** · `API Key` · `Secret Key`

开通 **在线语音合成**，服务地址保留 `https://tsn.baidu.com/text2audio`。从已开通的音色中选一个数字 `per` 作为服务商声音 ID。调用时报权限错误时，确认应用已开通该音色所属服务。

[接口文档](https://cloud.baidu.com/doc/SPEECH/s/Glcisrlne)

## 试一次

在 KIGTTS 的「朗读设置」中选用云端语音合成和刚添加的声音，输入一句短句并点击朗读。

## 排查连接

鉴权失败时，核对密钥所属账号、服务是否开通，以及服务地址和地域。遇到限额时，到厂商控制台查看用量。请勿在截图、分享或反馈中附上密钥。
