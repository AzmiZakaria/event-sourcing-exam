package com.azmi.eventsourcinginventoryservice.query.queries;

import com.azmi.eventsourcinginventoryservice.model.ProductState;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetProductsByStateQuery {
    private ProductState state;
}
