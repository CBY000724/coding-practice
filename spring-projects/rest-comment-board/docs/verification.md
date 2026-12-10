# 검증 결과

- 검증일: 2026-11-02 (Asia/Seoul)
- Eclipse Temurin Java 25.0.4.1, Spring Boot 3.5.16, Maven 3.9.11
- `clean verify`: BUILD SUCCESS
- Spring Boot + H2 + MockMvc 통합 테스트: 7개, 실패 0, 오류 0, 생략 0
- 댓글 CRUD/정렬/필수값/길이/잘못된 JSON/없는 게시글/다른 게시글 댓글 접근 차단/CSRF 검증
- 게시글 목록·등록·상세 Thymeleaf 렌더링 검증
- JavaScript 구문 검사 통과
- 실제 브라우저에서 댓글 등록, 댓글 수정, 최신순 정렬, 댓글 개수의 비동기 갱신 확인
- 실제 브라우저 삭제 조작은 수행하지 않았으며 DELETE API는 통합 테스트로 검증

브라우저 테스트는 별도의 인메모리 DB로 실행했습니다. ZIP에 테스트 데이터 파일이나 빌드 산출물을 넣지 않았습니다.
macOS/Linux에서의 실행은 별도로 검증하지 않았습니다.
