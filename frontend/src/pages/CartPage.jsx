import React, { useEffect, useState } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom'; // Sayfa yönlendirmesi için

function CartPage() {
    const [cart, setCart] = useState(null);
    const navigate = useNavigate(); // Yönlendirme kancası

    useEffect(() => {
        loadCart();
    }, []);

    const loadCart = () => {
        axios.get('http://localhost:8080/api/cart')
            .then(response => {
                setCart(response.data);
            })
            .catch(error => console.error("Sepet yüklenemedi:", error));
    };

    // Sepetten Ürün Silme
    const removeFromCart = (productId) => {
        axios.delete(`http://localhost:8080/api/cart/remove?productId=${productId}`)
            .then(() => {
                loadCart(); // Silindikten sonra listeyi yenile
            })
            .catch(error => console.error("Silinemedi:", error));
    };

    // Siparişi Tamamlama (Checkout)
    const handleCheckout = () => {
        axios.post('http://localhost:8080/api/orders/place')
            .then(response => {
                alert("Siparişiniz başarıyla alındı! 🎉");
                navigate('/orders'); // Siparişlerim sayfasına git
            })
            .catch(error => {
                console.error("Sipariş hatası:", error);
                alert("Sipariş oluşturulamadı!");
            });
    };

    // Veri henüz gelmediyse "Yükleniyor" göster
    if (!cart) return <div className="text-center mt-5">Yükleniyor...</div>;

    // Sepet boşsa uyarı göster
    if (cart.items.length === 0) {
        return (
            <div className="container mt-5 text-center">
                <h3>Sepetiniz şu an boş 😔</h3>
                <button className="btn btn-primary mt-3" onClick={() => navigate('/')}>Alışverişe Başla</button>
            </div>
        );
    }

    return (
        <div className="container mt-5">
            <h2 className="mb-4">Sepetim</h2>
            
            <div className="table-responsive">
                <table className="table table-hover table-bordered">
                    <thead className="table-light">
                        <tr>
                            <th>Ürün</th>
                            <th>Fiyat</th>
                            <th>Adet</th>
                            <th>Toplam</th>
                            <th>İşlem</th>
                        </tr>
                    </thead>
                    <tbody>
                        {cart.items.map((item) => (
                            <tr key={item.id}>
                                <td>{item.product.name}</td>
                                <td>{item.price} TL</td>
                                <td>{item.quantity}</td>
                                <td>{item.price * item.quantity} TL</td>
                                <td>
                                    <button 
                                        className="btn btn-danger btn-sm"
                                        onClick={() => removeFromCart(item.product.id)}
                                    >
                                        Sil 🗑️
                                    </button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>

            <div className="d-flex justify-content-end align-items-center mt-4 p-3 bg-light rounded">
                <h4 className="me-4 mb-0">Genel Toplam: <span className="text-success">{cart.totalPrice} TL</span></h4>
                <button className="btn btn-success btn-lg" onClick={handleCheckout}>
                    Siparişi Tamamla ✅
                </button>
            </div>
        </div>
    );
}

export default CartPage;