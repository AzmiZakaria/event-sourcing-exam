package com.azmi.orderservice.commands.aggregates;

import com.azmi.orderservice.commands.commands.*;
import com.azmi.orderservice.commands.enums.OrderStatus;
import com.azmi.orderservice.commands.events.*;
import com.azmi.orderservice.model.OrderLine;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Aggregate
@Slf4j
@NoArgsConstructor
public class OrderAggregate {
    @AggregateIdentifier
    private String id;
    private String customerId;
    private LocalDateTime orderDate;
    private LocalDateTime deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderLine> orderLines;

    // Command Handlers
    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        log.info("CreateOrderCommand received for order: {}", command.getId());
        
        // Business validation
        if (command.getCustomerId() == null || command.getCustomerId().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty");
        }
        if (command.getOrderLines() == null || command.getOrderLines().isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one order line");
        }
        if (command.getDeliveryDate().isBefore(command.getOrderDate())) {
            throw new IllegalArgumentException("Delivery date cannot be before order date");
        }
        
        // Publish event
        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.getId(),
                command.getCustomerId(),
                command.getOrderDate(),
                command.getDeliveryDate(),
                command.getDeliveryAddress(),
                OrderStatus.CREATED,
                command.getOrderLines()
        ));
    }

    @CommandHandler
    public void handle(UpdateOrderCommand command) {
        log.info("UpdateOrderCommand received for order: {}", command.getId());
        
        // Business validation
        if (this.status == OrderStatus.CANCELED) {
            throw new IllegalStateException("Cannot update a canceled order");
        }
        if (this.status == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Cannot update a delivered order");
        }
        if (command.getDeliveryDate().isBefore(this.orderDate)) {
            throw new IllegalArgumentException("Delivery date cannot be before order date");
        }
        
        // Publish event
        AggregateLifecycle.apply(new OrderUpdatedEvent(
                command.getId(),
                command.getDeliveryDate(),
                command.getDeliveryAddress()
        ));
    }

    @CommandHandler
    public void handle(ChangeOrderStatusCommand command) {
        log.info("ChangeOrderStatusCommand received for order: {} to status: {}", command.getId(), command.getStatus());
        
        // Business validation
        if (this.status == OrderStatus.CANCELED) {
            throw new IllegalStateException("Cannot change status of a canceled order");
        }
        if (this.status == OrderStatus.DELIVERED && command.getStatus() != OrderStatus.DELIVERED) {
            throw new IllegalStateException("Cannot change status of a delivered order");
        }
        
        // Publish event
        AggregateLifecycle.apply(new OrderStatusChangedEvent(
                command.getId(),
                command.getStatus()
        ));
    }

    @CommandHandler
    public void handle(CancelOrderCommand command) {
        log.info("CancelOrderCommand received for order: {}", command.getId());
        
        // Business validation
        if (this.status == OrderStatus.CANCELED) {
            throw new IllegalStateException("Order is already canceled");
        }
        if (this.status == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Cannot cancel a delivered order");
        }
        if (this.status == OrderStatus.SHIPPED) {
            throw new IllegalStateException("Cannot cancel a shipped order");
        }
        
        // Publish event
        AggregateLifecycle.apply(new OrderCanceledEvent(command.getId()));
    }

    @CommandHandler
    public void handle(AddOrderLineCommand command) {
        log.info("AddOrderLineCommand received for order: {}", command.getOrderId());
        
        // Business validation
        if (this.status != OrderStatus.CREATED && this.status != OrderStatus.ACTIVATED) {
            throw new IllegalStateException("Can only add order lines to CREATED or ACTIVATED orders");
        }
        
        // Publish event
        AggregateLifecycle.apply(new OrderLineAddedEvent(
                command.getOrderId(),
                command.getOrderLine()
        ));
    }

    // Event Sourcing Handlers
    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        log.info("OrderCreatedEvent received for order: {}", event.getId());
        this.id = event.getId();
        this.customerId = event.getCustomerId();
        this.orderDate = event.getOrderDate();
        this.deliveryDate = event.getDeliveryDate();
        this.deliveryAddress = event.getDeliveryAddress();
        this.status = event.getStatus();
        this.orderLines = new ArrayList<>(event.getOrderLines());
    }

    @EventSourcingHandler
    public void on(OrderUpdatedEvent event) {
        log.info("OrderUpdatedEvent received for order: {}", event.getId());
        this.deliveryDate = event.getDeliveryDate();
        this.deliveryAddress = event.getDeliveryAddress();
    }

    @EventSourcingHandler
    public void on(OrderStatusChangedEvent event) {
        log.info("OrderStatusChangedEvent received for order: {} to status: {}", event.getId(), event.getStatus());
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(OrderCanceledEvent event) {
        log.info("OrderCanceledEvent received for order: {}", event.getId());
        this.status = OrderStatus.CANCELED;
    }

    @EventSourcingHandler
    public void on(OrderLineAddedEvent event) {
        log.info("OrderLineAddedEvent received for order: {}", event.getOrderId());
        if (this.orderLines == null) {
            this.orderLines = new ArrayList<>();
        }
        this.orderLines.add(event.getOrderLine());
    }
}
