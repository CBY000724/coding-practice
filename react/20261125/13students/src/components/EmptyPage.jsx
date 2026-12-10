import { Link } from 'react-router-dom'

export default function EmptyPage() {
  return (
    <div className="empty-page">
      <h2>잘못된 접근입니다.</h2>
      <Link to="/select">목록으로 돌아가기</Link>
    </div>
  )
}
