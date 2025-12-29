package com.azmi.eventsourcinginventoryservice.commands.aggregates;

import com.azmi.eventsourcinginventoryservice.commands.commands.*;
import com.azmi.eventsourcinginventoryservice.commands.enums.ProductStatus;
import com.azmi.eventsourcinginventoryservice.commands.events.*;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;

@Aggregate
@Slf4j
@NoArgsConstructor
public class ProductAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private BigDecimal price;
    private int quantity;
    private ProductStatus state;
    private String categoryId;
    private String categoryName;
    private String categoryDescription;

    // Command Handlers
    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        log.info("CreateProductCommand received for product: {}", command.getName());
        
        // Business validation
        if (command.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        if (command.getQuantity() < 0) {
            throw new IllegalArgumentException("Product quantity cannot be negative");
        }
        
        // Publish event
        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.getId(),
                command.getName(),
                command.getPrice(),
                command.getQuantity(),
                command.getStatus(),
                command.getCategoryId(),
                command.getCategoryName(),
                command.getCategoryDescription()
        ));
    }

    // Event Sourcing Handlers
    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        log.info("ProductCreatedEvent received for product: {}", event.getName());
        this.id = event.getId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
        this.state = event.getStatus();
        this.categoryId = event.getCategoryId();
        this.categoryName = event.getCategoryName();
        this.categoryDescription = event.getCategoryDescription();
    }

    // ----------------
    @CommandHandler
    public void handle(UpdateProductCommand command) {
        log.info("UpdateProductCommand received for product: {}", command.getId());

        // Business validation
        if (command.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Product price cannot be negative");
        }
        if (command.getQuantity() < 0) {
            throw new IllegalArgumentException("Product quantity cannot be negative");
        }

        // Publish event
        AggregateLifecycle.apply(new ProductUpdatedEvent(
                command.getId(),
                command.getName(),
                command.getPrice(),
                command.getQuantity(),
                command.getState()
        ));
    }
    @EventSourcingHandler
    public void on(ProductUpdatedEvent event) {
        log.info("ProductUpdatedEvent received for product: {}", event.getId());
        this.name = event.getName();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
        this.state = event.getState();
    }
    // ------
    @CommandHandler
    public void handle(DeleteProductCommand command) {
        log.info("DeleteProductCommand received for product: {}", command.getId());

        // Publish event
        AggregateLifecycle.apply(new ProductDeletedEvent(command.getId()));
    }
    @EventSourcingHandler
    public void on(ProductDeletedEvent event) {
        log.info("ProductDeletedEvent received for product: {}", event.getId());
        // Mark as deleted or handle accordingly
    }
}
