import { useState } from 'react'
import { CounterDisplay } from './components/CounterDisplay';
import { CounterControls } from './components/CounterControls';
import './App.css'

export default function App() {
  return (
    <main>
      <CounterDisplay />
      <CounterControls />
    </main>
  );
}

