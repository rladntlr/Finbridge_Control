# FinBridge Control 개발문서

## 1. 현재 구현 범위

현재 프로토타입은 Spring Boot 기반 웹앱으로 구성되며, 보험사 금융 IT 인터페이스 통합관리시스템 1단계 개념 검증을 목표로 한다.

- 정적 프런트엔드 화면 제공
- `/api/dashboard` mock API 제공
- KPI, 인터페이스 목록, 프로토콜 안내, 3번 세무파트 확장 로드맵 표시

## 2. 기술 스택

- Backend: Spring Boot 4, Java 17
- Frontend: HTML, CSS, Vanilla JavaScript
- Test: Spring Boot Test, AssertJ

## 3. 패키지 구조

- `springboot.finbridge_control.dashboard`
  - `DashboardController`: 대시보드 API 엔드포인트
  - `DashboardService`: 시연용 mock 데이터 생성
  - `DashboardPayload`, `KpiSnapshot`, `InterfaceChannel`: 응답 모델
  - `ProtocolGuide`, `NextPhaseItem`: 설명성 데이터 모델

## 4. API 명세

### GET `/api/dashboard`

통합 대시보드 시연용 데이터를 반환한다.

응답 데이터 구성:

- 프로젝트 기본 정보
- KPI 요약
- 인터페이스 목록
- 프로토콜 설명 목록
- 3번 세무파트 확장 항목

## 5. 화면 구성

### 메인 화면

- 프로젝트 목적과 현재 단계 소개
- KPI 카드
- 인터페이스 운영 현황 테이블
- 대상 프로토콜 설명 카드
- 세무파트 확장 로드맵

### 반응형 대응

- 데스크톱에서는 2열 카드 배치
- 모바일에서는 1열 스택 구조

## 6. 실행 방법

### 애플리케이션 실행

```bash
./gradlew bootRun
```

브라우저에서 `http://localhost:8080` 접속

### 테스트 실행

```bash
./gradlew test
```

## 7. 차기 개발 권장 순서

1. 인터페이스 등록/수정 화면 추가
2. 실행 이력 및 재처리 API 추가
3. 로그 저장소 연계
4. 사용자 권한 및 알림 기능 추가
5. 3번 세무파트용 거래/세무 검증 데이터 모델 확장

## 8. 세무파트 확장 포인트

- 인터페이스 실행 단위에 공통 거래 식별자 부여
- 세무 검증 결과를 같은 거래 흐름에 연결
- 배치 실행과 실시간 API를 함께 관리할 수 있도록 공통 스케줄/실행 모델 유지

## 9. 향후 실서비스 전환 시 고려사항

- 실제 기관별 연계 규격에 맞는 어댑터 계층 분리
- SFTP/FTP 보안 정책 강화
- MQ 및 배치 재처리 정책 구체화
- 감사 로그 저장소 및 모니터링 시스템 연동
- 장애 알림 연계(Slack, 메일, SMS 등)
