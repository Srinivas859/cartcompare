package com.pricecompare.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pricecompare.api.model.Category;
import com.pricecompare.api.model.PageResult;
import com.pricecompare.api.model.Product;
import com.pricecompare.api.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET /api/categories
    @GetMapping("/categories")
    public List<Category> categories() {
        return service.getCategories();
    }

    // GET /api/products/popular?category=watches
    @GetMapping("/products/popular")
    public List<Product> popular(@RequestParam(defaultValue = "") String category) {
        return service.getPopular(category);
    }

    // GET /api/products/search?q=casio&category=watches&page=1&size=4
    @GetMapping("/products/search")
    public PageResult<Product> search(
            @RequestParam(defaultValue = "") String q,
            @RequestParam(defaultValue = "") String category,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "4") int size) {
        return service.search(q, category, page, size);
    }

    // GET /api/products/{id}/compare
    @GetMapping("/products/{id}/compare")
    public ResponseEntity<Product> compare(@PathVariable String id) {
        return service.getCompare(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
