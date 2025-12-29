package com.azmi.eventsourcinginventoryservice.query.controllers;

import com.azmi.eventsourcinginventoryservice.commands.enums.ProductStatus;
import com.azmi.eventsourcinginventoryservice.query.entities.ProductEntity;
import com.azmi.eventsourcinginventoryservice.query.queries.*;
import lombok.AllArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/products")
@AllArgsConstructor
public class ProductQueryController {
    private final QueryGateway queryGateway;

    @GetMapping("/{id}")
    public CompletableFuture<ProductEntity> getProductById(@PathVariable String id) {
        return queryGateway.query(
                new GetProductByIdQuery(id),
                ResponseTypes.instanceOf(ProductEntity.class)
        );
    }

    @GetMapping
    public CompletableFuture<List<ProductEntity>> getAllProducts() {
        return queryGateway.query(
                new GetAllProductsQuery(),
                ResponseTypes.multipleInstancesOf(ProductEntity.class)
        );
    }

    @GetMapping("/state/{state}")
    public CompletableFuture<List<ProductEntity>> getProductsByState(@PathVariable ProductStatus state) {
        return queryGateway.query(
                new GetProductsByStateQuery(state),
                ResponseTypes.multipleInstancesOf(ProductEntity.class)
        );
    }

    @GetMapping("/category/{categoryId}")
    public CompletableFuture<List<ProductEntity>> getProductsByCategory(@PathVariable String categoryId) {
        return queryGateway.query(
                new GetProductsByCategoryQuery(categoryId),
                ResponseTypes.multipleInstancesOf(ProductEntity.class)
        );
    }
}
