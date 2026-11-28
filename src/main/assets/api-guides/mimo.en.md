# Xiaomi MiMo · Text to speech

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Sign in to the **MiMo API Open Platform** with a Xiaomi account. Create a standard pay-as-you-go API key and check access to the speech model. Enter it in the plugin's `API Key` field.

[Provider console](https://platform.xiaomimimo.com/) · [Official setup guide](https://mimo.mi.com/docs/zh-CN/quick-start/summary/first-api-call)

## Connect in KIGTTS

Open the Cloud Text to Speech plugin settings. Add and enable an account for this provider, then create a voice pack and add a voice.

**Credentials to enter** · `API Key`

The default URL is `https://api.xiaomimimo.com/v1/chat/completions`. The plugin uses the standard preset model `mimo-v2.5-tts`. When adding a preset voice, enter `mimo_default` or an ID from the official list, such as `茉莉` or `Mia`.

[API reference](https://mimo.mi.com/docs/zh-CN/api/audio/tts-post)

Preset voices can use an optional style instruction. Voice design uses a written description. Voice cloning accepts a WAV or MP3 recording of up to 7 MiB, which is sent to MiMo when you read with that voice. All three modes use the same account.

## Run a quick test

In KIGTTS Read Aloud settings, choose Cloud Text to Speech and the voice you added. Enter a short sentence and tap Read.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
