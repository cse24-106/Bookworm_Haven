package com.felix.bookwormlib.models;

import java.io.*;
import java.util.*;

public class DatabaseHandler {
    //file paths
    private static final String USER_FILE = "src/main/resources/data/UserDetails";
    private static final String BOOKS_FILE = "src/main/resources/data/Booksdetails.txt";

    // user operations
    public void addUser(User user) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE, true))) {
            String record = String.format("%d;%s;%s;%s;%s;%b",
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getAddress(),
                    user.getPassword(),
                    user.isAdmin());
            writer.write(record);
            writer.newLine();
        }
    }

    public List<User> getAllUsers() throws IOException {
        List<User> users = new ArrayList<>();
        File file = new File(USER_FILE);

        System.out.println("Looking for user file at: " + file.getAbsolutePath());

        if (!file.exists()) {
            System.out.println("User file does not exist!");
            return users;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 6) {
                    users.add(new User(
                            Integer.parseInt(parts[0].trim()),
                            parts[1].trim(),
                            parts[2].trim(),
                            parts[3].trim(),
                            parts[4].trim(),
                            Boolean.parseBoolean(parts[5].trim())
                    ));
                }
            }
        }
        System.out.println("Loaded " + users.size() + " users");
        return users;
    }

    //save user
    public void saveUser(User user) {
        File file = new File(USER_FILE);
        System.out.println("Saving User to: " + file.getAbsolutePath());
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE, true))) {
            writer.write(user.toString());
            writer.newLine();
            System.out.println("User saved: " + user.getName());
        } catch (IOException e) {
            System.err.println("Error saving User: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // saves books
    public void saveBook(Book book) {
        File file = new File(BOOKS_FILE);
        System.out.println("Saving book to: " + file.getAbsolutePath());
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKS_FILE, true))) {
            writer.write(book.toFileString());
            writer.newLine();
            System.out.println("Book saved: " + book.getTitle());
        } catch (IOException e) {
            System.err.println("Error saving book: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // loads books
    public List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();
        File file = new File(BOOKS_FILE);

        System.out.println("Loading books from: " + file.getAbsolutePath());
        System.out.println("File exists: " + file.exists());
        System.out.println("File size: " + (file.exists() ? file.length() + " bytes" : "N/A"));

        if (!file.exists()) {
            System.out.println("Creating new books file...");
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Book book = Book.fromFileString(line);
                if (book != null) books.add(book);
            }
        } catch (IOException e) {
            System.err.println("Error creating books file: " + e.getMessage());
            e.printStackTrace();
        }
        return books;
    }

    // id generation
    public int generateUserId() throws IOException {
        List<User> users = getAllUsers();
        if (users.isEmpty()) return 1000;
        return users.get(users.size() - 1).getId() + 1;
    }
}