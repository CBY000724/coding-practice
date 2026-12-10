import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useMutation, useQueryClient } from '@tanstack/react-query'
import { addStudent } from '../api/students'

function getKSTDate() {
  const now = new Date()
  const kstDate = new Date(now.getTime() + 9 * 60 * 60 * 1000)
  return kstDate.toISOString().slice(0, 19)
}

export default function StudentCreate() {
  const navigate = useNavigate()
  const queryClient = useQueryClient()

  const [student, setStudent] = useState({
    name: '홍길동',
    username: 'hong123',
    age: '20',
    height: '170',
    joinDate: getKSTDate(),
  })

  // [INSERT] 추가
  const addMutation = useMutation({
    mutationFn: addStudent,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['students'] })
      navigate('/select')
    },
  })

  const handleChange = (e) => {
    const { name, value } = e.target
    setStudent((prev) => ({ ...prev, [name]: value }))
  }

  const handleSubmit = (e) => {
    e.preventDefault()
    addMutation.mutate({
      ...student,
      isChecked: false,
    })
  }

  return (
    <form onSubmit={handleSubmit}>
      <h2>학생 추가 (useMutation 적용)</h2>
      {addMutation.isError && <p>에러: {addMutation.error.message}</p>}

      <div>
        <input
          name="name"
          placeholder="이름"
          value={student.name}
          onChange={handleChange}
          required
        />
      </div>
      <div>
        <input
          name="username"
          placeholder="아이디"
          value={student.username}
          onChange={handleChange}
          required
        />
      </div>
      <div>
        <input
          name="age"
          type="number"
          placeholder="나이"
          value={student.age}
          onChange={handleChange}
          required
        />
      </div>
      <div>
        <input
          name="height"
          type="number"
          step="any"
          placeholder="키(cm)"
          value={student.height}
          onChange={handleChange}
          required
        />
      </div>
      <div>
        <input
          name="joinDate"
          type="datetime-local"
          step="1"
          value={student.joinDate}
          onChange={handleChange}
          required
          readOnly
        />
      </div>

      <button type="submit" disabled={addMutation.isPending}>
        {addMutation.isPending ? '등록 중...' : '등록'}
      </button>
    </form>
  )
}
