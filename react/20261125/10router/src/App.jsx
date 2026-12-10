import { useState } from 'react'
import {BrowserRouter, Routes, Route, Link, useParams} from 'react-router-dom'
import './App.css'

const Home = () =><h2>홈 페이지</h2>;
const About = () =><h2>소개 페이지</h2>;
const Day = () =>{
  const {day} = useParams();
  return <h2>{day}일차 학습 페이지</h2>
}
const EmptyPage = () =>{
  return(
  <div>
    <h2>잘못된 페이지입니다.</h2>
    <Link to="/">홈으로 돌아가기</Link>
  </div>
  )
}

function App() {
  

  return (
    <>
    <BrowserRouter>
      <nav>
        <Link to ='/'>홈</Link>
        <Link to ='/about'>소개</Link>
        <Link to ='/day/1'>1일차</Link>
        <Link to ='/day/2'>2일차</Link>
        <Link to ='/wrong-address'>잘못된 주소</Link>
      </nav>
      <Routes>
        <Route path='/' element={<Home/>}/>
        <Route path='/about' element={<About/>}/>
        <Route path='/day/:day' element={<Day/>}/>
        <Route path='*' element={<EmptyPage/>}/>
      </Routes>
    </BrowserRouter>
    </>
  )
}

export default App
