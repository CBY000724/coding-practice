import { createPortal } from "react-dom";


function Modal({ children }) {  // children: 모달 내부에 들어올 컨텐츠
    // 모달 배경 스타일 (전체 화면 덮는 반투명 검정)
    const style1 = {
        position: "fixed",
        top: 0,
        left: 0,
        right: 0,
        bottom: 0,
        backgroundColor: "rgba(0, 0, 0, 0.5)",
        display: "flex",
        alignItems: "center",
        justifyContent: "center",
    };


    // createPortal로 JSX를 document.body로 전송
    return createPortal(
        <div style={style1}>
            <div style={{ backgroundColor: "white", padding: "20px", borderRadius: "8px" }}>
                {children}
            </div>
        </div>,
        document.body  // 두 번째 인자: 렌더링할 DOM 위치
    );
}


export default Modal;
