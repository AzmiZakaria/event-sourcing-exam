package com.azmi.eventsourcinginventoryservice.query.queries;

import com.azmi.eventsourcinginventoryservice.commands.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetProductsByStateQuery {
    private ProductStatus state;
}
