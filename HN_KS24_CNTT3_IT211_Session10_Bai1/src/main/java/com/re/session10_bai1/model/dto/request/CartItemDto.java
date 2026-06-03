package com.re.session10_bai1.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemDto {
    @NotNull(message = "ID khách hàng không được để trống")
    private Long userId;
    @NotNull(message = "ID sản phẩm không được để trống")
    private Long productId;
    @Min(value = 1, message = "Giá trị không được nhỏ hơn 1")
    private Integer quantity;
}
