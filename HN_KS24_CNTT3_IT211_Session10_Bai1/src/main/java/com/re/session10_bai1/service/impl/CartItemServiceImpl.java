package com.re.session10_bai1.service.impl;

import com.re.session10_bai1.model.entity.CartItem;
import com.re.session10_bai1.repository.CartItemRepository;
import com.re.session10_bai1.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {
    private final CartItemRepository cartItemRepository;

    @Override
    public CartItem getCartItemById(Long userId) {
        return cartItemRepository.findById(userId).orElse(null);
    }

    @Override
    public CartItem addItemToCart(CartItem cartItem) {
        return cartItemRepository.save(cartItem);
    }

    @Override
    public CartItem findById(Long id) {
        return cartItemRepository.findById(id).orElse(null);
    }

    @Override
    public CartItem findByUserIdAndProductId(Long userId, Long productId) {

        for (CartItem item : cartItemRepository.findAll()) {
            if (item.getUserId().equals(userId) && item.getProductId().equals(productId)) {
                return item;
            }
        }
        return null;
    }

}
