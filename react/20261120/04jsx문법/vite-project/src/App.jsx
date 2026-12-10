import { useState } from 'react'
import heroImg from './assets/hero.png'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import './App.css'
import GreetingProps from './utils.jsx'
function ChildComponent(prop) {
  return (
    <div>
      {/* prop 객체를 통해 handleClick 함수에 접근합니다. */}
      <button onClick={prop.handleClick}>클릭하세요</button>
    </div>
  );
}

function App() {
  // 이벤트 핸들러
  const handleClick = () => {
    alert('버튼이 클릭되었습니다!');
  };
  const handleClick1 = () => {
    alert('handleClick1 이벤트 헨들러');
  };
  return (
    <div>
      {/* ChildComponent에 handleClick 함수를 prop으로 전달합니다. */}
      <ChildComponent handleClick={handleClick} />
      <ChildComponent handleClick={handleClick} />
      <ChildComponent handleClick={handleClick1} />
      <ChildComponent handleClick={()=>{
        alert("arrow function")}
      }/>


    </div>
  );
}

export default App;
