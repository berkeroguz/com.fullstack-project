package com.berker.ecommerce.service;

import com.berker.ecommerce.model.*;
import com.berker.ecommerce.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService;

    public OrderService(OrderRepository orderRepository, CartService cartService) {
        this.orderRepository = orderRepository;
        this.cartService = cartService;
    }

    // Kullanıcının sipariş geçmişi
    public List<Order> getAllOrders(Long userId) {
        return orderRepository.findAllByUserId(userId);
    }

    // @Transactional: Bu metot içinde bir hata olursa, yapılan TÜM işlemleri geri al (Rollback).
    // Yani sipariş oluşur ama sepet boşalamazsa, siparişi de iptal et. Yarım iş kalmasın.
    @Transactional
    public Order placeOrder(Long userId) {
        Cart cart = cartService.getCartByUserId(userId);

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Sepetiniz boş, sipariş oluşturulamaz!");
        }

        // 1. Yeni Sipariş Oluştur
        Order order = new Order();
        order.setUserId(userId);
        order.setCreateDate(LocalDateTime.now());
        order.setStatus("Hazırlanıyor");
        order.setTotalPrice(cart.getTotalPrice());

        // 2. Sepet Kalemlerini Sipariş Kalemlerine Dönüştür
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getProduct().getPrice()); // Fiyatı kopyala (Snapshot)
            orderItem.setOrder(order); // İlişkiyi kur
            orderItems.add(orderItem);
        }
        order.setItems(orderItems);

        // 3. Siparişi Kaydet
        Order savedOrder = orderRepository.save(order);

        // 4. Sepeti Temizle (Bunun için CartService'e metod ekleyeceğiz)
        cartService.clearCart(userId);

        return savedOrder;
    }
}