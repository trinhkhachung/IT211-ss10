package com.re.session10_bai1.comtroller;

import com.re.session10_bai1.model.dto.request.CartItemDto;
import com.re.session10_bai1.model.dto.response.ApiDataResponse;
import com.re.session10_bai1.model.entity.CartItem;
import com.re.session10_bai1.service.CartItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cart-item")
@RequiredArgsConstructor
@Slf4j
public class CartItemController {
    private final CartItemService cartItemService;


    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<CartItem>> getCartItemById(@PathVariable Long id) {
        CartItem cartItem = cartItemService.getCartItemById(id);
        log.info("Bắt đầu tìm kiếm giỏ hàng với ID: {}", id);

        if (cartItem == null) {
            log.warn("Không tìm thấy CartItem với ID: {}", id);
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    "Không tìm thấy CartItem với ID: " + id,
                    null,
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }

        log.debug("CartItem tìm thấy: {}", cartItem);
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Tìm giỏ hàng theo User ID",
                cartItem,
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }


    @PostMapping("/add")
    public ResponseEntity<ApiDataResponse<CartItem>> addItemToCart(@Valid @RequestBody CartItemDto cartItemDto) {
        log.info("Nhận request thêm CartItem: userId={}, productId={}, quantity={}",
                cartItemDto.getUserId(), cartItemDto.getProductId(), cartItemDto.getQuantity());

        CartItem existingItem = cartItemService.findByUserIdAndProductId(cartItemDto.getUserId(), cartItemDto.getProductId());
        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + cartItemDto.getQuantity());
            cartItemService.addItemToCart(existingItem);
            log.info("Cập nhật số lượng CartItem cho userId {} và productId {}", cartItemDto.getUserId(), cartItemDto.getProductId());
            return ResponseEntity.ok(new ApiDataResponse<>(
                    true,
                    "Cập nhật số lượng CartItem",
                    existingItem,
                    null,
                    HttpStatus.OK
            ));
        }

        CartItem newItem = new CartItem();
        newItem.setUserId(cartItemDto.getUserId());
        newItem.setProductId(cartItemDto.getProductId());
        newItem.setQuantity(cartItemDto.getQuantity());

        cartItemService.addItemToCart(newItem);
        log.info("Thêm mới CartItem cho userId {} và productId {}", cartItemDto.getUserId(), cartItemDto.getProductId());
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm CartItem mới",
                newItem,
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
}

