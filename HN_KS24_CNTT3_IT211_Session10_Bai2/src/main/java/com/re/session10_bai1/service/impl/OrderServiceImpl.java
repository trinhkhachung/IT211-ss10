package com.re.session10_bai1.service.impl;

import com.re.session10_bai1.model.entity.Order;
import com.re.session10_bai1.model.entity.User;
import com.re.session10_bai1.model.entity.UserAccount;
import com.re.session10_bai1.repository.OrderRepository;
import com.re.session10_bai1.repository.UserAccountRepository;
import com.re.session10_bai1.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserAccountRepository userAccountRepository;


    @Override
    public Order createOrder(User user, Double totalAmount) {
        Order order = new Order();
        order.setAmount(totalAmount);
        order.setUser(user);
        order.setStatus("PENDING");
        return orderRepository.save(order);
    }

    @Transactional
    public Order payOrder(Long orderId, Long userId, Double amount) {
        try {

            if (amount == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy đơn hàng với ID {}", orderId);
                        return new RuntimeException("Không tìm thấy đơn hàng");
                    });

            UserAccount account = userAccountRepository.findById(userId)
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy tài khoản với userId {}", userId);
                        return new RuntimeException("Không tìm thấy tài khoản");
                    });

            if (!order.getUser().getId().equals(userId)) {
                log.warn("Order {} không thuộc về user {}", orderId, userId);
                throw new RuntimeException("Order không thuộc về user này");
            }

            if ("PAID".equals(order.getStatus())) {
                log.warn("Order {} đã được thanh toán trước đó", orderId);
                throw new RuntimeException("Order đã PAID");
            }

            if (account.getBalance() < amount) {
                log.warn("Số dư không đủ để thanh toán. userId={}, balance={}, amount={}",
                        userId, account.getBalance(), amount);
                throw new RuntimeException("Số dư không đủ");
            }

            account.setBalance(account.getBalance() - amount);
            userAccountRepository.save(account);

            order.setStatus("PAID");
            orderRepository.save(order);

            log.info("Thanh toán thành công cho order {} của user {}. Số tiền: {}", orderId, userId, amount);
            return order;

        } catch (RuntimeException e) {
            log.error("Lỗi hệ thống khi thanh toán order {} của user {}: {}", orderId, userId, e.getMessage(), e);
            throw e;
        }
    }
}
