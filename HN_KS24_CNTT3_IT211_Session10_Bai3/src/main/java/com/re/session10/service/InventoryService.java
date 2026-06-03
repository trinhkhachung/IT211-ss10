package com.re.session10.service;

import com.re.session10.model.entity.Product;

import java.util.List;

public interface InventoryService {
    void importProduct(String sku, Long quantity);
    void exportProduct(String sku, Long quantity);
    List<Product> lowStock();
}

