import { useNavigate } from 'react-router-dom'

export default function StudentDetail({ student }) {
  const navigate = useNavigate()

  return (
    <div className="student-detail">
      <h2>학생 상세보기</h2>
      <p><strong>이름:</strong> {student.name}</p>
      <p><strong>아이디:</strong> {student.username}</p>
      <p><strong>나이:</strong> {student.age}</p>
      <p><strong>키:</strong> {student.height}cm</p>
      <p><strong>가입일:</strong> {student.joinDate}</p>
      <div style={{ marginTop: '20px' }}>
        <button onClick={() => navigate(`/update/${student.id}`)}>수정</button>
        <button onClick={() => navigate(`/delete/${student.id}`)} className="cancel">
          삭제
        </button>
        <button onClick={() => navigate('/select')}>목록으로</button>
      </div>
    </div>
  )
}
