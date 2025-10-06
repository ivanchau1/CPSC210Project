package persistence;

import org.json.JSONObject;


// Referenced from the JsonSerializationDemo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public interface Writable {
    // EFFECTS: returns a JSON object
    JSONObject toJsonObject();
}