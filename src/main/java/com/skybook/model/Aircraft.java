package com.skybook.model;
import java.io.Serializable;
public record Aircraft(String registration, String model, int capacity) implements Serializable {
    public Aircraft {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
    }
}
