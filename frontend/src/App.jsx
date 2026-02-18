import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navbar from './components/Navbar';
import HomePage from './pages/HomePage';
import CartPage from './pages/CartPage';
import OrderPage from './pages/OrderPage';

function App() {
  return (
    <Router>
      <div className="d-flex flex-column min-vh-100">
        <Navbar /> {/* Navbar her sayfada sabit kalacak */}
        
        <Routes>
          {/* URL "/" ise HomePage açılsın */}
          <Route path="/" element={<HomePage />} />
          
          {/* URL "/cart" ise CartPage açılsın */}
          <Route path="/cart" element={<CartPage />} />
          
          {/* URL "/orders" ise OrderPage açılsın */}
          <Route path="/orders" element={<OrderPage />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;