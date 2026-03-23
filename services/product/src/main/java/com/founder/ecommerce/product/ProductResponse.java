package com.founder.ecommerce.product;

import com.founder.ecommerce.category.Category;

import java.math.BigDecimal;

public record ProductResponse(
        Integer productID,
        String name,
        String description,
        double availableQuantity,
        BigDecimal price,
        Integer categoryID,
        String categoryName,
        String categoryDescription
) {
}
