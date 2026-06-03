package com.re.session10.service;

import com.re.session10.model.entity.Product;
import com.re.session10.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final ProductRepository productRepository;

    @Override
    public void importProduct(String sku, Long quantity) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy SKU!"));
        product.setQuantity(product.getQuantity() + quantity);
        productRepository.save(product);
    }

    @Override
    public void exportProduct(String sku, Long quantity) {
        int updated = productRepository.exportProduct(sku, quantity);
        if (updated == 0) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }
    }

    @Override
    public List<Product> lowStock() {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getQuantity() < 5)
                .collect(Collectors.toList());
    }
}

