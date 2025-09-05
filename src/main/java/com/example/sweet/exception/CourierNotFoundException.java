package com.example.sweet.exception;

public class CourierNotFoundException extends RuntimeException {

    public CourierNotFoundException(String exception) {
        super(exception);
    }

}
