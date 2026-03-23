package com.founder.ecommerce.product;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PurchaseRequest(
        Integer id,

        @NotNull(message = "Product ID is required")
        Integer productID,

        @Positive(message = "Quantity should be positive")
        double quantity
) {
}
