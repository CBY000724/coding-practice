import { useState } from 'react'
import heroImg from './assets/hero.png'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import './App.css'
import SubComponent from './SubComponent.jsx'
import MyComponent from './MyComponent.jsx'

function App() {


  return (
    <>
      <div className="App">
        Hello React?
        <SubComponent/>
        <MyComponent/>
      </div>
      <SubComponent/>
    </>
  )
}

export default App
