package model;

import org.json.JSONObject;

import persistence.Writable;

public class Book implements Writable {
    private String title;
    private String author;
    private String isbn;
    private int inventory;
    private double price;

    // Constructor
    // REQUIRES: title, author, ISBN, inventory, and price are not null 
    //           AND inventory >= 0 AND price >= 0
    // EFFECTS: Constructs a book object with the given title, author, ISBN, inventory, and price
    public Book(String title, String author, String isbn, int inventory, double price) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.inventory = inventory;
        this.price = price;
    }

    // REQUIRES: amount > 0
    // MODIFIES: this
    // EFFECTS: adds the given amount of books to store inventory
    public void addInventory(Book book, int amount) {
        this.inventory += amount;
    }

    // REQUIRES: amount > 0 AND inventory >= amount
    // MODIFIES: this
    // EFFECTS: removes the given amount of books from store inventory
    public void removeInventory(Book book, int amount) {
        this.inventory -= amount;
    }

    // MODIFIES: this
    // EFFECTS: returns the given string to upper case
    public String setStringUpperCase(String str) {
        return str.toUpperCase();
    }
    
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getInventory() {
        return inventory;
    }

    public double getPrice() {
        return price;
    }

    // EFFECTS: converts a book object into a JSON object
    public JSONObject toJsonObject() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("title", title);
        jsonObject.put("author", author);
        jsonObject.put("isbn", isbn);
        jsonObject.put("inventory", inventory);
        jsonObject.put("price", price);
        return jsonObject;
    }
}
