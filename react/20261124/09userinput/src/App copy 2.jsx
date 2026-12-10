import { useState } from "react";


function getLocalDateTimeWithSeconds() {
  const d = new Date();
  const pad = (n) => String(n).padStart(2, "0");


  const yyyy = d.getFullYear();
  const mm = pad(d.getMonth() + 1);
  const dd = pad(d.getDate());
  const hh = pad(d.getHours());
  const min = pad(d.getMinutes());
  const ss = pad(d.getSeconds());


  return `${yyyy}-${mm}-${dd}T${hh}:${min}:${ss}`;
}


function formatDisplayDateTime(value) {//value 가 비어 있으면  - 로 표시
  return value ? value.replace("T", " ") : "-";
}


export default function App() {
//함수 이름을 넘기면 실행결과가 기본값으로 세팅된다.
  const [dateTime, setDateTime] = useState(getLocalDateTimeWithSeconds);
  const [isSubmitting, setIsSubmitting] = useState(false);


  const handleChange = (e) => {
    setDateTime(e.target.value);
  };
//async 안에 비동기 함수가 있는데 기다렸다가 실행하고 싶으면 await 
//사용 하면되고 안기다리고 실행하고 싶으면 awiat 안쓰면된다. 
  const handleSubmit = async (e) => { //async 비동기 처리하기 위해서 사용
    e.preventDefault();
    if (isSubmitting || !dateTime) return;


    setIsSubmitting(true);
    try {
      // 백엔드 LocalDateTime 매핑용 ISO-like 문자열(YYYY-MM-DDTHH:mm:ss) 전송
      console.log("전송할 LocalDateTime:", dateTime);
    } finally {
      setIsSubmitting(false);
    }
  };


  return (
    <form onSubmit={handleSubmit} style={{ padding: "20px", maxWidth: "420px" }}>
      <label htmlFor="local-datetime" style={{ display: "block", marginBottom: "6px" }}>
        일시 선택 (초 단위)
      </label>


      <input
        id="local-datetime"
        name="localDateTime"
        type="datetime-local"
        step="1"
        value={dateTime}
        onChange={handleChange}
        disabled={isSubmitting}
      />


      <p style={{ marginTop: "8px", fontSize: "14px", color: "#555" }}>
        표시 형식: {formatDisplayDateTime(dateTime)}
      </p>


      <button type="submit" disabled={isSubmitting || !dateTime} style={{ marginTop: "12px" }}>
        {isSubmitting ? "저장 중..." : "저장"}
      </button>
    </form>
  );
}
