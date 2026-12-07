package com.skybook.model;
import com.skybook.enums.UserRole;
public class AirlineStaff extends User {
    private final String employeeCode;
    public AirlineStaff(String id, String name, String email, String passwordHash, String employeeCode) {
        super(id, name, email, passwordHash, UserRole.STAFF);
        this.employeeCode = employeeCode;
    }
    public String getEmployeeCode() { return employeeCode; }
}
