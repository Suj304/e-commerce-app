package com.example.ecommerce.controller;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.service.ProductImportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*", allowedHeaders = "*", allowCredentials = "false")
public class ProductController {

    private final ProductRepository repo;
    private final ProductImportService importService;

    public ProductController(ProductRepository repo, ProductImportService importService) {
        this.repo = repo;
        this.importService = importService;
    }

    @GetMapping
    public List<Product> list() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return repo.save(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product incoming) {
        return repo.findById(id).map(p -> {
            p.setTitle(incoming.getTitle());
            p.setDescription(incoming.getDescription());
            p.setPrice(incoming.getPrice());
            p.setCurrency(incoming.getCurrency());
            p.setInventory(incoming.getInventory());
            p.setSku(incoming.getSku());
            p.setImageUrl(incoming.getImageUrl());
            repo.save(p);
            return ResponseEntity.ok(p);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return repo.findById(id).map(p -> {
            repo.deleteById(id);
            return ResponseEntity.noContent().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/import")
    public List<Product> importProducts(@RequestBody List<Product> products) {
        return importService.importProducts(products);
    }
}
