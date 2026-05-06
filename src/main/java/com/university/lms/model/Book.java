package com.university.lms.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

public class Book {
    @BsonId
    private ObjectId id;

    @BsonProperty("isbn")
    private String isbn;

    @BsonProperty("title")
    private String title;

    @BsonProperty("author")
    private String author;

    @BsonProperty("price")
    private double price;

    @BsonProperty("availableCopies")
    private int availableCopies;

    @BsonProperty("totalCopies")
    private int totalCopies;

    public Book() {
        // Required for POJO mapping
    }

    public Book(String isbn, String title, String author, double price, int totalCopies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    // Getters and Setters
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getAvailableCopies() { return availableCopies; }
    public void setAvailableCopies(int availableCopies) { this.availableCopies = availableCopies; }

    public int getTotalCopies() { return totalCopies; }
    public void setTotalCopies(int totalCopies) { this.totalCopies = totalCopies; }

    @Override
    public String toString() {
        return title + " by " + author + " (" + isbn + ")";
    }
}
