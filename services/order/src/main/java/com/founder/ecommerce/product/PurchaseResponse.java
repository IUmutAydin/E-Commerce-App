package com.founder.ecommerce.product;

import java.math.BigDecimal;

public record PurchaseResponse(
        Integer productID,

        String name,

        String description,

        double quantity,

        BigDecimal price
) {
}
