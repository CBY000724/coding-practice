import { useState } from "react";




const GENDER_OPTIONS = [
  { value: "MALE", label: "남성" },
  { value: "FEMALE", label: "여성" },
  { value: "OTHER", label: "기타" },
];




const ROLE_OPTIONS = [
  { value: "FRONTEND", label: "프론트엔드" },
  { value: "BACKEND", label: "백엔드" },
  { value: "FULLSTACK", label: "풀스택" },
];




const SKILL_OPTIONS = [
  { value: "REACT", label: "React" },
  { value: "SPRING", label: "Spring Boot" },
  { value: "SQL", label: "SQL" },
];




const pad2 = (n) => String(n).padStart(2, "0");




function getLocalDateTimeWithSeconds() {
  const d = new Date();
  return (
    `${d.getFullYear()}-${pad2(d.getMonth() + 1)}-${pad2(d.getDate())}` +
    `T${pad2(d.getHours())}:${pad2(d.getMinutes())}:${pad2(d.getSeconds())}`
  );
}




function getTodayDate() {
  const d = new Date();
  return `${d.getFullYear()}-${pad2(d.getMonth() + 1)}-${pad2(d.getDate())}`;
}




function formatDisplayDateTime(value) {
  return value ? value.replace("T", " ") : "-";
}




function createInitialForm() {
  return {
    username: "",
    password: "",
    address: "",
    gender: "MALE",
    role: "FULLSTACK",
    skills: ["REACT"],
    birthDate: getTodayDate(),
    scheduledAt: getLocalDateTimeWithSeconds(),
  };
}




export default function App() {
  const [form, setForm] = useState(createInitialForm);
  const [skillFilter, setSkillFilter] = useState("");
  const [isSubmitting, setIsSubmitting] = useState(false);

  const visibleSkills = SKILL_OPTIONS.filter((item) =>
    item.label.toLowerCase().includes(skillFilter.trim().toLowerCase())
  );

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;

    if (type === "checkbox") {
      setForm((prev) => {
        const exists = prev.skills.includes(value);
        const nextSkills = checked
          ? exists
            ? prev.skills
            : [...prev.skills, value]
          : prev.skills.filter((item) => item !== value);

        return { ...prev, skills: nextSkills };
      });
      return;
    }

    setForm((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (isSubmitting || !form.username.trim() || !form.scheduledAt) return;

    setIsSubmitting(true);
    try {
      // 실제 API 전송 시: await fetch("/api/members", { method: "POST", body: JSON.stringify(form) })
      console.log("전송할 form 데이터:", form);
    } finally {
      setIsSubmitting(false);
    }
  };

  return (
    <form onSubmit={handleSubmit} style={{ padding: "20px", maxWidth: "480px" }}>
      <div style={{ marginBottom: "12px" }}>
        <label htmlFor="username">아이디</label>
        <input
          id="username"
          name="username"
          type="text"
          value={form.username}
          onChange={handleChange}
          disabled={isSubmitting}
        />
      </div>

      <div style={{ marginBottom: "12px" }}>
        <label htmlFor="password">비밀번호</label>
        <input
          id="password"
          name="password"
          type="password"
          value={form.password}
          onChange={handleChange}
          disabled={isSubmitting}
        />
      </div>

      <div style={{ marginBottom: "12px" }}>
        <label htmlFor="address">주소</label>
        <input
          id="address"
          name="address"
          type="text"
          value={form.address}
          onChange={handleChange}
          disabled={isSubmitting}
        />
      </div>

      <fieldset style={{ marginBottom: "12px" }}>
        <legend>성별 (라디오)</legend>
        {GENDER_OPTIONS.map((opt) => (
          <label key={opt.value} style={{ marginRight: "12px" }}>
            <input
              type="radio"
              name="gender"
              value={opt.value}
              checked={form.gender === opt.value}
              onChange={handleChange}
              disabled={isSubmitting}
            />
            {opt.label}
          </label>
        ))}
      </fieldset>

      <div style={{ marginBottom: "12px" }}>
        <label htmlFor="role">직무 (셀렉트)</label>
        <select
          id="role"
          name="role"
          value={form.role}
          onChange={handleChange}
          disabled={isSubmitting}
        >
          {ROLE_OPTIONS.map((opt) => (
            <option key={opt.value} value={opt.value}>
              {opt.label}
            </option>
          ))}
        </select>
      </div>

      <fieldset style={{ marginBottom: "12px" }}>
        <legend>보유 기술 (체크박스 + 필터)</legend>
        <input
          type="text"
          placeholder="기술 검색"
          value={skillFilter}
          onChange={(e) => setSkillFilter(e.target.value)}
          disabled={isSubmitting}
          style={{ marginBottom: "8px", display: "block" }}
        />
        {visibleSkills.map((opt) => (
          <label key={opt.value} style={{ marginRight: "12px" }}>
            <input
              type="checkbox"
              name="skills"
              value={opt.value}
              checked={form.skills.includes(opt.value)}
              onChange={handleChange}
              disabled={isSubmitting}
            />
            {opt.label}
          </label>
        ))}
      </fieldset>

      <div style={{ marginBottom: "12px" }}>
        <label htmlFor="birthDate">기준 일자 (날짜)</label>
        <input
          id="birthDate"
          name="birthDate"
          type="date"
          value={form.birthDate}
          onChange={handleChange}
          disabled={isSubmitting}
        />
      </div>

      <div style={{ marginBottom: "12px" }}>
        <label htmlFor="scheduledAt">예약 일시 (초 단위 LocalDateTime)</label>
        <input
          id="scheduledAt"
          name="scheduledAt"
          type="datetime-local"
          step="1"
          value={form.scheduledAt}
          onChange={handleChange}
          disabled={isSubmitting}
        />
        <p style={{ marginTop: "6px", fontSize: "13px" }}>
          표시 형식: {formatDisplayDateTime(form.scheduledAt)}
        </p>
      </div>

      <button type="submit" disabled={isSubmitting || !form.scheduledAt}>
        {isSubmitting ? "저장 중..." : "저장"}
      </button>
    </form>
  );
}
