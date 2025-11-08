package com.maveric.onlineshop.exceptions;

public class ProductDetailsNotFoundException extends Exception {

    public ProductDetailsNotFoundException() {
        super();
    }

    public ProductDetailsNotFoundException(String message) {
        super(message);
    }

    public ProductDetailsNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public ProductDetailsNotFoundException(Throwable cause) {
        super(cause);
    }
}