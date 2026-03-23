package com.founder.ecommerce.kafka.payment;

public enum PaymentMethod {

    CREDIT_CARD("Credit Card"),
    DEBIT_CARD("Debit Card"),
    PAYPAL("Paypal"),
    CASH("Cash"),
    CRYPTO_CURRENCY("Crypto Currency");

    private String description;

    private PaymentMethod(String description) {
        this.description = description;
    }
}
