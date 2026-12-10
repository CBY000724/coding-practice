import React, { useState, useEffect } from 'react';

function App() {
  const [count, setCount] = useState(0);

  useEffect(() => {
    // 1. Effect 실행
    console.log('🟢 실행: count =', count);

    // 2. Cleanup 함수 정의
    return () => {
      console.log('🔴 클린업: count =', count);
    };
  }, [count]); // count가 변할 때마다 위 과정이 반복됨

  return (
    <div style={{ padding: '20px', textAlign: 'center' }}>
      <h1>useEffect Flow Test</h1>
      <p>현재 카운트: {count}</p>
      
      <button onClick={() => setCount(prev => prev + 1)}>
        Count 증가시키기
      </button>

      <div style={{ marginTop: '20px', color: '#666' }}>
        <p>버튼을 누르고 브라우저 개발자 도구(F12)의 Console을 확인하세요.</p>
      </div>
    </div>
  );
}

export default App;
