package com.example.productcrud;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Flux<Product> findAll() {
        return productRepository.findAll();
    }

    public Mono<Product> findById(UUID id) {
        return productRepository.findById(id);
    }

    public Mono<Product> save(Product product) {
        if (product.getId() == null) {
            product.setCreatedAt(LocalDateTime.now());
        }
        product.setUpdatedAt(LocalDateTime.now());
        return productRepository.save(product);
    }

    public Mono<Void> deleteById(UUID id) {
        return productRepository.deleteById(id);
    }

    public Flux<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }

}