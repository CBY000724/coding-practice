import { useParams, useNavigate } from 'react-router-dom'
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { getStudents, updateStudent } from '../api/students'
import StudentDetail from './StudentDetail'

export default function StudentSelect() {
  const { id: selectedId } = useParams()
  const navigate = useNavigate()
  const queryClient = useQueryClient()

  // [SELECT] 목록 조회
  const { data: students, isPending, isError, error } = useQuery({
    queryKey: ['students'],
    queryFn: getStudents,
  })

  // [UPDATE] 체크박스 상태 변경
  const checkMutation = useMutation({
    mutationFn: updateStudent,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['students'] })
    },
  })

  if (isPending) return <p>로딩 중...</p>
  if (isError) return <p>에러: {error.message}</p>

  const selectedStudent = students.find((s) => String(s.id) === selectedId)

  return (
    <>
      <div className="student-list">
        <h2>학생 목록</h2>
        <table>
          <thead>
            <tr>
              <th>선택</th>
              <th>ID</th>
              <th>이름</th>
              <th>아이디</th>
              <th>나이</th>
              <th>키</th>
              <th>가입일</th>
              <th>상세</th>
            </tr>
          </thead>
          <tbody>
            {students.map((student) => {
              const isSelectedForDetail = String(student.id) === selectedId
              return (
                <tr
                  key={student.id}
                  className={student.isChecked ? 'highlighted-row' : ''}
                >
                  <td>
                    <input
                      type="checkbox"
                      checked={student.isChecked || false}
                      disabled={checkMutation.isPending}
                      onChange={() =>
                        checkMutation.mutate({
                          id: student.id,
                          updatedData: { isChecked: !student.isChecked },
                        })
                      }
                    />
                  </td>
                  <td>{student.id}</td>
                  <td>{student.name}</td>
                  <td>{student.username}</td>
                  <td>{student.age}</td>
                  <td>{student.height}cm</td>
                  <td>{student.joinDate}</td>
                  <td>
                    {isSelectedForDetail ? (
                      <strong>선택됨</strong>
                    ) : (
                      <button onClick={() => navigate(`/select/${student.id}`)}>
                        보기
                      </button>
                    )}
                  </td>
                </tr>
              )
            })}
          </tbody>
        </table>
      </div>
      {selectedStudent ? (
        <StudentDetail student={selectedStudent} />
      ) : (
        <p>학생을 선택하세요.</p>
      )}
    </>
  )
}
