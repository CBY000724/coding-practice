import { useParams, useNavigate } from 'react-router-dom'
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { getStudent, updateStudent } from '../api/students'

export default function StudentUpdate() {
  const { id } = useParams()
  const navigate = useNavigate()
  const queryClient = useQueryClient()

  // [SELECT] 단건 조회 (id가 있을 때만 요청)
  const { data: student, isPending, isError, error } = useQuery({
    queryKey: ['student', id],
    queryFn: () => getStudent(id),
    enabled: !!id,
  })

  // [UPDATE] 수정
  const updateMutation = useMutation({
    mutationFn: updateStudent,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['students'] })
      queryClient.invalidateQueries({ queryKey: ['student', id] })
      navigate(`/select/${id}`)
    },
  })

  const handleSubmit = (e) => {
    e.preventDefault()
    const formData = new FormData(e.target)
    const updatedData = {
      name: formData.get('name'),
      username: formData.get('username'),
      age: String(formData.get('age')),
      height: String(formData.get('height')),
      joinDate: formData.get('joinDate'),
    }
    updateMutation.mutate({ id, updatedData })
  }

  if (isPending) return <p>로딩 중...</p>
  if (isError) return <p>에러: {error.message}</p>

  return (
    <form onSubmit={handleSubmit}>
      <h2>학생 수정</h2>
      {updateMutation.isError && <p>에러: {updateMutation.error.message}</p>}

      <div>
        <input name="name" defaultValue={student.name} required />
      </div>
      <div>
        <input name="username" defaultValue={student.username} required />
      </div>
      <div>
        <input name="age" type="number" defaultValue={student.age} required />
      </div>
      <div>
        <input
          name="height"
          type="number"
          step="any"
          defaultValue={student.height}
          required
        />
      </div>
      <div>
        <input
          name="joinDate"
          type="datetime-local"
          step="1"
          defaultValue={student.joinDate?.replace(' ', 'T')}
          required
        />
      </div>

      <button type="submit" disabled={updateMutation.isPending}>
        {updateMutation.isPending ? '수정 중...' : '수정 완료'}
      </button>
      <button type="button" onClick={() => navigate(-1)} className="cancel">
        취소
      </button>
    </form>
  )
}
