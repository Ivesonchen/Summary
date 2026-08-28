import java.util.*;
import java.math.*;

public class InMemoryDB {
    // The main map: key -> (field -> value)
    private final Map<String, Map<String, String>> db;

    public InMemoryDB() {
        db = new HashMap<>();
    }

    public void setData(String key, String field, String value) {
        db.putIfAbsent(key, new HashMap<>());
        db.get(key).put(field, value);
    }

    public String getData(String key, String field) {
        if (!db.containsKey(key))
            return "";

        Map<String, String> fields = db.get(key);
        String value = fields.get(field);
        return value != null ? value : "";
    }

    public boolean deleteData(String key, String field) {
        if (!db.containsKey(key))
            return false;

        Map<String, String> fields = db.get(key);
        if (fields.containsKey(field)) {
            fields.remove(field);
            
            // If the record is empty after removal, remove the key entirely
            if (fields.isEmpty()) {
                db.remove(key);
            }
            return true;
        }
        return false;
    }

}
