package persistence;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

import org.json.JSONObject;

import java.io.*;

import model.ShoppingCart;

// Referenced from the JsonSerializationDemo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public class JsonWriter {
    private static final int INDENTFACTOR = 4;
    private PrintWriter writer; 
    private String destination;

    // EFFECTS: creates writer to write into destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer and throws FileNotFoundException when destination file 
    //          is unavailable
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON object of ShoppingCart object to file
    public void write(ShoppingCart cart) {
        JSONObject jsonObject = cart.toJsonObject();
        saveToFile(jsonObject.toString(INDENTFACTOR));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    public void saveToFile(String jsonObject) {
        writer.print(jsonObject);
    }
}
