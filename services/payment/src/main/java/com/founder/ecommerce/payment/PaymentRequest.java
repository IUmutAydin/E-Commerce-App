package com.founder.ecommerce.payment;

import com.founder.ecommerce.customer.Customer;

import java.math.BigDecimal;

public record PaymentRequest(
        Integer id,

        BigDecimal amount,

        PaymentMethod paymentMethod,

        Integer orderID,

        String orderReference,

        Customer customer
) {
}
