package persistence;

import static org.junit.Assert.fail;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.Test;

import model.ShoppingCart;

public class JsonReaderTest extends JsonTest {

    @Test
    public void testReaderInvalidFile() {
        JsonReader reader = new JsonReader("./data/doesNotExist.json");
        try {
            ShoppingCart cart = reader.read();
            fail();
        } catch (IOException e) {
            // Test passed
        }
    }

    @Test
    public void testReaderEmptyShoppingCart() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyShoppingCart.json");
        try {
            ShoppingCart cart = reader.read();
            assertTrue(cart.getCart().isEmpty());
            assertEquals(0, cart.getTotalPrice());
        } catch (IOException e) {
            fail("Cannot read file");
        }
    }

    @Test
    public void testReaderGeneralShoppingCart() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralShoppingCart.json");
        try {
            ShoppingCart cart = reader.read();
            assertEquals(33.98, cart.getTotalPrice());
            assertEquals(2, cart.getCart().size());
            checkBook(15.99, cart.getCart().get(0));
            checkBook(17.99, cart.getCart().get(1));
        } catch (IOException e) {
            fail("Cannot read file");
        }
    }
}
