package com.skybook.model;
import java.io.Serializable;
public record Airport(String code, String name, String city) implements Serializable {
    @Override public String toString() { return code + " - " + city; }
}
