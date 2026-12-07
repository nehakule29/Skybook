package com.skybook.model;
import com.skybook.enums.UserRole;
public class Passenger extends User {
    private String phone;
    public Passenger(String id, String name, String email, String passwordHash, String phone) {
        super(id, name, email, passwordHash, UserRole.PASSENGER);
        this.phone = phone;
    }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
