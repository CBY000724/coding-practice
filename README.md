# 개발 실습 모음

Java와 Spring Boot를 중심으로 웹 개발을 학습하며 작성한 코드입니다.  
기술별 브랜치에 실습을 정리했고, 프로젝트에서 적용한 경험은 별도 저장소에서 확인할 수 있습니다.

[개발자 소개와 담당 업무](https://github.com/CBY000724) · [기술별 실습](#기술별-실습) · [프로젝트](#프로젝트)

## 기술별 실습

아래 항목은 교육과정에서 다룬 실습입니다. 각 링크에서 실제 코드를 확인할 수 있습니다.

| 분야 | 실습 내용 |
| --- | --- |
| [Java](https://github.com/CBY000724/coding-practice/tree/java) | [Java 기초와 과제](https://github.com/CBY000724/coding-practice/tree/java/java-basics-tasks/Java), [배열·제어문](https://github.com/CBY000724/coding-practice/tree/java/java-arrays-control/work), [예외·상속·인터페이스·컬렉션](https://github.com/CBY000724/coding-practice/tree/java/java-workbook) |
| [Spring](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects) | [고객·주문 JPA CRUD](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/customer-orders-jpa), [REST 댓글 게시판](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/rest-comment-board), [QueryDSL](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/querydsl01), [Thymeleaf](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/start01) |
| [MySQL](https://github.com/CBY000724/coding-practice/tree/mysql/mysql) | HR 스키마, 조회 조건, 집계, 조인, 데이터 변경 |
| [Python · Django](https://github.com/CBY000724/coding-practice/tree/python-django) | [Python 기초 실습](https://github.com/CBY000724/coding-practice/tree/python-django/python), [Django 프로젝트](https://github.com/CBY000724/coding-practice/tree/python-django/django) |
| [Node.js](https://github.com/CBY000724/coding-practice/tree/nodejs/node) | Express 라우팅, CRUD, EJS, 로그인, [JWT 인증](https://github.com/CBY000724/coding-practice/tree/nodejs/node/20261118/start07jwt) |
| [React](https://github.com/CBY000724/coding-practice/tree/react/react) | JSX, 상태와 이벤트, [라우팅](https://github.com/CBY000724/coding-practice/tree/react/react/20261125/10router), REST, TanStack Query, [Zustand](https://github.com/CBY000724/coding-practice/tree/react/react/20261126/14zustand) |
| [웹 기초](https://github.com/CBY000724/coding-practice/tree/web-basics) | [HTML](https://github.com/CBY000724/coding-practice/tree/web-basics/html), [CSS](https://github.com/CBY000724/coding-practice/tree/web-basics/css), [JavaScript](https://github.com/CBY000724/coding-practice/tree/web-basics/javascript) |
| [Docker · AWS EC2](https://github.com/CBY000724/coding-practice/tree/docker-aws) | [Docker 기본 명령](https://github.com/CBY000724/coding-practice/blob/docker-aws/docs/docker-basics.md), [EC2 수동 배포](https://github.com/CBY000724/coding-practice/blob/docker-aws/docs/ec2-deployment.md), [오류 해결 기록](https://github.com/CBY000724/coding-practice/blob/docker-aws/docs/troubleshooting.md), [Dockerfile](https://github.com/CBY000724/coding-practice/blob/docker-aws/examples/share-platform/Dockerfile) |

## 프로젝트

실습과 별도로 진행한 프로젝트입니다. 대표 프로젝트인 동네 빌림을 먼저 배치했습니다.

| 프로젝트 | 서비스 내용 | 사용 기술 | 확인 자료 |
| --- | --- | --- | --- |
| **동네 빌림** | 물품 등록·검색, 대여 신청·관리, 후기·찜·결제 | Java, Spring Boot, Spring Security, JPA, Thymeleaf, H2 | [프로젝트 코드](https://github.com/CBY000724/share-platform/tree/develop/project) |
| **동네소식** | 행사 검색·분류, 행사 등록·관리, 좋아요·댓글 | Node.js, Express, SQLite, EJS | [코드·실행 방법](https://github.com/CBY000724/town_event_project3) |
| **계정 정보 관리** | 서비스별 사용자 이름·이메일·메모 등록·조회·수정·삭제 | Python, Django, MySQL, HTML, CSS | [코드·SQL·실행 영상](https://github.com/CBY000724/account-management-project) |

### 프로젝트에서 맡은 일

- **동네 빌림** · 팀장, 회원가입·로그인·마이페이지·관리자 회원 관리, GitHub 병합, Render 배포, AWS EC2에서 Docker 수동 배포
- **동네소식** · 팀장, 회원가입·로그인·로그아웃, bcrypt 비밀번호 해시와 JWT 인증, GitHub 관리, Render 배포
- **계정 정보 관리** · Django 화면과 MySQL을 연결하는 계정 정보 CRUD 구현

구체적인 구현 내용과 문제 해결 경험은 [프로필 README](https://github.com/CBY000724#대표-프로젝트)에 정리했습니다.
