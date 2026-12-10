import { useState } from 'react'
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import './App.css'

//crud 작업 미리 함수로 만들기
let db = null; // 최초 1회만 초기화

// [SELECT] 목록 조회
async function getUsers() {
  const res = await fetch("https://jsonplaceholder.typicode.com/users");
  if (!res.ok) throw new Error("조회 실패");
  const users = await res.json();

  // 최초 1회만 서버 데이터로 초기화
  if (db === null) db = users;
  return [...db];
}

// [INSERT] 추가
async function addUser(name) {
  const res = await fetch("https://jsonplaceholder.typicode.com/users", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ name }),
  });
  if (!res.ok) throw new Error("추가 실패");

  // 서버는 저장 안 하므로 로컬 db에 반영
  const created = { id: Date.now(), name };
  db = [...db, created];
  return created;
}

// [UPDATE] 수정
async function updateUser({ id, name }) {
  const res = await fetch(
    `https://jsonplaceholder.typicode.com/users/${id}`,
    {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ id, name }),
    }
  );
  if (!res.ok) throw new Error("수정 실패");

  db = db.map((u) => (u.id === id ? { ...u, name } : u));
  return { id, name };
}

// [DELETE] 삭제
async function deleteUser(id) {
  const res = await fetch(
    `https://jsonplaceholder.typicode.com/users/${id}`,
    { method: "DELETE" }
  );
  if (!res.ok) throw new Error("삭제 실패");

  db = db.filter((u) => u.id !== id);
  return { id };
}


export default function App() {
  const [name, setName] = useState("");
  const [editingId, setEditingId] = useState(null);
  const [editingName, setEditingName] = useState("");
  const queryClient = useQueryClient();

  // [SELECT] 목록 조회
  const { data: users, isPending, isError, error } = useQuery({
    queryKey: ["users"],
    queryFn: getUsers,
  });

  // [INSERT] 추가
  const addMutation = useMutation({
    mutationFn: addUser,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["users"] });
      setName("");
    },
  });

  // [UPDATE] 수정
  const updateMutation = useMutation({
    mutationFn: updateUser,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["users"] });
      setEditingId(null);
      setEditingName("");
    },
  });

  // [DELETE] 삭제
  const deleteMutation = useMutation({
    mutationFn: deleteUser,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["users"] });
    },
  });

  const startEdit = (user) => {
    setEditingId(user.id);
    setEditingName(user.name);
  };

  const cancelEdit = () => {
    setEditingId(null);
    setEditingName("");
  };

  if (isPending) return <p>로딩 중...</p>;
  if (isError) return <p>에러: {error.message}</p>;

  return (
    <div style={{ padding: 20, fontFamily: "sans-serif", maxWidth: 500 }}>
      <h1>유저 관리</h1>

      {/* [INSERT] 입력 */}
      <form
        onSubmit={(e) => {
          e.preventDefault();
          if (!name.trim()) return;
          addMutation.mutate(name.trim());
        }}
        style={{ display: "flex", gap: 8, marginBottom: 16 }}
      >
        <input
          value={name}
          onChange={(e) => setName(e.target.value)}
          placeholder="이름 입력"
          disabled={addMutation.isPending}
        />
        <button type="submit" disabled={addMutation.isPending}>
          {addMutation.isPending ? "추가 중..." : "추가"}
        </button>
      </form>

      {/* [SELECT / UPDATE / DELETE] 목록 */}
      <ul>
        {users.map((u) => (
          <li
            key={u.id}
            style={{ display: "flex", gap: 8, marginBottom: 4, alignItems: "center" }}
          >
            {editingId === u.id ? (
              <>
                <input
                  value={editingName}
                  onChange={(e) => setEditingName(e.target.value)}
                  disabled={updateMutation.isPending}
                  style={{ flex: 1 }}
                />
                <button
                  type="button"
                  onClick={() => {
                    if (!editingName.trim()) return;
                    updateMutation.mutate({
                      id: u.id,
                      name: editingName.trim(),
                    });
                  }}
                  disabled={updateMutation.isPending}
                >
                  {updateMutation.isPending ? "저장 중..." : "저장"}
                </button>
                <button
                  type="button"
                  onClick={cancelEdit}
                  disabled={updateMutation.isPending}
                >
                  취소
                </button>
              </>
            ) : (
              <>
                <span style={{ flex: 1 }}>{u.name}</span>
                <button
                  type="button"
                  onClick={() => startEdit(u)}
                  disabled={updateMutation.isPending || deleteMutation.isPending}
                >
                  수정
                </button>
                <button
                  type="button"
                  onClick={() => deleteMutation.mutate(u.id)}
                  disabled={deleteMutation.isPending}
                >
                  삭제
                </button>
              </>
            )}
          </li>
        ))}
      </ul>
    </div>
  );
}
