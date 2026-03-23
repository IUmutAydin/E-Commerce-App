package com.founder.ecommerce.order;

public record OrderLineResponse(
        Integer id,

        Integer productID,

        double quantity
) {
}
