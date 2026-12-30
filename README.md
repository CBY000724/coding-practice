# 개발 실습 모음

Java와 Spring Boot를 중심으로 웹 개발을 학습하며 작성한 코드입니다.  
기술별 브랜치에 실습을 정리했고, 프로젝트에서 적용한 경험은 별도 저장소에서 확인할 수 있습니다.

[개발자 소개와 담당 업무](https://github.com/CBY000724) · [기술별 실습](#기술별-실습) · [프로젝트](#프로젝트)

## 기술별 실습

2026.07.27 교육 시작 이후 기술별로 정리한 **공개 실습 브랜치**입니다. 완료 프로젝트에서 적용한 기술과 교육 실습을 구분하여 작성했습니다.

### 기초 프로그래밍

| 분야 | 실제 코드 및 학습 내용 |
| --- | --- |
| [Java](https://github.com/CBY000724/coding-practice/tree/java) | [Java 기초와 과제](https://github.com/CBY000724/coding-practice/tree/java/java-basics-tasks/Java), [배열·제어문](https://github.com/CBY000724/coding-practice/tree/java/java-arrays-control/work), [예외·상속·인터페이스·컬렉션](https://github.com/CBY000724/coding-practice/tree/java/java-workbook) |

### 백엔드

| 분야 | 실제 코드 및 학습 내용 |
| --- | --- |
| [Spring](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects) | [고객·주문 JPA CRUD](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/customer-orders-jpa), [REST 댓글 게시판](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/rest-comment-board), [QueryDSL](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/querydsl01), [Thymeleaf](https://github.com/CBY000724/coding-practice/tree/spring/spring-projects/start01) |
| [Python · Django](https://github.com/CBY000724/coding-practice/tree/python-django) | [Python 기초 실습](https://github.com/CBY000724/coding-practice/tree/python-django/python), [Django 프로젝트](https://github.com/CBY000724/coding-practice/tree/python-django/django) |
| [Node.js](https://github.com/CBY000724/coding-practice/tree/nodejs/node) | Express 라우팅, CRUD, EJS, 로그인, [JWT 인증](https://github.com/CBY000724/coding-practice/tree/nodejs/node/20261118/start07jwt) |

### 프론트엔드

| 분야 | 실제 코드 및 학습 내용 |
| --- | --- |
| [웹 기초](https://github.com/CBY000724/coding-practice/tree/web-basics) | [HTML](https://github.com/CBY000724/coding-practice/tree/web-basics/html), [CSS](https://github.com/CBY000724/coding-practice/tree/web-basics/css), [JavaScript](https://github.com/CBY000724/coding-practice/tree/web-basics/javascript) |
| [React](https://github.com/CBY000724/coding-practice/tree/react/react) | JSX, 상태와 이벤트, [라우팅](https://github.com/CBY000724/coding-practice/tree/react/react/20261125/10router), REST, TanStack Query, [Zustand](https://github.com/CBY000724/coding-practice/tree/react/react/20261126/14zustand) |

### 데이터베이스

| 분야 | 실제 코드 및 학습 내용 |
| --- | --- |
| [MySQL](https://github.com/CBY000724/coding-practice/tree/mysql/mysql) | HR 스키마, 조회 조건, 집계, 조인, 데이터 변경 |

### 협업·배포

| 분야 | 실제 코드 및 학습 내용 |
| --- | --- |
| [Docker · AWS EC2](https://github.com/CBY000724/coding-practice/tree/docker-aws) | [Docker 기본 명령](https://github.com/CBY000724/coding-practice/blob/docker-aws/docs/docker-basics.md), [EC2 수동 배포](https://github.com/CBY000724/coding-practice/blob/docker-aws/docs/ec2-deployment.md), [오류 해결 기록](https://github.com/CBY000724/coding-practice/blob/docker-aws/docs/troubleshooting.md), [Dockerfile](https://github.com/CBY000724/coding-practice/blob/docker-aws/examples/share-platform/Dockerfile) |

### 모바일 및 배포 자동화 학습

| 학습 분야 | 범위 | 확인 자료 |
| --- | --- | --- |
| Dart · Flutter | 언어 기초, 위젯 상태, 비동기 HTTP, Spring API 연동 실습 | [AI 활용 일지](https://app.notion.com/p/42ae828671258084be93cca797f16783) |
| CI/CD | GitHub Actions 및 배포 흐름 기초 | [AI 활용 일지](https://app.notion.com/p/42ae828671258084be93cca797f16783) |

현재 이 저장소에서 확인되는 공개 브랜치와 별도 학습 기록을 구분했습니다. 모바일·CI/CD 실습은 공개 코드 링크 대신 학습 기록으로 연결합니다.

## 프로젝트

실습과 별도로 진행한 프로젝트입니다. 대표 프로젝트인 동네 빌림을 먼저 배치했습니다.

| 프로젝트 | 서비스 내용 | 사용 기술 | 확인 자료 |
| --- | --- | --- | --- |
| **동네 빌림** | 물품 등록·검색, 대여 신청·관리, 후기·찜·결제 | Java, Spring Boot, Spring Security, JPA, Thymeleaf, H2 | [프로젝트 코드](https://github.com/CBY000724/share-platform#readme) |
| **동네소식** | 행사 검색·분류, 행사 등록·관리, 좋아요·댓글 | Node.js, Express, SQLite, EJS | [코드·실행 방법](https://github.com/CBY000724/town_event_project3#readme) |
| **계정 정보 관리** | 서비스별 사용자 이름·이메일·메모 등록·조회·수정·삭제 | Python, Django, MySQL, HTML, CSS | [코드·SQL·실행 영상](https://github.com/CBY000724/account-management-project#readme) |

### 프로젝트에서 맡은 일

- **동네 빌림** · 팀장, 회원가입·로그인·마이페이지·관리자 회원 관리, GitHub 병합, Render 배포, AWS EC2에서 Docker 수동 배포
- **동네소식** · 팀장, 회원가입·로그인·로그아웃, bcrypt 비밀번호 해시와 JWT 인증, GitHub 관리, Render 배포
- **계정 정보 관리** · Django 화면과 MySQL을 연결하는 계정 정보 CRUD 구현

구체적인 구현 내용과 문제 해결 경험은 [프로필 README](https://github.com/CBY000724#대표-프로젝트)에 정리했습니다.

## 학습 기록과 포트폴리오

- [Notion 개발 포트폴리오](https://app.notion.com/p/432e8286712581369567f42b06e31efe)
- [AI 활용 일지](https://app.notion.com/p/42ae828671258084be93cca797f16783) — 실제 작업 기록과 기술별 복습 예시 구분
