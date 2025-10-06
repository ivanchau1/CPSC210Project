package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestBookStore {
    private BookStore catalog;
    private Book book1;
    private Book book2;
    private Book book3;

    @BeforeEach
    public void setUp() {
        catalog = new BookStore();
        book1 = new Book("ANIMAL FARM", "GEORGE ORWELL", "9780451526342", 10, 15.99);
        book2 = new Book("1984", "GEORGE ORWELL", "9780451524936", 5, 17.99);
        book3 = new Book("THE GREAT GATSBY", "F. SCOTT FITZGERALD", "9780743273565", 8, 22.99);
    }

    @Test
    void testConstructor() {
        assertEquals(0, catalog.getCatalog().size());
    }

    @Test
    void testAddbook() {
        catalog.addBook(book1);
        assertEquals(1, catalog.getCatalog().size());
        assertTrue(catalog.getCatalog().contains(book1));
    }

    @Test
    void testAddMultipleBooks() {
        catalog.addBook(book1);
        catalog.addBook(book2);
        assertEquals(2, catalog.getCatalog().size());
        assertTrue(catalog.getCatalog().contains(book1));
        assertTrue(catalog.getCatalog().contains(book2));
    }

    @Test
    void testAddDuplicateBook() {
        catalog.addBook(book1);
        catalog.addBook(book1);
        assertEquals(1, catalog.getCatalog().size());
    }

    @Test
    void testIsInCatalog() {
        catalog.addBook(book1);
        catalog.addBook(book2);
        catalog.addBook(book3);
        assertTrue(catalog.isInCatalog("ANIMAL FARM"));
        assertTrue(catalog.isInCatalog("1984"));
        assertFalse(catalog.isInCatalog("THE GREAT GATSB"));
    }

    @Test
    void testGetBookByTitle() {
        catalog.addBook(book1);
        catalog.addBook(book2);
        catalog.addBook(book3);
        assertEquals(book1, catalog.getBookByTitle("ANIMAL FARM"));
        assertEquals(book2, catalog.getBookByTitle("1984"));
        assertNull(catalog.getBookByTitle("THE GREAT"));
    }
    
    @Test
    void testSetStringUpperCase() {
        String input = "animal farm";
        assertEquals("ANIMAL FARM", catalog.setStringUpperCase(input));
    }
}
