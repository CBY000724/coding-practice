import { useParams, useNavigate } from 'react-router-dom'
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { deleteStudent, getStudent } from '../api/students'

export default function StudentDelete() {
  const { id } = useParams()
  const navigate = useNavigate()
  const queryClient = useQueryClient()

  // [SELECT] 삭제 대상 학생 조회
  const { data: student, isPending, isError, error } = useQuery({
    queryKey: ['student', id],
    queryFn: () => getStudent(id),
    enabled: !!id,
  })

  // [DELETE] 삭제
  const deleteMutation = useMutation({
    mutationFn: deleteStudent,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['students'] })
      queryClient.removeQueries({ queryKey: ['student', id] })
      navigate('/select')
    },
  })

  if (isPending) return <p>로딩 중...</p>
  if (isError || !student) {
    return <p>에러: {error?.message || '학생을 찾을 수 없습니다.'}</p>
  }

  return (
    <div className="student-delete">
      <p>
        <strong>{student.name}</strong> 학생을 삭제하시겠습니까?
      </p>
      {deleteMutation.isError && <p>에러: {deleteMutation.error.message}</p>}

      <button
        onClick={() => deleteMutation.mutate(id)}
        disabled={deleteMutation.isPending}
      >
        {deleteMutation.isPending ? '삭제 중...' : '삭제'}
      </button>
      <button onClick={() => navigate(-1)} className="cancel">
        취소
      </button>
    </div>
  )
}
