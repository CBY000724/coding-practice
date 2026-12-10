// studentProject의 json-server (http://localhost:3001/students) 와 통신하는 API 함수
const BASE_URL = 'http://localhost:3001/students'

// [SELECT] 전체 목록 조회
export async function getStudents() {
  const res = await fetch(BASE_URL)
  if (!res.ok) throw new Error('조회 실패')
  return res.json()
}

// [SELECT] 단건 상세 조회
export async function getStudent(id) {
  const res = await fetch(`${BASE_URL}/${id}`)
  if (!res.ok) throw new Error('학생 정보를 불러올 수 없습니다.')
  return res.json()
}

// [INSERT] 학생 추가
export async function addStudent(newStudent) {
  const res = await fetch(BASE_URL, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(newStudent),
  })
  if (!res.ok) throw new Error('등록 실패')
  return res.json()
}

// [UPDATE] 학생 수정 (부분 수정으로 isChecked 등 기존 필드 유지)
export async function updateStudent({ id, updatedData }) {
  const res = await fetch(`${BASE_URL}/${id}`, {
    method: 'PATCH',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(updatedData),
  })
  if (!res.ok) throw new Error('수정 실패')
  return res.json()
}

// [DELETE] 학생 삭제
export async function deleteStudent(id) {
  const res = await fetch(`${BASE_URL}/${id}`, {
    method: 'DELETE',
  })
  if (!res.ok) throw new Error('삭제 실패')
  return res.json()
}
