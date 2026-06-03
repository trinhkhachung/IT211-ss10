package com.re.session10.service;

import com.re.session10.model.entity.Promotion;

public interface PromotionService {
    void createPromo(Promotion promo);
    void applyPromo(Long orderId, String promoCode);
}
