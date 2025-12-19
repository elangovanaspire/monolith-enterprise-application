package com.mycompany.entapp.snowman.domain.model;

// Using Java 21 record for immutable data
public record AppInfo(int id, String version) {
    // Compact constructor for validation
    public AppInfo {
        if (id < 0) {
            throw new IllegalArgumentException("ID must be non-negative");
        }
    }

    // Optional static factory method
    public static AppInfo create(int id, String version) {
        return new AppInfo(id, version);
    }
}
