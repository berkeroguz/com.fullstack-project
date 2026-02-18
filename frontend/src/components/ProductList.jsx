import React, { useEffect, useState } from 'react';
import axios from 'axios';

function ProductList() {
    const [products, setProducts] = useState([]);

    useEffect(() => {
        loadProducts();
    }, []);

    const loadProducts = () => {
        axios.get('http://localhost:8080/api/products')
            .then(response => {
                setProducts(response.data);
            })
            .catch(error => console.error("Ürünler yüklenirken hata:", error));
    };

    // Yeni Eklenen Fonksiyon: Sepete Ekleme İşlemi
    const addToCart = (productId) => {
        // Backend API: POST /api/cart/add?productId=1&quantity=1
        // Not: User ID backend tarafında şimdilik sabit (1)
        axios.post(`http://localhost:8080/api/cart/add?productId=${productId}&quantity=1`)
            .then(response => {
                alert("Ürün sepete eklendi! 🚀");
                // İleride burada sepet ikonundaki sayıyı güncelleyeceğiz
            })
            .catch(error => {
                console.error("Sepete eklenemedi:", error);
                alert("Hata oluştu!");
            });
    };

    return (
        <div className="row">
            {products.map(product => (
                <div className="col-md-4 mb-4" key={product.id}>
                    <div className="card h-100 shadow-sm">
                        <img 
                            src={`https://via.placeholder.com/150?text=${product.name}`} 
                            className="card-img-top" 
                            alt={product.name} 
                            style={{height: '200px', objectFit: 'cover'}}
                        />
                        <div className="card-body d-flex flex-column">
                            <h5 className="card-title">{product.name}</h5>
                            <p className="card-text text-muted">{product.description}</p>
                            <h5 className="card-text text-primary fw-bold mt-auto">{product.price} TL</h5>
                            
                            {/* Butona onClick olayını bağlıyoruz */}
                            <button 
                                className="btn btn-warning w-100 mt-3 fw-bold"
                                onClick={() => addToCart(product.id)}
                            >
                                Sepete Ekle
                            </button>
                        </div>
                    </div>
                </div>
            ))}
        </div>
    );
}

export default ProductList;