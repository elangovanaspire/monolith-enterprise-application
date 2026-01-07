package com.mycompany.sp.params;

/**
 * Centralized error keys and messages for the application.
 * Follows the custom rule of defining error identifiers and messages.
 */
public enum ErrorKey {
    // General validation errors
    INVALID_INPUT("Invalid input provided"),
    RESOURCE_NOT_FOUND("Requested resource not found"),
    UNAUTHORIZED_ACCESS("Unauthorized access to resource"),
    
    // Specific domain validation errors
    INVALID_LOCATION_ID("Invalid Location ID"),
    INVALID_FACILITY_ID("Invalid Facility ID"),
    INVALID_USER_ID("Invalid User ID"),
    
    // Business logic errors
    DUPLICATE_RECORD("Duplicate record found"),
    RECORD_ALREADY_EXISTS("Record already exists"),
    
    // System errors
    SYSTEM_ERROR("An unexpected system error occurred"),
    DATABASE_ERROR("Database operation failed"),
    EXTERNAL_SERVICE_ERROR("External service communication failed");

    private final String message;

    ErrorKey(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
