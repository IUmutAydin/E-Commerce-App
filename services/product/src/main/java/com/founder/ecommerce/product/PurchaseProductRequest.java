package com.founder.ecommerce.product;

import jakarta.validation.constraints.NotNull;

public record PurchaseProductRequest(
        @NotNull(message = "Product ID cannot be null")
        Integer productID,
        @NotNull(message = "Quantity cannot be null")
        double quantity
) {
}
