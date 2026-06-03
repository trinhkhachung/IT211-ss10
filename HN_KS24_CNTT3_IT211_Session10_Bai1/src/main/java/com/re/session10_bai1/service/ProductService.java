package com.re.session10_bai1.service;

import com.re.session10_bai1.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Long id);
    void saveProduct(Product product);
    void deleteProduct(Long id);
    void updateProduct(Product product);
}
