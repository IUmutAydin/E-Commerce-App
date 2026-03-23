package com.founder.ecommerce.payment;

import com.founder.ecommerce.customer.CustomerResponse;
import com.founder.ecommerce.order.PaymentMethod;

import java.math.BigDecimal;

public record PaymentRequest(
        BigDecimal amount,

        PaymentMethod paymentMethod,

        Integer orderID,

        String orderReference,

        CustomerResponse customer
) {
}
