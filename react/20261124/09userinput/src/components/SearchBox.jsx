import { useState } from "react";

function SearchBox() {
  const [keyword, setKeyword] = useState("");

  const handleSubmit = (e) => {
    e.preventDefault();
    const trimmed = keyword.trim();
    if (!trimmed) return;

    console.log("검색 실행:", trimmed);
  };

  const handleClear = () => {
    setKeyword("");
  };

  return (
    <form onSubmit={handleSubmit} style={{ padding: "20px" }}>
      <label htmlFor="search-input">검색어 : </label>
      <input
        id="search-input"
        type="text"
        value={keyword}
        onChange={(e) => setKeyword(e.target.value)}
        placeholder="검색어를 입력하세요"
      />
      {keyword && (
        <button type="button" onClick={handleClear}>
          지우기
        </button>
      )}
      <button type="submit">검색</button>
    </form>
  );
}

export default SearchBox;
