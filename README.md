# 개발 실습 모음

Java와 웹 개발 실습을 기술별 브랜치에 정리했습니다. 아래 링크에서 각 브랜치의 실습 폴더를 바로 열 수 있습니다.

| 분야 | 실습 내용 |
| --- | --- |
| [Java](https://github.com/CBY000724/coding-practice/tree/java) | [Java 기초와 과제](https://github.com/CBY000724/coding-practice/tree/java/java-basics-tasks/Java), [배열·제어문](https://github.com/CBY000724/coding-practice/tree/java/java-arrays-control/work), [예외·상속·인터페이스·컬렉션](https://github.com/CBY000724/coding-practice/tree/java/java-workbook) |
| [Spring](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects) | [고객·주문 JPA CRUD](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/customer-orders-jpa), [REST 댓글 게시판](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/rest-comment-board), [QueryDSL](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/querydsl01), [Thymeleaf](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/start01) |
| [MySQL](https://github.com/CBY000724/coding-practice/tree/mysql/mysql) | HR 스키마, 조회 조건, 집계, 조인, 데이터 변경 |
| [Python · Django](https://github.com/CBY000724/coding-practice/tree/python-django) | [Python 기초 실습](https://github.com/CBY000724/coding-practice/tree/python-django/python), [Django 프로젝트](https://github.com/CBY000724/coding-practice/tree/python-django/django) |
| [Node.js](https://github.com/CBY000724/coding-practice/tree/nodejs/node) | Express 라우팅, CRUD, EJS, 로그인, [JWT 인증](https://github.com/CBY000724/coding-practice/tree/nodejs/node/20261118/start07jwt) |
| [React](https://github.com/CBY000724/coding-practice/tree/react/react) | JSX, 상태와 이벤트, [라우팅](https://github.com/CBY000724/coding-practice/tree/react/react/20261125/10router), REST, TanStack Query, [Zustand](https://github.com/CBY000724/coding-practice/tree/react/react/20261126/14zustand) |
| [웹 기초](https://github.com/CBY000724/coding-practice/tree/web-basics) | [HTML](https://github.com/CBY000724/coding-practice/tree/web-basics/html), [CSS](https://github.com/CBY000724/coding-practice/tree/web-basics/css), [JavaScript](https://github.com/CBY000724/coding-practice/tree/web-basics/javascript) |

## 대표 프로젝트

### 1. 계정 정보 관리

서비스별 사용자 이름, 이메일, 메모를 등록하고 목록과 상세 화면에서 확인할 수 있는 웹 애플리케이션입니다. Django 뷰에서 MySQL에 SQL을 실행해 등록·조회·수정·삭제(CRUD)를 구현했습니다. 저장소에 테이블 정의 SQL, 예시 데이터, 시연 영상이 있습니다.

- **기술** · Python, Django, MySQL, HTML, CSS
- [프로젝트 코드 보기](https://github.com/CBY000724/account-management-project) (비공개 저장소)

### 2. 물품 공유·대여 플랫폼 (동네 빌림)

사용자가 물품을 등록하고 대여를 신청하며, 이용 후 후기를 남길 수 있는 웹 서비스입니다.

- **기술** · Java, Spring Boot, Spring Data JPA, Spring Security, Thymeleaf, H2
- [프로젝트 코드 보기](https://github.com/CBY000724/share-platform/tree/develop/project)

### 3. 동네 행사 SNS (동네행사)

동네 행사, 캠퍼스 축제, 팝업 소식을 검색하고 직접 홍보할 수 있는 웹 서비스입니다. 회원은 행사를 등록·관리하고 좋아요와 댓글을 남길 수 있습니다.

- **기술** · Node.js, Express, SQLite, EJS
- [프로젝트 코드와 실행 방법 보기](https://github.com/CBY000724/town_event_project3)
