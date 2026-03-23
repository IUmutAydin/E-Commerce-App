package com.founder.ecommerce.exception;

public class CustomerNotFoundException extends RuntimeException {

    private String id;

    public CustomerNotFoundException(String id) {
        super("Customer with id " + id + " not found");
    }



}
