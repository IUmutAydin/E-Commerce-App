package com.founder.ecommerce.product;

import com.founder.ecommerce.category.Category;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequest(
        @NotNull(message = "Product ID cannot be null")
        Integer productID,
        @NotNull(message = "Name cannot be null")
        @NotEmpty(message = "Name cannot be empty")
        String name,
        @NotNull(message = "Description cannot be null")
        @NotEmpty(message = "Description cannot be empty")
        String description,
        @NotNull(message = "Available quantity cannot be null")
        @Positive(message = "Available quantity must be a positive number")
        double availableQuantity,
        @NotNull(message = "Price cannot be null")
        @Positive(message = "Price must be a positive number")
        BigDecimal price,
        @NotNull(message = "Category cannot be null")
        Integer categoryID
) {

}
