package com.demo.inventory.exception;

public class InsufficientStockException extends ApiException {

    public InsufficientStockException(Long productId) {
        super("Insufficient stock for product " + productId, "OUT_OF_STOCK");
    }
}
