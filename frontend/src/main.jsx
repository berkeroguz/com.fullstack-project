import 'bootstrap/dist/css/bootstrap.min.css'; // Bunu ekle
import React from 'react'
// ... diğer importlar
import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.jsx'

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <App />
  </StrictMode>,
)
