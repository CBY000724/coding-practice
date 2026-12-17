# 동네 빌림 EC2 수동 배포

## 1. 서버에 접속

로컬 Git Bash에서 SSH 개인 키 파일이 있는 경로를 지정해 접속했습니다. 아래 대문자 부분은 본인 환경의 값으로 바꿔야 합니다.

```bash
ssh -i "PATH_TO_KEY.pem" ubuntu@EC2_PUBLIC_DNS
```

개인 키 파일과 실제 비밀번호는 저장소에 포함하지 않았습니다.

## 2. 자원과 기존 실행 상태 확인

```bash
free -h
df -h /
sudo docker ps -a
sudo docker images
sudo docker system df
```

실습 서버는 메모리가 약 2GB였습니다. 이전 Oracle·영화 앱 테스트 컨테이너와 이미지를 확인한 뒤 정리해, 디스크 여유 공간을 약 6.7GB에서 21GB로 확보했습니다. 삭제 전에는 대상 이름과 사용 여부를 확인했습니다.

## 3. 원본 프로젝트 받기

```bash
mkdir -p ~/deploy
cd ~/deploy
git clone --branch develop --single-branch https://github.com/CBY000724/share-platform.git share-platform-aws
cd share-platform-aws/project
ls
```

Dockerfile, build.gradle, gradlew, src가 있는 프로젝트 폴더에서 빌드했습니다.

## 4. 이미지 빌드와 컨테이너 실행

```bash
sudo docker build -t share-platform-aws .
sudo docker run -d --name share-platform-aws -p 8082:10000 share-platform-aws
```

Dockerfile 내부에서 Gradle로 JAR를 만들기 때문에 로컬에서 만든 JAR를 따로 옮기지 않았습니다. 빌드 단계는 JDK, 실행 단계는 JRE 이미지를 사용합니다. Dockerfile의 bootJar -x test는 테스트를 제외한 빌드이며, 테스트 통과를 의미하지 않습니다.

## 5. 서버 내부에서 확인

```bash
sudo docker ps -a --filter name=share-platform-aws
sudo docker logs --tail 60 share-platform-aws
curl -I http://localhost:8082/
```

실습에서 확인한 결과:

- 컨테이너 상태: Up
- 앱 로그: Tomcat started on port 10000 / Started ProjectApplication
- 서버 내부 HTTP 응답: HTTP/1.1 200

## 6. 외부 접속 설정

EC2 보안 그룹에서 다음처럼 용도를 나눠 설정했습니다.

| 포트 | 용도 | 접근 범위 |
| --- | --- | --- |
| 8082 | 시연 사이트 접속 | IPv4 전체(0.0.0.0/0) |
| 22 | SSH 서버 관리 | 접속하는 장소의 공인 IP 한 개(/32) |

외부 브라우저에서는 http://EC2_PUBLIC_IP:8082 로 접속합니다. 서버 내부의 localhost 주소는 다른 사람에게 공유할 접속 주소가 아닙니다. 접속 장소나 EC2의 공인 IP가 바뀌면 해당 설정과 주소를 다시 확인해야 합니다.

## 설정과 실습 범위

- H2는 jdbc:h2:mem:share-platform 설정으로 실행했습니다.
- 초기 시연 데이터를 사용하며 앱 재시작 시 변경 데이터가 사라집니다.
- 컨테이너는 백그라운드로 실행하므로 SSH 창을 닫아도 계속 실행됩니다.
- EC2를 중지하면 사이트도 접속할 수 없습니다.
- 자동 재시작 정책, HTTPS, 외부 DB, 자동 배포는 별도 구성하지 않았습니다.

[원본 Dockerfile](https://github.com/CBY000724/share-platform/blob/develop/project/Dockerfile)
