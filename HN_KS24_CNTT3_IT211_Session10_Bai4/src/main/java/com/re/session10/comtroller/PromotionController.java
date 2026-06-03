package com.re.session10.comtroller;

import com.re.session10.model.entity.Promotion;
import com.re.session10.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {
    private final PromotionService promotionService;

    @PostMapping
    public ResponseEntity<String> createPromo(@RequestBody Promotion promo) {
        promotionService.createPromo(promo);
        return ResponseEntity.ok("Tạo khuyến mãi thành công");
    }

    @PostMapping("/apply")
    public ResponseEntity<String> applyPromo(@RequestParam Long orderId,
                                             @RequestParam String promoCode) {
        promotionService.applyPromo(orderId, promoCode);
        return ResponseEntity.ok("Áp dụng mã khuyến mãi thành công");
    }
}
