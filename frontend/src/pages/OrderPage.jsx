import React, { useEffect, useState } from 'react';
import axios from 'axios';

function OrderPage() {
    const [orders, setOrders] = useState([]);

    useEffect(() => {
        // Backend'den siparişleri çek
        axios.get('http://localhost:8080/api/orders')
            .then(response => {
                setOrders(response.data);
            })
            .catch(error => console.error("Siparişler yüklenemedi:", error));
    }, []);

    if (orders.length === 0) {
        return (
            <div className="container mt-5 text-center">
                <h2>Henüz bir siparişiniz yok 📦</h2>
                <p className="text-muted">Alışverişe başlayıp ilk siparişinizi verin!</p>
            </div>
        );
    }

    return (
        <div className="container mt-5">
            <h2 className="mb-4">Sipariş Geçmişim</h2>
            
            <div className="accordion" id="ordersAccordion">
                {orders.map((order) => (
                    <div className="card mb-3 shadow-sm border-0" key={order.id}>
                        {/* Sipariş Başlığı (Header) */}
                        <div className="card-header bg-white d-flex justify-content-between align-items-center p-3">
                            <div>
                                <h5 className="mb-0 text-primary">Sipariş #{order.id}</h5>
                                <small className="text-muted">
                                    {new Date(order.createDate).toLocaleString('tr-TR')}
                                </small>
                            </div>
                            <div className="text-end">
                                <span className={`badge ${order.status === 'Hazırlanıyor' ? 'bg-warning text-dark' : 'bg-success'} fs-6 mb-1`}>
                                    {order.status}
                                </span>
                                <div className="fw-bold fs-5">{order.totalPrice} TL</div>
                            </div>
                        </div>

                        {/* Sipariş İçeriği (Body) */}
                        <div className="card-body">
                            <ul className="list-group list-group-flush">
                                {order.items.map((item) => (
                                    <li className="list-group-item d-flex justify-content-between align-items-center" key={item.id}>
                                        <div className="d-flex align-items-center">
                                            <div className="bg-light rounded p-2 me-3 text-center" style={{width: '50px', height: '50px'}}>
                                                📦
                                            </div>
                                            <div>
                                                <h6 className="mb-0">{item.product.name}</h6>
                                                <small className="text-muted">{item.quantity} Adet x {item.price} TL</small>
                                            </div>
                                        </div>
                                        <span className="fw-bold">{item.price * item.quantity} TL</span>
                                    </li>
                                ))}
                            </ul>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
}

export default OrderPage;