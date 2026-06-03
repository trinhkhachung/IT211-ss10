package com.re.session10_bai1.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserAccountDTO {
    @NotNull(message = "User ID không được để trống")
    private Long userId;
    @NotNull(message = "Số tiền không được để trống")
    @Min(value = 5000, message = "Số tiền không được nhỏ hơn 5000")
    private Double balance;
}
