package com.founder.ecommerce.notification;

public enum NotificationType {

    ORDER_CONFIRMATION("ORDER_CONFIRMATION"),
    PAYMENT_CONFIRMATION("PAYMENT_CONFIRMATION");

    private final String value;

    NotificationType(String value) {
        this.value = value;
    }
}
