# Microsoft Azure · 음성 합성

![서비스 활성화, 인증 정보 입력, KIGTTS에서 동작 확인](setup-flow)

## 서비스 활성화 및 인증 정보 발급

Azure Portal에 로그인하고 구독에서 Speech 리소스를 만듭니다. **키 및 엔드포인트**에서 `Key 1` 또는 `Key 2`와 리전 ID를 확인합니다. 키 하나를 `Speech Key`로 입력합니다.

[서비스 콘솔](https://portal.azure.com/) · [공식 설정 가이드](https://learn.microsoft.com/azure/ai-services/speech-service/regions)

## KIGTTS에 연결

클라우드 음성 합성 플러그인 설정에서 이 서비스의 계정을 추가하고 활성화합니다. 음성 팩을 만든 뒤 음성을 추가합니다.

**입력할 인증 정보** · `Speech Key`

`https://<region>.tts.speech.microsoft.com/cognitiveservices/v1`에 리소스 리전을 사용합니다. 음성 ID에는 `zh-CN-XiaoxiaoNeural` 같은 `ShortName`을 입력합니다. 배포된 사용자 지정 음성은 해당 배포 ID, 음성 이름 및 주소를 사용합니다.

[API 문서](https://learn.microsoft.com/azure/ai-services/speech-service/rest-text-to-speech)

## 동작 확인

KIGTTS의 읽어주기 설정에서 클라우드 음성 합성과 추가한 음성을 선택합니다. 짧은 문장을 입력한 뒤 읽어줍니다.

## 연결 문제 해결

인증이 실패하면 키의 계정과 서비스 권한, 서비스 주소 및 리전을 확인합니다. 호출 한도는 서비스 콘솔에서 확인합니다. 스크린샷, 공유 파일, 문의 메시지에 키를 포함하지 마세요.
