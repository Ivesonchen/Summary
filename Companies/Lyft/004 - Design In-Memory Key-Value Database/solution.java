import java.util.*;
import java.math.*;

class Snapshot {
    Map<String, String> storeSnapshot;
    Map<String, Integer> valueCountSnapshot;

    Snapshot(Map<String, String> storeSnapshot, Map<String, Integer> valueCountSnapshot) {
        this.storeSnapshot = storeSnapshot;
        this.valueCountSnapshot = valueCountSnapshot;
    }
}

class InMemoryKVDB {
    private Map<String, String> store;
    private Map<String, Integer> valueCount;
    private Stack<Snapshot> transactionStack;

    public InMemoryKVDB() {
        // Main store: key -> value
        store = new HashMap<>();
        // Counts: value -> number of keys that have this value
        valueCount = new HashMap<>();
        // Stack to hold snapshots for nested transactions
        transactionStack = new Stack<>();
    }

    public void set(String key, String value) {
        if (store.containsKey(key)) {
            String oldValue = store.get(key);
            int count = valueCount.get(oldValue);
            if (count == 1) {
                valueCount.remove(oldValue);
            } else {
                valueCount.put(oldValue, count - 1);
            }
        }
        store.put(key, value);
        valueCount.put(value, valueCount.getOrDefault(value, 0) + 1);
    }

    public String get(String key) {
        if (store.containsKey(key)) {
            return store.get(key);
        } else {
            return "Not Exist";
        }
    }

    public void unset(String key) {
        if (store.containsKey(key)) {
            String oldValue = store.get(key);
            int count = valueCount.get(oldValue);
            if (count == 1) {
                valueCount.remove(oldValue);
            } else {
                valueCount.put(oldValue, count - 1);
            }
            store.remove(key);
        }
    }

    public int countValues(String value) {
        return valueCount.getOrDefault(value, 0);
    }

    public void begin() {
        // Push copies of the current store and value_count
        Map<String, String> storeCopy = new HashMap<>(store);
        Map<String, Integer> valueCountCopy = new HashMap<>(valueCount);
        transactionStack.push(new Snapshot(storeCopy, valueCountCopy));
    }

    public boolean rollback() {
        if (transactionStack.isEmpty()) {
            // No open transactions
            return false;
        }
        // Pop from the stack and restore
        Snapshot snapshot = transactionStack.pop();
        store = snapshot.storeSnapshot;
        valueCount = snapshot.valueCountSnapshot;
        return true;
    }

    public void commit() {
        if (!transactionStack.isEmpty()) {
            // Since we are already working on the current store
            // and valueCount with changes included, we just
            // clear the stack (they are effectively committed).
            transactionStack.clear();
        }
    }
}
