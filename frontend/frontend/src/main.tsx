import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.tsx'
import Layout from './Layout.tsx'
import Sleep from './pages/Sleep.tsx'
import Heart from './pages/Heart.tsx'
import Gym from './pages/Gym.tsx'
import { BrowserRouter, Routes, Route } from "react-router";

createRoot(document.getElementById('root')!).render(
  <BrowserRouter>
    <Routes>
      <Route element={<Layout />} >
          <Route path="/" element={<App />} />
          <Route path="/sleep" element={<Sleep />} />
          <Route path="/heart" element={<Heart />} />
          <Route path="/gym" element={<Gym />} />
      </Route >
    </Routes>
  </BrowserRouter>,
)
