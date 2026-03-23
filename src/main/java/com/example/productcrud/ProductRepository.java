package com.example.productcrud;

import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface ProductRepository extends R2dbcRepository<Product, UUID> {

    Flux<Product> findByCategory(String category);

}