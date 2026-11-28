# Alibaba Cloud · 음성 합성

![서비스 활성화, 인증 정보 입력, KIGTTS에서 동작 확인](setup-flow)

## 서비스 활성화 및 인증 정보 발급

**지능형 음성 상호작용(ISI)**을 활성화하고 프로젝트를 만들어 `AppKey`를 확인합니다. RAM에서 `CreateToken` 권한을 가진 `AccessKey ID`와 `AccessKey Secret`을 만듭니다. 플러그인은 이 값으로 임시 토큰을 발급받습니다.

[서비스 콘솔](https://nls-portal.console.aliyun.com/) · [공식 설정 가이드](https://help.aliyun.com/zh/isi/getting-started/start-here)

## KIGTTS에 연결

클라우드 음성 합성 플러그인 설정에서 이 서비스의 계정을 추가하고 활성화합니다. 음성 팩을 만든 뒤 음성을 추가합니다.

**입력할 인증 정보** · `AppKey` · `AccessKey ID` · `AccessKey Secret`

프로젝트에서 **음성 합성**을 활성화합니다. 상하이 기본 공개 주소는 `https://nls-gateway-cn-shanghai.aliyuncs.com/stream/v1/tts`입니다. REST API 목록의 `xiaoyun` 같은 음성 ID를 입력합니다.

[API 문서](https://help.aliyun.com/zh/isi/user-guide/restful-api-3)

## 동작 확인

KIGTTS의 읽어주기 설정에서 클라우드 음성 합성과 추가한 음성을 선택합니다. 짧은 문장을 입력한 뒤 읽어줍니다.

## 연결 문제 해결

인증이 실패하면 키의 계정과 서비스 권한, 서비스 주소 및 리전을 확인합니다. 호출 한도는 서비스 콘솔에서 확인합니다. 스크린샷, 공유 파일, 문의 메시지에 키를 포함하지 마세요.
