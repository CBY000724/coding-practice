const express = require("express"); // express 모듈을 가져옵니다.
const router = express.Router(); // Express Router 객체를 생성합니다.

router // "/contacts" 경로에서의 요청을 처리하기 위한 경로 설정
  .route("/") // 루트 경로 ("/contacts")에 대한 설정
  .get((req, res) => { // GET 요청 핸들러 정의
    res.status(200).send("Contacts Page"); // "Contacts Page" 메시지를 응답합니다.
  })
  .post((req, res) => {
    // 새 연락처 추가하기
    console.log(req.body);
    const { name, email, phone } = req.body;
    if (!name || !email || !phone) {
      return res.status(400).send("필수값이 입력되지 않았습니다.");
    }
    res.status(201).send("Create Contacts");
  });


router // "/contacts/:id" 경로에서의 요청을 처리하기 위한 경로 설정
  .route("/:id") // 특정 ID에 대한 설정
  .get((req, res) => { // GET 요청 핸들러 정의
    res.status(200).send(`View Contact for ID: ${req.params.id}`); // 특정 ID의 연락처 상세정보를 응답합니다.
  })
  .put((req, res) => { // PUT 요청 핸들러 정의
    res.status(200).send(`Update Contact for ID: ${req.params.id}`); // 특정 ID의 연락처를 수정했다는 메시지를 응답합니다.
  })
  .delete((req, res) => { // DELETE 요청 핸들러 정의
    res.status(200).send(`Delete Contact for ID: ${req.params.id}`); // 특정 ID의 연락처를 삭제했다는 메시지를 응답합니다.
  });

module.exports = router; // 라우터 객체를 모듈로 내보냅니다.
