package com.founder.ecommerce.order;

import com.founder.ecommerce.customer.CustomerResponse;
import com.founder.ecommerce.product.PurchaseResponse;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String reference,

        PaymentMethod paymentMethod,

        BigDecimal amount,

        CustomerResponse customer,

        List<PurchaseResponse> purchases
) {
}
