# Docker · AWS EC2 배포 실습

교육과정에서 진행한 Docker 실습과 동네 빌림의 EC2 수동 배포 과정을 정리했습니다.  
완성된 프로젝트를 서버에 올리고, 실행 상태와 외부 접속을 확인하는 과정까지 실습했습니다.

| 실습 | 내용 | 자료 |
| --- | --- | --- |
| Docker 기본 명령 | 이미지·컨테이너 조회, 백그라운드 실행, 포트 연결, 로그 확인 | [기본 명령 정리](docs/docker-basics.md) |
| EC2 수동 배포 | SSH 접속, 소스 다운로드, 이미지 빌드, 컨테이너 실행 | [배포 과정과 확인 결과](docs/ec2-deployment.md) |
| 오류 확인 | 컨테이너 이름 오타, Docker 권한, Oracle 메모리 부족 확인 | [문제와 해결 과정](docs/troubleshooting.md) |
| Dockerfile 읽기 | 빌드 단계와 실행 단계, Java 25, 실행 포트 설정 | [배포 당시 Dockerfile](examples/share-platform/Dockerfile) |

## 직접 진행한 과정

1. SSH로 EC2 Ubuntu 서버에 접속했습니다.
2. 메모리·디스크·기존 컨테이너 상태를 확인했습니다.
3. GitHub의 develop 브랜치에서 프로젝트 소스를 받았습니다.
4. Dockerfile로 실행 이미지를 빌드했습니다.
5. EC2의 8082번 포트를 컨테이너의 10000번 포트에 연결했습니다.
6. Spring Boot 시작 로그와 HTTP 200 응답을 확인했습니다.
7. 웹 접속용 포트와 SSH 관리용 포트의 접근 범위를 구분했습니다.

**실습 환경** · AWS EC2, Ubuntu, Docker, Java 25, Spring Boot, Gradle, H2  
**실습 방식** · SSH 명령으로 직접 수행한 수동 배포

CI/CD 자동 배포, HTTPS, 외부 DB 연결은 이 실습 범위에 포함하지 않았습니다. 현재 시연 설정의 H2 메모리 데이터는 앱이 다시 시작되면 초기화됩니다.

> 이 브랜치는 실습 기록입니다. 실행용 프로젝트 전체는 포함하지 않았으며, 예제 Dockerfile은 원본 프로젝트 폴더에서 사용합니다.

[동네 빌림 원본 프로젝트](https://github.com/CBY000724/share-platform/tree/develop/project) · [전체 개발 실습 모음](https://github.com/CBY000724/coding-practice)
