package com.demo.inventory.exception;

public class OrderProcessingException extends ApiException {

    public OrderProcessingException(String msg) {
        super(msg, "ORDER_FAILED");
    }
}
