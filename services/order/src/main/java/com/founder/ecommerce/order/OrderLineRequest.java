package com.founder.ecommerce.order;

public record OrderLineRequest(
        Integer id,

        Integer productID,

        Integer orderID,

        double quantity
) {
}
