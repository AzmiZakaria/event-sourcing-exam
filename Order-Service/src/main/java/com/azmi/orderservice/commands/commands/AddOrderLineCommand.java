package com.azmi.orderservice.commands.commands;

import com.azmi.orderservice.model.OrderLine;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class AddOrderLineCommand {
    @TargetAggregateIdentifier
    private String orderId;
    private OrderLine orderLine;
}
