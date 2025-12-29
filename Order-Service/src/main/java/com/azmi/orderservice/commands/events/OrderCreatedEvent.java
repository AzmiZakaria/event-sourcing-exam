package com.azmi.orderservice.commands.events;

import com.azmi.orderservice.commands.enums.OrderStatus;
import com.azmi.orderservice.model.OrderLine;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@AllArgsConstructor
public class OrderCreatedEvent {
    private String id;
    private String customerId;
    private LocalDateTime orderDate;
    private LocalDateTime deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderLine> orderLines;
}
