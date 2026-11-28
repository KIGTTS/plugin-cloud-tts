# Tencent Cloud · 음성 합성

![서비스 활성화, 인증 정보 입력, KIGTTS에서 동작 확인](setup-flow)

## 서비스 활성화 및 인증 정보 발급

Tencent Cloud에 로그인하고 본인 인증을 완료합니다. 해당 음성 서비스를 활성화한 뒤 API 키 관리에서 권한이 있는 키를 만듭니다. `SecretId`와 `SecretKey`를 확인합니다.

[서비스 콘솔](https://console.cloud.tencent.com/cam/capi)

## KIGTTS에 연결

클라우드 음성 합성 플러그인 설정에서 이 서비스의 계정을 추가하고 활성화합니다. 음성 팩을 만든 뒤 음성을 추가합니다.

**입력할 인증 정보** · `SecretId` · `SecretKey`

**음성 합성**을 활성화하고 서비스 주소는 `https://tts.tencentcloudapi.com`으로 둡니다. 기본 음성 합성 목록의 숫자 `VoiceType`을 사용합니다. 한 문장 음성 복제를 이용할 수 있다면 복제 음성을 고르고 `FastVoiceType`을 입력합니다.

[API 문서](https://cloud.tencent.com/document/product/1073/37995) · [공식 음성 목록](https://cloud.tencent.com/document/product/1073/92668)

## 동작 확인

KIGTTS의 읽어주기 설정에서 클라우드 음성 합성과 추가한 음성을 선택합니다. 짧은 문장을 입력한 뒤 읽어줍니다.

## 연결 문제 해결

인증이 실패하면 키의 계정과 서비스 권한, 서비스 주소 및 리전을 확인합니다. 호출 한도는 서비스 콘솔에서 확인합니다. 스크린샷, 공유 파일, 문의 메시지에 키를 포함하지 마세요.
