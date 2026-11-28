# Baidu AI Cloud · Text to speech

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Verify your Baidu AI Cloud account, create an app in the Speech console, and enable the required speech capability. Copy the app's `API Key` and `Secret Key`. The plugin exchanges them for an access token.

[Provider console](https://console.bce.baidu.com/ai/#/ai/speech/overview/index) · [Official setup guide](https://cloud.baidu.com/discover/guide-speech-auth.html)

## Connect in KIGTTS

Open the Cloud Text to Speech plugin settings. Add and enable an account for this provider, then create a voice pack and add a voice.

**Credentials to enter** · `API Key` · `Secret Key`

Enable **Online Speech Synthesis** and keep `https://tsn.baidu.com/text2audio`. Enter the numeric `per` value of a voice enabled for the app. If a request is denied, check the app's access to that voice tier.

[API reference](https://cloud.baidu.com/doc/SPEECH/s/Glcisrlne)

## Run a quick test

In KIGTTS Read Aloud settings, choose Cloud Text to Speech and the voice you added. Enter a short sentence and tap Read.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
