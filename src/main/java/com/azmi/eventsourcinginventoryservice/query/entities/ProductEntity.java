package com.azmi.eventsourcinginventoryservice.query.entities;

import com.azmi.eventsourcinginventoryservice.commands.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {
    @Id
    private String id;
    private String name;
    private BigDecimal price;
    private int quantity;
    
    @Enumerated(EnumType.STRING)
    private ProductStatus state;
    
    @ManyToOne
    @JoinColumn(name = "category_id")
    private CategoryEntity category;
}
