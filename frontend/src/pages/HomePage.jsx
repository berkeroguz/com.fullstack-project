import React from 'react';
import ProductList from '../components/ProductList'; // Daha önce yazdığımız bileşeni buraya taşıyacağız

function HomePage() {
  return (
    <div className="container mt-4">
      <h2 className="mb-4">Günün Fırsatları</h2>
      <ProductList />
    </div>
  );
}
export default HomePage;