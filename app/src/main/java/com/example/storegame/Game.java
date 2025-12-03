package com.example.storegame;

public class Game {
    private int id;
    private String title;
    private String genre;
    private double price;
    private int quantity;
    private String description;

    public Game() {}

    public Game(int id, String title, String genre, double price, int quantity, String description) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.price = price;
        this.quantity = quantity;
        this.description = description;
    }

    public Game(String title, String genre, double price, int quantity, String description) {
        this.title = title;
        this.genre = genre;
        this.price = price;
        this.quantity = quantity;
        this.description = description;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description;}
}