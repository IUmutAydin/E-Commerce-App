package com.founder.ecommerce.email;

public enum EmailTemplate {

    PAYMENT_CONFIRMATION("payment_confirmation.html", "Payment Confirmation"),

    ORDER_CONFIRMATION("order_confirmation.html", "Order Confirmation");


    private final String template;

    private final String subject;


    EmailTemplate(String template, String subject) {
        this.template = template;
        this.subject = subject;
    }


    public String getTemplate() {
        return template;
    }

    public String getSubject() {
        return subject;
    }
}
