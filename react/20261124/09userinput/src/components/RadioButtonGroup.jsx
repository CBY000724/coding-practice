import { useState } from "react";

const GENDER_OPTIONS = [
  { label: "남성", value: "M" },
  { label: "여성", value: "W" },
];

export default function RadioButtonGroup() {
  const [selectedGender, setSelectedGender] = useState("M");
  const [isSubmitting, setIsSubmitting] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (isSubmitting) return;

    setIsSubmitting(true);
    try {
      // 실제 API 호출 자리 (예: await fetch("/api/profile/gender", ...))
      console.log("전송 데이터:", { gender: selectedGender });
    } finally {
      setIsSubmitting(false);
    }
  };

  return (
    <form onSubmit={handleSubmit}>
      <h1>성별 선택</h1>
      <div>
        {GENDER_OPTIONS.map((option) => (
          <label key={option.value} style={{ marginRight: "12px" }}>
            <input
              type="radio"
              name="gender"
              value={option.value}
              checked={selectedGender === option.value}
              onChange={(e) => setSelectedGender(e.target.value)}
              disabled={isSubmitting}
            />
            {option.label}
          </label>
        ))}
      </div>
      <button type="submit" disabled={isSubmitting} style={{ marginTop: "12px" }}>
        {isSubmitting ? "저장 중..." : "저장"}
      </button>
    </form>
  );
}

