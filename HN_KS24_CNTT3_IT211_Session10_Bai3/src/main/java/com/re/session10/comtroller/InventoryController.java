package com.re.session10.comtroller;

import com.re.session10.model.dto.response.ApiDataResponse;
import com.re.session10.model.entity.Product;
import com.re.session10.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public ResponseEntity<ApiDataResponse<Void>> importProduct(@RequestParam String sku,
                                                               @RequestParam Long quantity) {
        inventoryService.importProduct(sku, quantity);
        ApiDataResponse<Void> response = new ApiDataResponse<>(
                true,
                "Nhập kho thành công",
                null,
                null,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }


    @PostMapping("/export")
    public ResponseEntity<ApiDataResponse<Void>> exportProduct(@RequestParam String sku,
                                                               @RequestParam Long quantity) {
        try {
            inventoryService.exportProduct(sku, quantity);
            ApiDataResponse<Void> response = new ApiDataResponse<>(
                    true,
                    "Xuất kho thành công",
                    null,
                    null,
                    HttpStatus.OK
            );
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException ex) {
            ApiDataResponse<Void> response = new ApiDataResponse<>(
                    false,
                    "Xuất kho thất bại",
                    null,
                    ex.getMessage(),
                    HttpStatus.BAD_REQUEST
            );
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/low-stock")
    public ResponseEntity<ApiDataResponse<List<Product>>> lowStock() {
        List<Product> products = inventoryService.lowStock();
        ApiDataResponse<List<Product>> response = new ApiDataResponse<>(
                true,
                "Danh sách sản phẩm tồn kho nguy hiểm",
                products,
                null,
                HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }
}

