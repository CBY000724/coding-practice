import { useState } from 'react'
import heroImg from './assets/hero.png'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import './App.css'
import SearchBox from './components/SearchBox'
import CheckboxList from './components/CheckBoxList'
import RadioButtonGroup from './components/RadioButtonGroup'
import TextArea from './components/TextArea'
import AgeBandRadioGroup from './components/AgeBandRadioGroup'

function App() {
  

  return (
    <>
      <SearchBox/>
      <CheckboxList/>
      <RadioButtonGroup/>
      <TextArea/>
      <AgeBandRadioGroup/>
    </>
  )
}

export default App
