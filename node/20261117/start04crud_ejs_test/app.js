const express = require('express');
const app = express();

// EJS 설정
app.set('view engine', 'ejs');
app.set('views', './views');

// 라우팅 설정
app.get('/', (req, res) => {
    const data = {
        title: '아이템 목록 페이지',
        message: 'EJS와 Express 연동 테스트',
        items: ['사과', '바나나', '오렌지', '포도']
    };
    res.render('index', data);
});

// 서버 실행
const PORT = 3000;
app.listen(PORT, () => {
    console.log(`서버가 http://localhost:${PORT} 에서 실행 중입니다.`);
});
