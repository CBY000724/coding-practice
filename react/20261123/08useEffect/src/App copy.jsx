import React, { useState, useEffect } from 'react';


function App() {
  const [count, setCount] = useState(0);
  const [count2, setCount2] = useState(0);


  // 1. 의존성 배열이 없는 경우: 렌더링될 때마다 매번 실행
  useEffect(() => {
    console.log('항상 실행됨 (리렌더링 시마다)');
  });


  // 2. 빈 의존성 배열 [] 인 경우: 컴포넌트가 처음 나타날 때(마운트)만 실행
  useEffect(() => {
    console.log('처음 한 번만 실행됨 (마운트 시)');
  }, []);


  // 3. 의존성 배열에 [count]가 있는 경우: count 값이 변경될 때만 실행
  useEffect(() => {
    console.log('count가 변경될 때 실행됨');
  }, [count]);


  return (
    <div style={{ padding: '20px', textAlign: 'center' }}>
      <h1>React useEffect 실습</h1>


      <div>
        <h2>Count: {count}</h2>
        <button onClick={() => setCount(prev => prev + 1)}>
          Increment count (Effect 발생)
        </button>
      </div>


      <hr />


      <div>
        <h2>Count2: {count2}</h2>
        <button onClick={() => setCount2(prev => prev + 1)}>
          Increment count2 (특정 Effect 제외)
        </button>
      </div>


      <p>콘솔 창(F12)을 열어 로그가 찍히는 타이밍을 확인해보세요.</p>
    </div>
  );
}
export default App;
