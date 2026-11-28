# Xiaomi MiMo · 음성 합성

![서비스 활성화, 인증 정보 입력, KIGTTS에서 동작 확인](setup-flow)

## 서비스 활성화 및 인증 정보 발급

샤오미 계정으로 **MiMo API 오픈 플랫폼**에 로그인합니다. 종량제 API 키를 만들고 해당 음성 모델을 사용할 수 있는지 확인한 뒤 `API Key`에 입력합니다.

[서비스 콘솔](https://platform.xiaomimimo.com/) · [공식 설정 가이드](https://mimo.mi.com/docs/zh-CN/quick-start/summary/first-api-call)

## KIGTTS에 연결

클라우드 음성 합성 플러그인 설정에서 이 서비스의 계정을 추가하고 활성화합니다. 음성 팩을 만든 뒤 음성을 추가합니다.

**입력할 인증 정보** · `API Key`

기본 주소는 `https://api.xiaomimimo.com/v1/chat/completions`입니다. 표준 프리셋 모델인 `mimo-v2.5-tts`를 사용합니다. 프리셋 음성을 추가하고 `mimo_default` 또는 공식 목록의 `茉莉`, `Mia` 같은 ID를 입력합니다.

[API 문서](https://mimo.mi.com/docs/zh-CN/api/audio/tts-post)

프리셋 음색에는 낭독 스타일을 지정할 수 있습니다. 음색 디자인에는 설명을 입력합니다. 음색 복제에는 최대 7 MiB의 WAV 또는 MP3가 필요하며 그 음색으로 읽을 때 파일이 MiMo로 전송됩니다. 세 가지 방식에 같은 계정을 사용합니다.

## 동작 확인

KIGTTS의 읽어주기 설정에서 클라우드 음성 합성과 추가한 음성을 선택합니다. 짧은 문장을 입력한 뒤 읽어줍니다.

## 연결 문제 해결

인증이 실패하면 키의 계정과 서비스 권한, 서비스 주소 및 리전을 확인합니다. 호출 한도는 서비스 콘솔에서 확인합니다. 스크린샷, 공유 파일, 문의 메시지에 키를 포함하지 마세요.
