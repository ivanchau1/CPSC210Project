package model;

import java.util.Set;
import java.util.HashSet;

public class BookStore {
    private HashSet<Book> catalog;

    // Constructor
    // EFFECTS: Constructs a BookStore with an empty catalog
    public BookStore() {
        catalog = new HashSet<>();
    }

    // EFFECTS: Searches for a book by its title
    //          If the book is found, it returns the true
    //          If the book is not found, it returns false
    public Boolean isInCatalog(String title) {
        for (Book book : catalog) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }
        return false;
    }

    // EFFECTS: Returns the book with the given title
    //          If the book is found in catalog, returns book
    //          If the book is not found, returns null
    public Book getBookByTitle(String title) {
        for (Book book : catalog) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    // REQUIRES: book is not in catalog
    // MODIFIES: this
    // EFFECTS: Adds a book to the catalog
    //          If the book already exists, it does not add it again
    public void addBook(Book book) {
        catalog.add(book);
    }

    // MODIFIES: this
    // EFFECTS: Returns the given string to upper case
    public String setStringUpperCase(String str) {
        return str.toUpperCase();
    }

    public Set<Book> getCatalog() {
        return catalog;
    }

}
