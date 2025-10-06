package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestShoppingCart {
    private ShoppingCart cart;
    private Book book1;
    private Book book2;
    private Book book3;

    @BeforeEach
    public void setUp() {
        cart = new ShoppingCart();
        book1 = new Book("ANIMAL FARM", "GEORGE ORWELL", "9780451526342", 10, 15.99);
        book2 = new Book("1984", "GEORGE ORWELL", "9780451524936", 5, 17.99);
        book3 = new Book("THE GREAT GATSBY", "F. SCOTT FITZGERALD", "9780743273565", 8, 22.99);
    }

    @Test
    void testConstructor() {
        assertEquals(0, cart.getCart().size());
        assertEquals(0.0, cart.getTotalPrice());
    }

    @Test
    void testAddBook() {
        cart.addBook(book1);
        assertEquals(1, cart.getCart().size());
        assertEquals(15.99, cart.getTotalPrice());
        assertTrue(cart.getCart().contains(book1));
    }

    @Test
    void testAddMultipleBooks() {
        cart.addBook(book1);
        cart.addBook(book2);
        assertEquals(2, cart.getCart().size());
        assertEquals((15.99 + 17.99),cart.getTotalPrice());
        assertTrue(cart.getCart().contains(book1));
        assertTrue(cart.getCart().contains(book2));
    }

    @Test
    void testRemoveBook() {
        cart.addBook(book1);
        cart.removeBook(book1);
        assertEquals(0, cart.getCart().size());
        assertEquals(0.0, cart.getTotalPrice());
        assertFalse(cart.getCart().contains(book1));
    }

    @Test
    void testRemoveMultipleBooks() {
        cart.addBook(book1);
        cart.addBook(book2);
        cart.addBook(book3);
        cart.removeBook(book1);
        cart.removeBook(book2);
        assertEquals(1, cart.getCart().size());
        assertEquals(22.99, cart.getTotalPrice());
        assertFalse(cart.getCart().contains(book1));
        assertFalse(cart.getCart().contains(book2));
    }

    @Test
    void testRemoveNonExistentBook() {
        cart.removeBook(book1); 
        assertEquals(0, cart.getCart().size());
        assertEquals(0.0, cart.getTotalPrice());
        assertFalse(cart.getCart().contains(book1));
    }
}
