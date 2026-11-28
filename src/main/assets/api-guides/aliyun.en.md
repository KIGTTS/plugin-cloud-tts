# Alibaba Cloud · Text to speech

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Activate **Intelligent Speech Interaction (ISI)**, create a project, and copy its `AppKey`. In RAM, create an `AccessKey ID` and `AccessKey Secret` authorized for `CreateToken`. The plugin uses them to obtain a short-lived token.

[Provider console](https://nls-portal.console.aliyun.com/) · [Official setup guide](https://help.aliyun.com/zh/isi/getting-started/start-here)

## Connect in KIGTTS

Open the Cloud Text to Speech plugin settings. Add and enable an account for this provider, then create a voice pack and add a voice.

**Credentials to enter** · `AppKey` · `AccessKey ID` · `AccessKey Secret`

Enable **Speech Synthesis** in the project. The default public Shanghai endpoint is `https://nls-gateway-cn-shanghai.aliyuncs.com/stream/v1/tts`. Enter a voice ID from the REST API list, such as `xiaoyun`.

[API reference](https://help.aliyun.com/zh/isi/user-guide/restful-api-3)

## Run a quick test

In KIGTTS Read Aloud settings, choose Cloud Text to Speech and the voice you added. Enter a short sentence and tap Read.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
