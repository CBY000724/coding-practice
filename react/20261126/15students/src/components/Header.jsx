import { useNavigate, useLocation } from 'react-router-dom'

export default function Header() {
  const navigate = useNavigate()
  const location = useLocation()

  const getMode = () => {
    const path = location.pathname
    if (path === '/') return 'HOME'
    if (path.startsWith('/create')) return 'CREATE'
    if (path.startsWith('/select')) return 'SELECT'
    if (path.startsWith('/update')) return 'UPDATE'
    if (path.startsWith('/delete')) return 'DELETE'
    return 'HOME'
  }

  const getSelectedIdFromUrl = () => {
    const parts = location.pathname.split('/')
    if (parts.length >= 3) {
      const id = parts[2]
      return id ? id : null
    }
    return null
  }

  const mode = getMode()
  const selectedId = getSelectedIdFromUrl()

  const handleUpdateClick = () => {
    if (selectedId) {
      navigate(`/update/${selectedId}`)
    } else {
      alert('수정할 학생을 선택하세요')
    }
  }

  const handleDeleteClick = () => {
    if (selectedId) {
      navigate(`/delete/${selectedId}`)
    } else {
      alert('삭제할 학생을 선택하세요')
    }
  }

  return (
    <header>
      <h1>Student Info System</h1>
      <div className="menu-buttons">
        <button onClick={() => navigate('/create')}>CREATE</button>
        <button onClick={() => navigate('/select')}>SELECT</button>
        <button onClick={handleUpdateClick}>UPDATE</button>
        <button onClick={handleDeleteClick}>DELETE</button>
      </div>
      <p className="mode-indicator">현재 페이지: {mode}</p>
    </header>
  )
}