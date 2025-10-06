package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestBook {
    private Book book;

    @BeforeEach
    public void setUp() {
        book = new Book("ANIMAL FARM", "GEORGE ORWELL", "9780451526342", 10, 15.99);
    }

    @Test
    void testConstructor() {
        assertEquals("ANIMAL FARM", book.getTitle());
        assertEquals("GEORGE ORWELL", book.getAuthor());
        assertEquals("9780451526342", book.getIsbn());
        assertEquals(10, book.getInventory());
        assertEquals(15.99, book.getPrice());
    }

    @Test
    void testAddInventory() {
        book.addInventory(book, 5);
        assertEquals(15, book.getInventory());
    }

    @Test
    void testRemoveInventory() {
        book.removeInventory(book, 3);
        assertEquals(7, book.getInventory());
    }

    @Test
    void testSetStringUpperCase() {
        Book book2 = new Book("the great gatsby", "F. SCOTT FITZGERALD", "9780743273565", 8, 22.99);
        assertEquals("THE GREAT GATSBY", book2.setStringUpperCase(book2.getTitle()));
    }
}
