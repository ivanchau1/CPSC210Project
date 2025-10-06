package persistence;

import static org.junit.jupiter.api.Assertions.*;

import model.Book;

public class JsonTest {
    protected void checkBook(double price, Book book) {
        assertEquals(price, book.getPrice());
    }   
}
