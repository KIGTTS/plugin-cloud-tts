# 阿里云 · 语音合成

![开通服务、填入凭据、在 KIGTTS 中验证](setup-flow)

## 开通服务与准备凭据

开通 **智能语音交互（ISI）**，在控制台创建项目并记录项目的 `AppKey`。在访问控制（RAM）中创建有 `CreateToken` 权限的 `AccessKey ID` 和 `AccessKey Secret`。插件会用这组凭据获取短期 Token。

[厂商控制台](https://nls-portal.console.aliyun.com/) · [官方开通说明](https://help.aliyun.com/zh/isi/getting-started/start-here)

## 在 KIGTTS 中接入

打开「云端语音合成」插件设置，添加对应厂商账户并启用。创建语音包，在其中添加声音。

**待填凭据** · `AppKey` · `AccessKey ID` · `AccessKey Secret`

在项目内开通 **语音合成**，默认使用上海公网地址 `https://nls-gateway-cn-shanghai.aliyuncs.com/stream/v1/tts`。按 RESTful API 音色列表填写服务商声音 ID，例如 `xiaoyun`。

[接口文档](https://help.aliyun.com/zh/isi/user-guide/restful-api-3)

## 试一次

在 KIGTTS 的「朗读设置」中选用云端语音合成和刚添加的声音，输入一句短句并点击朗读。

## 排查连接

鉴权失败时，核对密钥所属账号、服务是否开通，以及服务地址和地域。遇到限额时，到厂商控制台查看用量。请勿在截图、分享或反馈中附上密钥。
