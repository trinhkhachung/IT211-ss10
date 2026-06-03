package com.re.session10_bai1.service;

import com.re.session10_bai1.model.entity.CartItem;

public interface CartItemService {
    CartItem getCartItemById(Long userId);
    CartItem addItemToCart(CartItem cartIte);

    CartItem findById(Long id);
    CartItem findByUserIdAndProductId(Long userId, Long productId);
}
