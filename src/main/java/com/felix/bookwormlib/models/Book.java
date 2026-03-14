package com.felix.bookwormlib.models;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;

public class Book {
    private final SimpleStringProperty isbn;
    private final SimpleStringProperty title;
    private final SimpleStringProperty author;
    private final SimpleStringProperty genre;
    private final SimpleBooleanProperty available;
    private final SimpleDoubleProperty price;

    public Book(String isbn, String title, String author, String genre, double price, boolean available) {
        this.isbn = new SimpleStringProperty(isbn);
        this.title = new SimpleStringProperty(title);
        this.author = new SimpleStringProperty(author);
        this.genre = new SimpleStringProperty(genre);
        this.price = new SimpleDoubleProperty(price);
        this.available = new SimpleBooleanProperty(available);
    }

    public SimpleStringProperty isbnProperty() { return isbn; }
    public SimpleStringProperty titleProperty() { return title; }
    public SimpleStringProperty authorProperty() { return author; }
    public SimpleStringProperty genreProperty() { return genre; }
    public SimpleDoubleProperty priceProperty() { return price; }
    public SimpleBooleanProperty availableProperty() { return available; }

    public String getIsbn() { return isbn.get(); }
    public String getTitle() { return title.get(); }
    public String getAuthor() { return author.get(); }
    public String getGenre() { return genre.get(); }
    public double getPrice() { return price.get(); }
    public boolean isAvailable() { return available.get(); }

    public void setIsbn(String isbn) { this.isbn.set(isbn); }
    public void setTitle(String title) { this.title.set(title); }
    public void setAuthor(String author) { this.author.set(author); }
    public void setGenre(String genre) { this.genre.set(genre); }
    public void setPrice(double price) { this.price.set(price); }
    public void setAvailable(boolean available) { this.available.set(available); }


    // File format: ISBN;Title;Author;Genre;isAvailable;Price
    public String toFileString() {
        return String.format("%s;%s;%s;%s;%.2f;%b",
                getIsbn(), getTitle(), getAuthor(), getGenre(), getPrice(), isAvailable());
    }

    public static Book fromFileString(String dataLine) {
        String[] parts = dataLine.split(";");
        if (parts.length < 6) return null;

        try {
            return new Book(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    Double.parseDouble(parts[4]),
                    Boolean.parseBoolean(parts[5])
            );
        } catch (Exception e) {
            System.err.println("Error parsing book: " + dataLine);
            return null;
        }
    }
}