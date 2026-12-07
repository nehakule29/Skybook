package com.skybook.model;
import com.skybook.enums.UserRole;
import java.io.Serializable;
import java.util.Objects;

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String name;
    private final String email;
    private String passwordHash;
    private final UserRole role;

    protected User(String id, String name, String email, String passwordHash, UserRole role) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.email = Objects.requireNonNull(email).trim().toLowerCase();
        this.passwordHash = Objects.requireNonNull(passwordHash);
        this.role = Objects.requireNonNull(role);
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = Objects.requireNonNull(name); }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = Objects.requireNonNull(passwordHash); }
    public UserRole getRole() { return role; }
    @Override public boolean equals(Object o) { return o instanceof User u && email.equals(u.email); }
    @Override public int hashCode() { return email.hashCode(); }
    @Override public String toString() { return role + " | " + name + " | " + email; }
}
