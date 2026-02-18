import React from 'react';
import { Link } from 'react-router-dom';

function Navbar() {
  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-primary">
      <div className="container">
        <Link className="navbar-brand fw-bold" to="/">Mini ECommerce Project</Link>
        <button className="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
          <span className="navbar-toggler-icon"></span>
        </button>
        <div className="collapse navbar-collapse" id="navbarNav">
          <ul className="navbar-nav ms-auto">
            <li className="nav-item">
              <Link className="nav-link text-white" to="/">Ana Sayfa</Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link text-white" to="/cart">Sepetim</Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link text-white" to="/orders">Siparişlerim</Link>
            </li>
          </ul>
        </div>
      </div>
    </nav>
  );
}

export default Navbar;