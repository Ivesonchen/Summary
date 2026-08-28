import java.util.*;
import java.math.*;

class KeyValueStore {
    private Map<String, String> store;

    public KeyValueStore() {
        this.store = new HashMap<>();
    }

    public void set(String key, String value) {
        store.put(key, value);
    }

    public String get(String key) {
        String value = store.get(key);
        return value != null ? value : "Not Exist";
    }

    public void unset(String key) {
        store.remove(key);
    }
}
