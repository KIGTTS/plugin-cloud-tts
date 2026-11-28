# iFlytek · Text to speech

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Create a WebAPI app in the iFlytek console and add the required service. Get its `AppID`, `APIKey`, and `APISecret`. The plugin calls these fields `App ID`, `API Key`, and `Secret Key`.

[Provider console](https://console.xfyun.cn/)

## Connect in KIGTTS

Open the Cloud Text to Speech plugin settings. Add and enable an account for this provider, then create a voice pack and add a voice.

**Credentials to enter** · `App ID` · `API Key` · `Secret Key`

Enable **Online Speech Synthesis** for the app. Keep the plugin's default endpoint and enter a speaker's `vcn` from the voices available to the app. If the handshake fails, check the IP allowlist for this service.

[API reference](https://www.xfyun.cn/doc/tts/online_tts/API.html)

## Run a quick test

In KIGTTS Read Aloud settings, choose Cloud Text to Speech and the voice you added. Enter a short sentence and tap Read.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
