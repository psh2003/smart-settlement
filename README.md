# 스마트 정산 (Smart Settlement)

영수증을 스캔하여 친구들과 간편하게 정산할 수 있는 안드로이드 애플리케이션입니다. Mindee OCR 기술을 활용하여 영수증을 자동으로 인식하고, 복잡한 계산 없이 손쉽게 비용을 나눌 수 있습니다.

## ✨ 주요 기능

*   **📸 영수증 OCR 스캔**: 카메라로 영수증을 찍거나 갤러리에서 불러와 메뉴와 가격을 자동으로 인식합니다. (Mindee API 활용)
*   **✏️ 메뉴 직접 추가/수정**: 인식된 내역을 수정하거나, 누락된 항목을 직접 추가할 수 있습니다.
*   **💰 실시간 합계 계산**: 메뉴를 추가하거나 가격을 변경하면 총 금액이 자동으로 업데이트됩니다.
*   **👥 간편한 정산**: 각 메뉴별로 참여자를 선택하여 1/N 정산 결과를 계산합니다.
*   **💾 정산 기록 저장**: 모든 정산 내역은 기기 내 로컬 데이터베이스(Room)에 안전하게 저장됩니다.
*   **🗑️ 기록 관리**: 홈 화면에서 지난 정산 기록을 확인하고, 길게 눌러 삭제할 수 있습니다.
*   **📤 결과 공유**: 정산 결과를 텍스트 형태로 복사하거나 메신저로 공유할 수 있습니다.

## 🛠 기술 스택

*   **Language**: Java
*   **Minimum SDK**: Android 24 (Nougat)
*   **Architecture**: Repository Pattern
*   **Libraries**:
    *   [Mindee SDK](https://mindee.com/): 영수증 OCR 처리
    *   [Android Room](https://developer.android.com/training/data-storage/room): 로컬 데이터베이스 (SQLite 추상화)
    *   [Gson](https://github.com/google/gson): 객체 직렬화/역직렬화
    *   [Material Design](https://material.io/develop/android): UI 컴포넌트

## 🚀 설정 및 실행 방법

1.  **프로젝트 클론**:
    ```bash
    git clone [repository_url]
    ```
2.  **Mindee API 키 설정**:
    *   `app/src/main/java/com/example/smartsettlement/OcrManager.java` 파일을 엽니다.
    *   `MINDEE_API_KEY` 변수에 발급받은 Mindee API 키를 입력합니다.
    ```java
    private static final String MINDEE_API_KEY = "YOUR_API_KEY_HERE";
    ```
3.  **빌드 및 실행**:
    *   Android Studio에서 프로젝트를 열고 `Run` 버튼을 눌러 에뮬레이터나 기기에서 실행합니다.

## 📱 화면 구성

*   **홈 화면**: 정산 기록 목록 표시, 새 영수증 스캔 버튼
*   **스캔 결과 화면**: 인식된 메뉴 목록 확인, 수정 및 추가
*   **정산 화면**: 각 메뉴별 참여자 선택
*   **결과 화면**: 최종 정산 금액 확인 및 공유

## 📝 라이선스

This project is for educational purposes.
