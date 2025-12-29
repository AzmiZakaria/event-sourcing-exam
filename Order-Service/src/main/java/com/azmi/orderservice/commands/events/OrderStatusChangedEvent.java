package com.azmi.orderservice.commands.events;

import com.azmi.orderservice.commands.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrderStatusChangedEvent {
    private String id;
    private OrderStatus status;
}
