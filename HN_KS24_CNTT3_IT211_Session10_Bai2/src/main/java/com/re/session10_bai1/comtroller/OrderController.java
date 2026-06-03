package com.re.session10_bai1.comtroller;

import com.re.session10_bai1.model.entity.Order;
import com.re.session10_bai1.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService paymentService;

    @PostMapping("/orders")
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        return ResponseEntity.ok(paymentService.createOrder(order.getUser(), order.getAmount()));
    }

    @PostMapping("/payment/pay")
    public ResponseEntity<Order> payOrder(@RequestBody Map<String, Object> payload) {
        Long orderId = Long.valueOf(payload.get("orderId").toString());
        Long userId = Long.valueOf(payload.get("userId").toString());
        Double amount = Double.valueOf(payload.get("amount").toString());

        return ResponseEntity.ok(paymentService.payOrder(orderId, userId, amount));
    }
}