import { useState } from "react";


const AGE_BAND_OPTIONS = [
  { label: "영유아/아동", value: "CHILD" },
  { label: "10대", value: "10S" },
  { label: "20대", value: "20S" },
  { label: "30대", value: "30S" },
  { label: "40대", value: "40S" },
  { label: "50대", value: "50S" },
  { label: "60대", value: "60S" },
  { label: "그외", value: "OTHER" },
];


export default function AgeBandRadioGroup() {
  const [selectedAgeBand, setSelectedAgeBand] = useState(AGE_BAND_OPTIONS[0].value);
  const [isSubmitting, setIsSubmitting] = useState(false);


  const handleSubmit = async (e) => {
    e.preventDefault();
    if (isSubmitting) return;


    setIsSubmitting(true);
    try {
      // 실제 API 호출 자리 (예: await fetch("/api/profile/age-band", ...))
      console.log("전송 데이터:", { ageBand: selectedAgeBand });
    } finally {
      setIsSubmitting(false);
    }
  };


  return (
    <form onSubmit={handleSubmit}>
      <h1>연령대 선택</h1>


      <div>
        {AGE_BAND_OPTIONS.map((option) => (
          <label key={option.value} style={{ marginRight: "12px" }}>
            <input
              type="radio"
              name="ageBand"
              value={option.value}
              checked={selectedAgeBand === option.value}
              onChange={(e) => setSelectedAgeBand(e.target.value)}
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
