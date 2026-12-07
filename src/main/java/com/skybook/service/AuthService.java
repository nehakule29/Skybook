package com.skybook.service;
import com.skybook.exception.*;
import com.skybook.model.*;
import com.skybook.repository.UserRepository;
import com.skybook.util.IdGenerator;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class AuthService {
    private final UserRepository users;
    public AuthService(UserRepository users) { this.users = users; }
    public Passenger register(String name, String email, String password, String phone) {
        if (users.exists(email)) throw new DuplicateUserException("Email already registered");
        Passenger p = new Passenger(IdGenerator.next("USR"), name, email, hash(password), phone);
        users.save(p); return p;
    }
    public User login(String email, String password) {
        User user = users.findByEmail(email).orElseThrow(() -> new InvalidCredentialsException("Invalid login"));
        if (!user.getPasswordHash().equals(hash(password))) throw new InvalidCredentialsException("Invalid login");
        return user;
    }
    public void seedAdmin() {
        if (!users.exists("admin@skybook.local"))
            users.save(new Admin("ADMIN-1", "SkyBook Admin", "admin@skybook.local", hash("admin123")));
    }
    private String hash(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
            return java.util.HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) { throw new IllegalStateException(e); }
    }
}
