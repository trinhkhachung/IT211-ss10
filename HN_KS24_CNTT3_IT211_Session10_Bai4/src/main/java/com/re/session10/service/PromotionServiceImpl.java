package com.re.session10.service;

import com.re.session10.model.custom_exception.PromotionException;
import com.re.session10.model.entity.Order;
import com.re.session10.model.entity.Promotion;
import com.re.session10.repository.OrderRepository;
import com.re.session10.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    @Override
    public void createPromo(Promotion promo) {
        if (promo.getDiscountPercent() < 1 || promo.getDiscountPercent() > 100) {
            throw new PromotionException("discountPercent phải nằm trong khoảng 1-100%");
        }
        promotionRepository.save(promo);
    }

    @Override
    public void applyPromo(Long orderId, String promoCode) {
        if ("EXPIRED".equalsIgnoreCase(promoCode)) {
            throw new PromotionException("Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa!");
        }
        if ("CRASH".equalsIgnoreCase(promoCode)) {
            throw new NullPointerException("Simulated crash!");
        }

        Promotion promo = promotionRepository.findByCode(promoCode)
                .orElseThrow(() -> new PromotionException("Mã khuyến mãi không tồn tại!"));

        if (!promo.getIsActive()) {
            throw new PromotionException("Mã khuyến mãi không còn hiệu lực!");
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new PromotionException("Không tìm thấy đơn hàng!"));

        double discountAmount = order.getTotalAmount() * promo.getDiscountPercent() / 100.0;
        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(order.getTotalAmount() - discountAmount);
        orderRepository.save(order);
    }
}
