import java.util.*;

class TemporalKVStore {
    private static final String DELETED = "__DELETED__";
    private final Map<String, TreeMap<Integer, String>> store;

    public TemporalKVStore() {
        this.store = new HashMap<>();
    }

    public String get(String key, int timestamp) {
        TreeMap<Integer, String> timeline = store.get(key);
        if (timeline == null) {
            return "";
        }

        Map.Entry<Integer, String> entry = timeline.floorEntry(timestamp);
        if (entry == null) {
            return "";
        }

        String val = entry.getValue();
        return val == DELETED ? "" : val;
    }

    public void set(String key, String value, int timestamp) {
        store.putIfAbsent(key, new TreeMap<>());
        store.get(key).put(timestamp, value);
    }

    public void remove(String key, int timestamp) {
        store.putIfAbsent(key, new TreeMap<>());
        store.get(key).put(timestamp, DELETED);
    }
}
