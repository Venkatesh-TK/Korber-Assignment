package com.demo.order.exception;

public class OrderProcessingException extends ApiException {

    public OrderProcessingException(String msg) {
        super(msg, "ORDER_FAILED");
    }
}
