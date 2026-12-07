package com.skybook.repository;
import com.skybook.model.User;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class UserRepository {
    private final Map<String, User> users = new ConcurrentHashMap<>();
    public void save(User user) { users.put(user.getEmail(), user); }
    public Optional<User> findByEmail(String email) { return Optional.ofNullable(users.get(email.toLowerCase())); }
    public Collection<User> findAll() { return List.copyOf(users.values()); }
    public boolean exists(String email) { return users.containsKey(email.toLowerCase()); }
}
