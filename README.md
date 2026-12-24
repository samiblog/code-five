# 코드 다섯

같은 일을 하는 코드를 Python, JavaScript, Kotlin, Go, Dart로 나란히 놓고 눈에 익히는 안드로이드 앱입니다. 지하철에서 신호 없이 쓰려고 만들었습니다.

- 폴더블폰을 접으면 언어마다 핵심 한 줄씩, 펼치면 다섯 언어의 코드 전체가 나옵니다.
- 한 언어의 핵심을 가리고 떠올린 뒤, ‘헷갈림’이나 ‘알겠음’으로 표시합니다. 헷갈린 카드는 다음 날, 아는 카드는 3일, 7일, 21일 뒤에 다시 나옵니다.
- 인터넷 권한이 없습니다. 학습 기록은 폰에만 남습니다.
- 카드에 나오는 가격은 모두 지어낸 예시값입니다.

## 카드

카드는 `cards` 폴더에 한 장당 마크다운 파일 하나로 있습니다. 파일을 고치고 앱을 다시 빌드하면 반영됩니다. 파일 이름에서 번호 뒤의 영어 이름이 학습 기록과 이어지므로 바꾸지 않습니다.

- `핵심`: 접은 화면에 나오는 한 줄. 코드 안의 한 줄과 글자까지 같아야 합니다.
- `가릴 곳`: 맞히기에서 가리는 부분. 핵심 안에 한 번만 나와야 합니다.
- 코드는 한 줄 40자 안팎(한글은 두 자), 언어마다 24줄까지입니다.

카드를 고치면 다섯 언어로 모두 실행해 출력이 같은지 확인합니다.

```
mvn -f tools/kotlin-pom.xml dependency:copy-dependencies -DoutputDirectory=폴더
KOTLIN_LIB=폴더 python3 tools/check_cards.py
KOTLIN_LIB=폴더 python3 tools/check_claims.py
```

`check_claims.py`는 ‘눈여겨볼 차이’ 가운데 코드로 확인할 수 있는 설명을 돌려 봅니다. 기준 버전은 Python 3.15, Node.js 26, Kotlin 2.5, Go 1.27, Dart 3.14입니다.

## 앱 빌드

JDK 21과 안드로이드 SDK가 있으면 됩니다.

```
./gradlew testReleaseUnitTest assembleRelease
```

서명 키는 저장소에 넣지 않습니다. 환경 변수 `CODE_FIVE_SIGNING`에 `storeFile`, `storePassword`, `keyAlias`를 적은 속성 파일의 경로를 넣으면 서명된 APK가 나오고, 없으면 서명하지 않은 APK가 나옵니다. 같은 키로 서명하고 `-PversionCode=숫자`를 올려야 학습 기록을 지키면서 덮어 설치할 수 있습니다.
