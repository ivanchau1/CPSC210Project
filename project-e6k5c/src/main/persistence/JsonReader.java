package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONObject;
import org.json.JSONArray;

import model.Book;
import model.ShoppingCart;

// Referenced from the JsonSerializationDemo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public class JsonReader {
    private String source;

    // EFFECTS: creates reader to read from give source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads ShoppingCart from file and returns it,,
    //          throws IOException if file cannot be read
    public ShoppingCart read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseShoppingCart(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();
    }

    // MODIFIES: cart
    // EFFECTS: traverse through ShoppingCart fro JSON object and returns it
    private ShoppingCart parseShoppingCart(JSONObject jsonObject) {
        ShoppingCart cart = new ShoppingCart();
        addBooks(cart, jsonObject);
        return cart;
    }

    // MODIFIES: cart
    // EFFECTS: traverses through books from JSON object and adds them to ShoppingCart
    private void addBooks(ShoppingCart cart, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("books");
        for (Object json : jsonArray) {
            JSONObject nextBook = (JSONObject) json;
            addBook(cart, nextBook);
        }
    }

    // MODIFIES: cart
    // EFFECTS: traverses book from JSON object and adds it to ShoppingCart
    private void addBook(ShoppingCart cart, JSONObject jsonObject) {
        String title = jsonObject.getString("title");
        String author = jsonObject.getString("author");
        String isbn = jsonObject.getString("isbn");
        int inventory = jsonObject.getInt("inventory");
        double price = jsonObject.getDouble("price");
        Book book = new Book(title, author, isbn, inventory, price);
        cart.addBook(book);
    }
}
