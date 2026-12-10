import { useState } from "react";


const FRUITS = ["사과", "바나나", "배"];


function CheckboxList() {
  const [selectedFruits, setSelectedFruits] = useState([]);
  const [isSubmitting, setIsSubmitting] = useState(false);


  const toggleFruit = (fruit) => {
    setSelectedFruits((prev) =>
      prev.includes(fruit)
        ? prev.filter((item) => item !== fruit)
        : [...prev, fruit]
    );
  };


  const handleSubmit = async (e) => {
    e.preventDefault();
    if (isSubmitting) return;


    if (selectedFruits.length === 0) {
      alert("과일을 하나 이상 선택해주세요.");
      return;
    }


    setIsSubmitting(true);
    try {
      // 실제 API 호출 자리 (예: await fetch("/api/fruits", ...))
      console.log("전송 데이터:", { fruits: selectedFruits });
    } finally {
      setIsSubmitting(false);
    }
  };


  return (
    <form onSubmit={handleSubmit}>
      <h1 className="font-bold">관심 과일 선택</h1>


      <ul>
        {FRUITS.map((fruit) => (
          <li key={fruit}>
            <label className="cursor-pointer flex items-center gap-x-3">
              <input
                type="checkbox"
                checked={selectedFruits.includes(fruit)}
                onChange={() => toggleFruit(fruit)}
                disabled={isSubmitting}
              />
              {fruit}
            </label>
          </li>
        ))}
      </ul>


      <p>선택된 과일: {selectedFruits.length > 0 ? selectedFruits.join(", ") : "없음"}</p>


      <button type="submit" disabled={isSubmitting}>
        {isSubmitting ? "전송 중..." : "전송"}
      </button>
    </form>
  );
}


export default CheckboxList;
