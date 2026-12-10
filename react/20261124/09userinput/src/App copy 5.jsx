import { useState } from "react";
import Modal from "/Modal";


function App() {
  const [isOpen, setIsOpen] = useState(false);  // 모달 열림/닫힘 상태 관리


  return (
    <div style={{ padding: "50px" }}>
      <h1>React Portal 테스트</h1>
      <button onClick={() => setIsOpen(true)}>모달 열기</button>


      {/* isOpen이 true일 때만 Modal 렌더링 */}
      {isOpen && (
        <Modal>
          <h2>반가워요!</h2>
          <p>이것은 Portal로 만들어진 모달입니다.</p>
          <button onClick={() => setIsOpen(false)}>닫기</button>
        </Modal>
      )}
    </div>
  );
}
export default App
