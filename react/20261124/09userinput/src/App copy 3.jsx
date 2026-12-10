import { useState } from "react";

export default function App() {
  const [form, setForm] = useState({
    username: "",
    password: "",
    address: "",
  });

  const handleChange = (e) => {
    const { name, value } = e.target;

    setForm((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    console.log("제출 데이터:", form);
  };

  return (
    <form onSubmit={handleSubmit} style={{ padding: "20px", maxWidth: "400px" }}>
      <div style={{ marginBottom: "10px" }}>
        <input
          name="username"
          type="text"
          placeholder="아이디"
          value={form.username}
          onChange={handleChange}
        />
      </div>

      <div style={{ marginBottom: "10px" }}>
        <input
          name="password"
          type="password"
          placeholder="비밀번호"
          value={form.password}
          onChange={handleChange}
        />
      </div>

      <div style={{ marginBottom: "10px" }}>
        <input
          name="address"
          type="text"
          placeholder="주소"
          value={form.address}
          onChange={handleChange}
        />
      </div>

      <button type="submit">확인</button>
    </form>
  );
}
