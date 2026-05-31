package com.example.ecommerce.service;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductImportService {

    private final ProductRepository repo;

    public ProductImportService(ProductRepository repo) {
        this.repo = repo;
    }

    /**
     * Mock import: accepts a list of product-like payloads and saves them.
     * In a real integration we would fetch supplier APIs (AliExpress) and map fields.
     */
    public List<Product> importProducts(List<Product> products) {
        for (Product p : products) {
            if (p.getPrice() == null) p.setPrice(BigDecimal.ZERO);
            if (p.getCurrency() == null) p.setCurrency("USD");
            if (p.getInventory() == null) p.setInventory(0);
        }
        return repo.saveAll(products);
    }
}
