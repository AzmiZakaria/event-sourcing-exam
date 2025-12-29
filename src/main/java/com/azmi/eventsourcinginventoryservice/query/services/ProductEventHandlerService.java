package com.azmi.eventsourcinginventoryservice.query.services;

import com.azmi.eventsourcinginventoryservice.commands.events.ProductCreatedEvent;
import com.azmi.eventsourcinginventoryservice.commands.events.ProductDeletedEvent;
import com.azmi.eventsourcinginventoryservice.commands.events.ProductUpdatedEvent;
import com.azmi.eventsourcinginventoryservice.query.entities.CategoryEntity;
import com.azmi.eventsourcinginventoryservice.query.entities.ProductEntity;
import com.azmi.eventsourcinginventoryservice.query.repositories.CategoryRepository;
import com.azmi.eventsourcinginventoryservice.query.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Slf4j
@Transactional
public class ProductEventHandlerService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @EventHandler
    public void on(ProductCreatedEvent event) {
        log.info("Handling ProductCreatedEvent for product: {}", event.getName());
        
        // Create or get category
        CategoryEntity category = categoryRepository.findById(event.getCategoryId())
                .orElseGet(() -> {
                    CategoryEntity newCategory = new CategoryEntity(
                            event.getCategoryId(),
                            event.getCategoryName(),
                            event.getCategoryDescription()
                    );
                    return categoryRepository.save(newCategory);
                });
        
        // Create product
        ProductEntity product = new ProductEntity(
                event.getId(),
                event.getName(),
                event.getPrice(),
                event.getQuantity(),
                event.getState(),
                category
        );
        productRepository.save(product);
        log.info("Product {} saved to query database", event.getName());
    }

    @EventHandler
    public void on(ProductUpdatedEvent event) {
        log.info("Handling ProductUpdatedEvent for product: {}", event.getId());
        
        productRepository.findById(event.getId()).ifPresent(product -> {
            product.setName(event.getName());
            product.setPrice(event.getPrice());
            product.setQuantity(event.getQuantity());
            product.setState(event.getState());
            productRepository.save(product);
            log.info("Product {} updated in query database", event.getId());
        });
    }

    @EventHandler
    public void on(ProductStateUpdatedEvent event) {
        log.info("Handling ProductStateUpdatedEvent for product: {}", event.getId());
        
        productRepository.findById(event.getId()).ifPresent(product -> {
            product.setState(event.getState());
            productRepository.save(product);
            log.info("Product {} state updated to {} in query database", event.getId(), event.getState());
        });
    }

    @EventHandler
    public void on(ProductQuantityUpdatedEvent event) {
        log.info("Handling ProductQuantityUpdatedEvent for product: {}", event.getId());
        
        productRepository.findById(event.getId()).ifPresent(product -> {
            product.setQuantity(event.getQuantity());
            productRepository.save(product);
            log.info("Product {} quantity updated to {} in query database", event.getId(), event.getQuantity());
        });
    }

    @EventHandler
    public void on(ProductDeletedEvent event) {
        log.info("Handling ProductDeletedEvent for product: {}", event.getId());
        
        productRepository.deleteById(event.getId());
        log.info("Product {} deleted from query database", event.getId());
    }
}
