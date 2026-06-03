package com.re.session10_bai1.service;


import com.re.session10_bai1.model.entity.Order;
import com.re.session10_bai1.model.entity.User;

public interface OrderService {
    Order createOrder(User user, Double totalAmount);
    Order payOrder(Long orderId, Long userId, Double amount);
}
