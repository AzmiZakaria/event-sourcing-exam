package com.azmi.eventsourcinginventoryservice.commands.commands;

import com.azmi.eventsourcinginventoryservice.commands.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class CreateProductCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private BigDecimal price;
    private int quantity;
    private ProductStatus status;
    private String categoryId;
    private String categoryName;
    private String categoryDescription;
}
