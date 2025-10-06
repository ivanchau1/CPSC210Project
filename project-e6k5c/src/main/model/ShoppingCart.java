package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public class ShoppingCart implements Writable {
    private ArrayList<Book> cart;
    private double totalPrice;

    // Constructor
    // EFFECTS: Constructs a ShoppingCart with an empty cart
    public ShoppingCart() {
        this.cart = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    // MODIFIES: this, book
    // EFFECTS: Adds a book to the cart
    public void addBook(Book book) {
        cart.add(book);
        totalPrice += book.getPrice();
        book.removeInventory(book, 1);
        EventLog.getInstance().logEvent(new Event(book.getTitle() + " added to cart"));
    }

    // REQUIRES: book is in the cart AND totalPrice > book.getPrice()
    // MODIFIES: this, book
    // EFFECTS: Removes a book from the cart
    public void removeBook(Book book) {
        if (totalPrice >= book.getPrice() && cart.contains(book)) {
            cart.remove(book);
            totalPrice -= book.getPrice();
            book.addInventory(book, 1);
            EventLog.getInstance().logEvent(new Event(book.getTitle() + " removed from cart"));
        }
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public ArrayList<Book> getCart() {
        return cart;
    }

    // EFFECTS: converts a ShoppingCart object into a JSON object
    public JSONObject toJsonObject() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("books", toJsonArray());
        jsonObject.put("total price", totalPrice);
        return jsonObject;
    }

    // EFFECTS: converts to JSONArray from the cart where each book is an JSONObject
    public JSONArray toJsonArray() {
        JSONArray jsonArray = new JSONArray();
        for (Book book : cart) {
            jsonArray.put(book.toJsonObject());
        }
        return jsonArray;
    }
}
