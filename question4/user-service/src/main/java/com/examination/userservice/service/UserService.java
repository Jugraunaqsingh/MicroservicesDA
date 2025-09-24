package com.examination.userservice.service;

import com.examination.userservice.model.User;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class UserService {

    private static final String USER_SERVICE = "userService";

    // Mock database
    private final Map<Long, User> users = new HashMap<>();
    private Long nextId = 1L;

    public UserService() {
        // Initialize with mock data
        createUser("john_doe", "john@example.com", "John Doe", "STUDENT");
        createUser("jane_smith", "jane@example.com", "Jane Smith", "STUDENT");
        createUser("admin", "admin@example.com", "Administrator", "ADMIN");
        createUser("teacher", "teacher@example.com", "Teacher", "INSTRUCTOR");
    }

    @Retry(name = USER_SERVICE)
    public User authenticate(String username, String password) {
        // Simulate authentication with external service
        if (Math.random() > 0.6) {
            throw new RuntimeException("Authentication service temporarily unavailable");
        }

        return users.values().stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Retry(name = USER_SERVICE)
    public User getUserById(Long id) {
        // Simulate database connectivity issues
        if (Math.random() > 0.7) {
            throw new RuntimeException("Database connection failed");
        }

        User user = users.get(id);
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        return user;
    }

    @Retry(name = USER_SERVICE)
    public User createUser(String username, String email, String fullName, String role) {
        // Simulate validation service calls
        if (Math.random() > 0.8) {
            throw new RuntimeException("Validation service temporarily unavailable");
        }

        User user = new User(nextId++, username, email, fullName, role,
                LocalDateTime.now(), "ACTIVE");
        users.put(user.getId(), user);
        return user;
    }

    @Retry(name = USER_SERVICE)
    public User updateUserStatus(Long id, String status) {
        // Simulate external service call
        if (Math.random() > 0.75) {
            throw new RuntimeException("Status update service temporarily unavailable");
        }

        User user = users.get(id);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        user.setStatus(status);
        return user;
    }

    @Retry(name = USER_SERVICE)
    public List<User> getAllUsers() {
        // Simulate database query
        if (Math.random() > 0.8) {
            throw new RuntimeException("Database query failed");
        }

        return new ArrayList<>(users.values());
    }

    @Retry(name = USER_SERVICE)
    public List<User> getUsersByRole(String role) {
        // Simulate filtered query
        if (Math.random() > 0.7) {
            throw new RuntimeException("Role service temporarily unavailable");
        }

        return users.values().stream()
                .filter(user -> user.getRole().equalsIgnoreCase(role))
                .toList();
    }
}
