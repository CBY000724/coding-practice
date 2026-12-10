# 검증 결과

- 검증일: 2026-11-02 (Asia/Seoul)
- Java: Eclipse Temurin OpenJDK 25.0.4.1
- Spring Boot: 3.5.16
- Maven: 3.9.11
- `clean verify`: BUILD SUCCESS
- 통합 테스트 9개: 실패 0, 오류 0, 생략 0
- 포함된 Windows Maven Wrapper의 다운로드 및 `-v` 실행 성공

통합 테스트는 실제 Spring 컨텍스트, H2 DB, Thymeleaf 렌더러와 MockMvc를 사용합니다.
고객·주문 등록/조회/수정/삭제, 연결 고객 변경, 생성일 유지, 중복 이메일·주문번호,
입력 길이·필수값, 음수·범위 초과·소수 자릿수·문자 금액, 없는 고객,
날짜·상태 변환 오류, 고객 삭제 제한, 404, CSRF 보호를 확인했습니다.
브라우저에서의 수동 화면 조작과 macOS/Linux Wrapper 실행은 별도로 검증하지 않았습니다.
