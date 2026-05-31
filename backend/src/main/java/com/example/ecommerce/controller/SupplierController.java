package com.example.ecommerce.controller;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.service.SupplierImportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierImportService supplierImportService;
    private final ProductRepository productRepository;

    public SupplierController(SupplierImportService supplierImportService, ProductRepository productRepository) {
        this.supplierImportService = supplierImportService;
        this.productRepository = productRepository;
    }

    @PostMapping("/import-url")
    public ResponseEntity<?> importFromUrl(@RequestBody Map<String, String> body) {
        String url = body.get("url");
        if (url == null || url.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "url required"));
        }
        return supplierImportService.fetchProductFromUrl(url)
                .map(productRepository::save)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(502).body(Map.of("error", "failed to fetch from supplier")));
    }
}
