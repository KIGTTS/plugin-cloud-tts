# Baidu AI Cloud · 음성 합성

![서비스 활성화, 인증 정보 입력, KIGTTS에서 동작 확인](setup-flow)

## 서비스 활성화 및 인증 정보 발급

Baidu AI Cloud 계정의 본인 인증을 완료하고 음성 기술 콘솔에서 앱을 만든 뒤 필요한 음성 기능을 활성화합니다. 앱의 `API Key`와 `Secret Key`를 복사합니다. 플러그인은 이 값으로 액세스 토큰을 발급받습니다.

[서비스 콘솔](https://console.bce.baidu.com/ai/#/ai/speech/overview/index) · [공식 설정 가이드](https://cloud.baidu.com/discover/guide-speech-auth.html)

## KIGTTS에 연결

클라우드 음성 합성 플러그인 설정에서 이 서비스의 계정을 추가하고 활성화합니다. 음성 팩을 만든 뒤 음성을 추가합니다.

**입력할 인증 정보** · `API Key` · `Secret Key`

**온라인 음성 합성**을 활성화하고 `https://tsn.baidu.com/text2audio`를 사용합니다. 앱에서 사용할 수 있는 음성의 숫자 `per`를 입력합니다. 권한 오류가 발생하면 해당 음성 서비스가 활성화됐는지 확인합니다.

[API 문서](https://cloud.baidu.com/doc/SPEECH/s/Glcisrlne)

## 동작 확인

KIGTTS의 읽어주기 설정에서 클라우드 음성 합성과 추가한 음성을 선택합니다. 짧은 문장을 입력한 뒤 읽어줍니다.

## 연결 문제 해결

인증이 실패하면 키의 계정과 서비스 권한, 서비스 주소 및 리전을 확인합니다. 호출 한도는 서비스 콘솔에서 확인합니다. 스크린샷, 공유 파일, 문의 메시지에 키를 포함하지 마세요.
