package persistence;

import java.io.IOException;

import org.junit.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.Book;
import model.ShoppingCart;

public class JsonWriterTest extends JsonTest {
    @Test
    public void testWriterInvalidFile() {
        try {
            ShoppingCart cart = new ShoppingCart();
            JsonWriter writer = new JsonWriter("./data/doesNot*Existjson");
            writer.open();
            fail();
        } catch (IOException e) {
            // Test pass
        }
    }

    @Test
    public void testWriterEmptyShoppingCart() {
        try {
            ShoppingCart cart = new ShoppingCart();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyShoppingCart.json");
            writer.open();
            writer.write(cart);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyShoppingCart.json");
            cart = reader.read();
            assertTrue(cart.getCart().isEmpty());
            assertEquals(0, cart.getTotalPrice());
        } catch (IOException e) {
            fail();
        }
    }

    @Test
    public void testWriterGeneralShoppingCart() {
        try {
            ShoppingCart cart = new ShoppingCart();
            cart.addBook(new Book("ANIMAL FARM", "GEORGE ORWELL", "9780451526342", 8, 15.99));
            cart.addBook(new Book("1984", "GEORGE ORWELL", "9780451524936", 8, 17.99));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralShoppingCart.json");
            writer.open();
            writer.write(cart);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralShoppingCart.json");
            cart = reader.read();
            assertEquals(33.98, cart.getTotalPrice());
            assertEquals(2, cart.getCart().size());

            checkBook(15.99, cart.getCart().get(0));
            checkBook(17.99, cart.getCart().get(1));
        } catch (IOException e) {
            fail();
        }
    }
}
