# Microsoft Azure · Text to speech

![Activate the service, enter credentials, and test in KIGTTS](setup-flow)

## Activate the service and get credentials

Sign in to the Azure portal and create a Speech resource in your subscription. Open **Keys and Endpoint** to find either `Key 1` or `Key 2` and the region ID. Enter one key in `Speech Key`.

[Provider console](https://portal.azure.com/) · [Official setup guide](https://learn.microsoft.com/azure/ai-services/speech-service/regions)

## Connect in KIGTTS

Open the Cloud Text to Speech plugin settings. Add and enable an account for this provider, then create a voice pack and add a voice.

**Credentials to enter** · `Speech Key`

Replace `eastasia` with your resource region in `https://<region>.tts.speech.microsoft.com/cognitiveservices/v1`. Enter a voice `ShortName`, such as `zh-CN-XiaoxiaoNeural`. For a deployed custom voice, use its deployment ID, voice name, and endpoint.

[API reference](https://learn.microsoft.com/azure/ai-services/speech-service/rest-text-to-speech)

## Run a quick test

In KIGTTS Read Aloud settings, choose Cloud Text to Speech and the voice you added. Enter a short sentence and tap Read.

## Check the connection

If authentication fails, check the key's account, product access, endpoint, and region. Check usage and quota in the provider console. Keep keys out of screenshots, shared files, and support messages.
