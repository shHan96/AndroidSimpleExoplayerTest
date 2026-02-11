# Android TV ExoPlayer with Jetpack Compose

이 프로젝트는 **Android TV** 환경에서 **Jetpack Compose**와 **Media3 (ExoPlayer)**를 사용하여 동영상을 재생하는 간단한 예제입니다.

가장 중요한 특징은 **Android TV 앱 개발 시 흔히 발생하는 '컨트롤러 자동 숨김 후 리모컨 포커스 상실 문제'를 해결**한 구현 패턴을 포함하고 있습니다.

## 📺 주요 기능 (Key Features)

* **Media3 ExoPlayer**: 최신 미디어 라이브러리를 사용한 동영상 재생.
* **Jetpack Compose**: `AndroidView`를 활용하여 기존 `PlayerView`를 Compose UI에 통합.
* **리모컨 포커스 핸들링 (Remote Control Focus Handling)**:
* 재생 컨트롤러가 자동으로 숨겨질 때(`GONE`), 포커스를 뷰로 강제 이동시켜 리모컨 조작이 끊기지 않게 처리.
* D-Pad 중앙 키(Enter) 및 방향키 입력 시 컨트롤러 UI 다시 표시.



## 🛠 기술 스택 (Tech Stack)

* **Language**: Kotlin
* **UI Framework**: Jetpack Compose (Material3)
* **Media Player**: AndroidX Media3 (ExoPlayer, UI)
* **Target**: Android TV (Supports API Level 21+)

