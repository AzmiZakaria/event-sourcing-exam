package com.azmi.orderservice.commands.events;

import com.azmi.orderservice.model.OrderLine;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrderLineAddedEvent {
    private String orderId;
    private OrderLine orderLine;
}
