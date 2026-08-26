package com.example.packagerouter.model;

import java.util.Objects;

public record PackageItem(String id, int priority) {
    public PackageItem {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Package ID must not be blank");
        }
        if (priority < 0 || priority > 100) {
            throw new IllegalArgumentException("Priority must be between 0 and 100");
        }
        id = id.trim();
        Objects.requireNonNull(id);
    }
}