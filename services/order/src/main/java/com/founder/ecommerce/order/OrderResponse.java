package com.founder.ecommerce.order;

import java.math.BigDecimal;

public record OrderResponse(
        Integer id,
        String reference,
        PaymentMethod paymentMethod,
        BigDecimal amount,
        String customerID
) {
}
