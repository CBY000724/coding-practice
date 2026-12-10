import { BrowserRouter as Router, Routes, Route } from 'react-router-dom'
import './App.css'
import Header from './components/Header'
import StudentCreate from './components/StudentCreate'
import StudentSelect from './components/StudentSelect'
import StudentUpdate from './components/StudentUpdate'
import StudentDelete from './components/StudentDelete'
import EmptyPage from './components/EmptyPage'


export default function App() {
  return (
    <Router>
      <div className="app-container">
        <Header />
        <main>
          <Routes>
            <Route path="/" element={<p>메뉴를 선택해주세요.</p>} />
            <Route path="/create" element={<StudentCreate />} />

            <Route path="/select" element={<StudentSelect />} />
            <Route path="/select/:id" element={<StudentSelect />} />

            <Route path="/update/:id" element={<StudentUpdate />} />

            <Route path="/delete/:id" element={<StudentDelete />} />

            <Route path="*" element={<EmptyPage />} />
          </Routes>
        </main>
      </div>
    </Router>
  )
}