package com.mycompany.monolith.sp.params;

public enum ErrorKey {
    INVALID_INPUT("Invalid input provided"),
    RESOURCE_NOT_FOUND("Requested resource not found"),
    UNAUTHORIZED_ACCESS("Unauthorized access"),
    VALIDATION_ERROR("Validation failed"),
    SYSTEM_ERROR("Internal system error");

    private final String message;

    ErrorKey(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
