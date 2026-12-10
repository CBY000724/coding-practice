import { useState } from "react";


const MAX_LENGTH = 100;


function TextArea() {
  const [text, setText] = useState("");
  const [isSubmitting, setIsSubmitting] = useState(false);


  const handleChange = (e) => {
    setText(e.target.value.slice(0, MAX_LENGTH));
  };


  const handleSubmit = async (e) => {
    e.preventDefault();

    const trimmed = text.trim();
    if (!trimmed) {
      alert("내용을 입력해주세요.");
      return;
    }

    setIsSubmitting(true);
    try {
      // 실제 API 호출 자리 (예: await fetch("/api/messages", ...))
      console.log("전송할 내용:", trimmed);
      setText("");
    } finally {
      setIsSubmitting(false);
    }
  };
  return (
    <div style={{ padding: "20px", maxWidth: "500px" }}>
      <h2>메시지 전송</h2>
      <form onSubmit={handleSubmit}>
        <textarea
          rows="5"
          value={text}
          onChange={handleChange}
          disabled={isSubmitting}
          placeholder={`내용을 입력하세요 (최대 ${MAX_LENGTH}자)`}
          style={{ width: "100%", display: "block" }}
        />
        <div style={{ textAlign: "right", fontSize: "14px", marginTop: "4px" }}>
          {text.length} / {MAX_LENGTH}
        </div>
        <button
          type="submit"
          disabled={isSubmitting || !text.trim()}
          style={{ marginTop: "10px", padding: "8px 16px" }}
        >
          {isSubmitting ? "전송 중..." : "전송하기"}
        </button>
      </form>
      <hr style={{ margin: "20px 0" }} />
      <div>
        <strong>미리보기</strong>
        <p style={{ whiteSpace: "pre-wrap" }}>
          {text || "내용이 없습니다."}
        </p>
      </div>
    </div>
  );
}


export default TextArea;
