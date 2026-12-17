# Docker 기본 실습

이미지는 실행에 필요한 파일과 설정을 묶은 것이고, 컨테이너는 그 이미지를 실제로 실행한 환경입니다.

## 상태 확인

```bash
sudo docker images
sudo docker ps
sudo docker ps -a
sudo docker system df
```

- images: 저장된 이미지
- ps: 실행 중인 컨테이너
- ps -a: 종료된 컨테이너도 포함
- system df: 이미지·컨테이너·볼륨·빌드 캐시가 사용하는 공간

## 프로젝트 이미지 빌드와 실행

원본 프로젝트의 Dockerfile이 있는 폴더에서 실행했습니다.

```bash
sudo docker build -t share-platform-aws .
sudo docker run -d --name share-platform-aws -p 8082:10000 share-platform-aws
```

| 항목 | 뜻 |
| --- | --- |
| build | Dockerfile로 이미지 만들기 |
| -t share-platform-aws | 이미지 이름 지정 |
| 마지막 점(.) | 현재 폴더를 빌드에 사용 |
| run | 이미지로 새 컨테이너 실행 |
| -d | 터미널을 계속 붙잡지 않고 백그라운드 실행 |
| --name | 컨테이너 이름 지정 |
| -p 8082:10000 | 서버의 8082번으로 받은 요청을 컨테이너의 10000번으로 전달 |

## 실행 결과 확인

```bash
sudo docker ps -a --filter name=share-platform-aws
sudo docker logs --tail 60 share-platform-aws
curl -I http://localhost:8082/
```

컨테이너가 Up 상태인지, 앱 시작 로그가 있는지, HTTP 응답이 오는지를 각각 확인했습니다. 컨테이너가 실행 중이라는 사실만으로 모든 기능이 정상이라는 뜻은 아닙니다.

## 다시 켜기와 재시작

이미 만들어진 컨테이너는 docker start로 켤 수 있고, 실행 중인 컨테이너는 docker restart로 다시 시작할 수 있습니다.

```bash
sudo docker start share-platform-aws
sudo docker restart share-platform-aws
```

현재 H2 메모리 설정에서는 앱 재시작 시 데이터가 초기화되므로 재시작 전 시연 데이터 상태를 확인해야 합니다. 실제 배포 명령에는 자동 재시작 정책과 데이터 보관용 볼륨을 별도로 설정하지 않았습니다.
