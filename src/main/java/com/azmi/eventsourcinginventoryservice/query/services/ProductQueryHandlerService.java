package com.azmi.eventsourcinginventoryservice.query.services;

import com.azmi.eventsourcinginventoryservice.query.entities.ProductEntity;
import com.azmi.eventsourcinginventoryservice.query.queries.GetAllProductsQuery;
import com.azmi.eventsourcinginventoryservice.query.queries.GetProductByIdQuery;
import com.azmi.eventsourcinginventoryservice.query.queries.GetProductsByCategoryQuery;
import com.azmi.eventsourcinginventoryservice.query.queries.GetProductsByStateQuery;
import com.azmi.eventsourcinginventoryservice.query.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class ProductQueryHandlerService {
    private final ProductRepository productRepository;

    @QueryHandler
    public ProductEntity handle(GetProductByIdQuery query) {
        log.info("Handling GetProductByIdQuery for id: {}", query.getId());
        return productRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + query.getId()));
    }

    @QueryHandler
    public List<ProductEntity> handle(GetAllProductsQuery query) {
        log.info("Handling GetAllProductsQuery");
        return productRepository.findAll();
    }

    @QueryHandler
    public List<ProductEntity> handle(GetProductsByStateQuery query) {
        log.info("Handling GetProductsByStateQuery for state: {}", query.getState());
        return productRepository.findByState(query.getState());
    }

    @QueryHandler
    public List<ProductEntity> handle(GetProductsByCategoryQuery query) {
        log.info("Handling GetProductsByCategoryQuery for category: {}", query.getCategoryId());
        return productRepository.findByCategoryId(query.getCategoryId());
    }
}
