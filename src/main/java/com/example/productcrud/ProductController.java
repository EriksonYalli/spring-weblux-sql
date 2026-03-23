package com.example.productcrud;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Product API", description = "CRUD operations for products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    @Operation(summary = "Get all products")
    public Flux<Product> getAllProducts() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID")
    public Mono<Product> getProductById(@PathVariable UUID id) {
        return productService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new product")
    public Mono<Product> createProduct(@RequestBody Product product) {
        return productService.save(product);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a product")
    public Mono<Product> updateProduct(@PathVariable UUID id, @RequestBody Product product) {
        product.setId(id);
        return productService.save(product);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a product")
    public Mono<Void> deleteProduct(@PathVariable UUID id) {
        return productService.deleteById(id);
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "Get products by category")
    public Flux<Product> getProductsByCategory(@PathVariable String category) {
        return productService.findByCategory(category);
    }

}