const express = require("express"); // express 모듈을 가져옵니다.
const app = express(); // Express 애플리케이션을 생성합니다.
const router = express.Router(); // Express Router 객체를 생성합니다.
const port = 3000; // 서버가 사용할 포트를 설정합니다.



//라우터를 사용하지 않았을때 다음과 같은 방법으로 라우팅하였다
app.get("/", (req, res) => { // 루트 경로에 대한 GET 요청 핸들러를 정의합니다.
  res.status(200).send("Hello Node!"); // 클라이언트에 "Hello Node!" 메시지를 응답합니다.
});

//바디파서 사용시 추가
app.use(express.json());
app.use(express.urlencoded({ extended: true }));

app.use(router); // 라우터를 사용하도록 설정합니다. (현재 추가된 경로는 없음)
app.use("/contacts", require("./routers/contactRoutes2")); // "/contacts" 경로로 들어오는 요청을 contactRoutes2 모듈로 라우팅합니다.

app.listen(port, () => { // 지정된 포트에서 서버를 실행합니다.
  console.log(`${port}번 포트에서 서버 실행 중`); // 서버가 실행 중임을 콘솔에 출력합니다.
});