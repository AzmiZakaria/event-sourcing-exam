package com.azmi.eventsourcinginventoryservice.commands.events;

import com.azmi.eventsourcinginventoryservice.commands.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class ProductCreatedEvent {
    private String id;
    private String name;
    private BigDecimal price;
    private int quantity;
    private ProductStatus status;
    private String categoryId;
    private String categoryName;
    private String categoryDescription;
}
