package com.ross.enterprise.sp.params;

public enum ErrorKey {
    INVALID_INPUT("Invalid input provided"),
    RESOURCE_NOT_FOUND("Requested resource not found"),
    UNAUTHORIZED_ACCESS("Unauthorized access"),
    SYSTEM_ERROR("Internal system error");

    private final String message;

    ErrorKey(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
