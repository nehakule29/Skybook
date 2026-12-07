package com.skybook.model;
import java.io.Serializable;
public record Route(Airport origin, Airport destination, int distanceKm) implements Serializable {
    public Route { if (distanceKm <= 0) throw new IllegalArgumentException("Distance must be positive"); }
}
