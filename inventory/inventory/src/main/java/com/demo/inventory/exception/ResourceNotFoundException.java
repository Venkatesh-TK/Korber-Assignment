package com.demo.inventory.exception;

public class ResourceNotFoundException extends ApiException {

    public ResourceNotFoundException(String resource, Object id) {
        super(resource + " not found with id " + id, "NOT_FOUND");
    }
}
