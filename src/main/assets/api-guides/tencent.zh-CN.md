# 腾讯云 · 语音合成

![开通服务、填入凭据、在 KIGTTS 中验证](setup-flow)

## 开通服务与准备凭据

登录腾讯云并完成实名认证。在语音产品控制台开通所需服务，再到 API 密钥管理创建有相应权限的密钥。记录 `SecretId` 和 `SecretKey`。

[厂商控制台](https://console.cloud.tencent.com/cam/capi)

## 在 KIGTTS 中接入

打开「云端语音合成」插件设置，添加对应厂商账户并启用。创建语音包，在其中添加声音。

**待填凭据** · `SecretId` · `SecretKey`

开通 **语音合成**，服务地址保留 `https://tts.tencentcloudapi.com`。在基础语音合成音色列表中选择可用的数字 `VoiceType` 作为服务商声音 ID。已开通一句话复刻时，可选择克隆声音并填写服务商给出的 `FastVoiceType`。

[接口文档](https://cloud.tencent.com/document/product/1073/37995) · [官方音色列表](https://cloud.tencent.com/document/product/1073/92668)

## 试一次

在 KIGTTS 的「朗读设置」中选用云端语音合成和刚添加的声音，输入一句短句并点击朗读。

## 排查连接

鉴权失败时，核对密钥所属账号、服务是否开通，以及服务地址和地域。遇到限额时，到厂商控制台查看用量。请勿在截图、分享或反馈中附上密钥。
