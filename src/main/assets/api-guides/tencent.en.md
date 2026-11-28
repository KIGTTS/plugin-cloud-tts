# Tencent Cloud · Text to speech

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Sign in to Tencent Cloud and complete identity verification. Activate the speech product in its console, then create an authorized key in API Key Management. Keep the `SecretId` and `SecretKey`.

[Provider console](https://console.cloud.tencent.com/cam/capi)

## Connect in KIGTTS

Open the Cloud Text to Speech plugin settings. Add and enable an account for this provider, then create a voice pack and add a voice.

**Credentials to enter** · `SecretId` · `SecretKey`

Enable **Text to Speech** and keep `https://tts.tencentcloudapi.com`. Enter an available numeric `VoiceType` from the basic synthesis voice list. If your account has one-sentence voice cloning enabled, select a cloned voice and enter its `FastVoiceType`.

[API reference](https://cloud.tencent.com/document/product/1073/37995) · [Official voice list](https://cloud.tencent.com/document/product/1073/92668)

## Run a quick test

In KIGTTS Read Aloud settings, choose Cloud Text to Speech and the voice you added. Enter a short sentence and tap Read.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
