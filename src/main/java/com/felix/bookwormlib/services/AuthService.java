package com.felix.bookwormlib.services;

import com.felix.bookwormlib.models.DatabaseHandler;
import com.felix.bookwormlib.models.User;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class AuthService {
    private final DatabaseHandler dbHandler;

    public AuthService(DatabaseHandler dbHandler) {
        this.dbHandler = dbHandler;
    }

    public User authenticate(String username, String password) throws AuthenticationException {
        try {
            System.out.println("[Auth] Attempting login for: " + username);
            List<User> users = dbHandler.getAllUsers();
            System.out.println("[Auth] Total users loaded: " + users.size());

            for (User user : users) {
                System.out.println("[Auth] Checking user: " + user.getEmail());
                if (user.getEmail().equals(username)) {
                    System.out.println("[Auth] User found: " + user.getEmail());
                    if (user.getPassword().equals(password)) {
                        System.out.println("[Auth] Password match!");
                        return user;
                    } else {
                        System.out.println("[Auth] Password mismatch");
                        throw new AuthenticationException("Invalid password");
                    }
                }
            }
            System.out.println("[Auth] User not found: " + username);
            throw new AuthenticationException("User not found");
        } catch (IOException e) {
            System.err.println("[Auth] Database error: " + e.getMessage());
            throw new AuthenticationException("Database error: " + e.getMessage());
        }
    }

    public void DatabaseHandler() {
        createDataDirectory();
    }

    private void createDataDirectory() {
        File dataDir = new File("src/main/resources/data");
        if (!dataDir.exists()) {
            if (dataDir.mkdirs()) {
                System.out.println("Created data directory: " + dataDir.getAbsolutePath());
            } else {
                System.err.println("Failed to create data directory!");
            }
        }
    }
}