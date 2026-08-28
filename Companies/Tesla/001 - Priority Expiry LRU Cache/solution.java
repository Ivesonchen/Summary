import java.util.*;

public class PriorityExpiryLRUCache {
    private final int capacity;

    private final Map<String, String> cache;
    private final Map<String, Integer> priorities;
    private final Map<String, Integer> expiryTimes;
    private final Map<String, Integer> accessTimes;

    public PriorityExpiryLRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.priorities = new HashMap<>();
        this.expiryTimes = new HashMap<>();
        this.accessTimes = new HashMap<>();
    }

    public String get(String key, int currentTime) {
        if (!cache.containsKey(key)) {
            return "";
        }

        // Check if expired
        if (expiryTimes.get(key) <= currentTime) {
            removeKey(key);
            return "";
        }

        // Update access time
        accessTimes.put(key, currentTime);
        return cache.get(key);
    }

    public void set(String key, String value, int priority, int expiryTime, int currentTime) {
        if (cache.containsKey(key)) {
            cache.put(key, value);
            priorities.put(key, priority);
            expiryTimes.put(key, expiryTime);
            accessTimes.put(key, currentTime);
        } else {
            if (cache.size() >= capacity) {
                evictItem(currentTime);
            }

            cache.put(key, value);
            priorities.put(key, priority);
            expiryTimes.put(key, expiryTime);
            accessTimes.put(key, currentTime);
        }
    }

    public String evictItem(int currentTime) {
        if (cache.isEmpty()) {
            return "";
        }

        String keyToEvict = null;

        // Check for expired items
        int earliestExpiry = Integer.MAX_VALUE;
        for (String key : cache.keySet()) {
            int expiry = expiryTimes.get(key);
            if (expiry <= currentTime) {
                // Found an expired item - track the earliest one
                if (expiry < earliestExpiry) {
                    earliestExpiry = expiry;
                    keyToEvict = key;
                }
            }
        }

        if (keyToEvict != null) {
            removeKey(keyToEvict);
            return keyToEvict;
        }

        // No expired items, find lowest priority
        int lowestPriority = Integer.MAX_VALUE;
        for (String key : cache.keySet()) {
            int priority = priorities.get(key);
            if (priority < lowestPriority) {
                lowestPriority = priority;
            }
        }

        // Among items with lowest priority, find LRU
        int oldestAccessTime = Integer.MAX_VALUE;
        for (String key : cache.keySet()) {
            if (priorities.get(key) == lowestPriority) {
                int accessTime = accessTimes.get(key);
                if (accessTime < oldestAccessTime) {
                    oldestAccessTime = accessTime;
                    keyToEvict = key;
                }
            }
        }

        if (keyToEvict != null) {
            removeKey(keyToEvict);
        }

        return keyToEvict == null ? "" : keyToEvict;
    }

    private void removeKey(String key) {
        cache.remove(key);
        priorities.remove(key);
        expiryTimes.remove(key);
        accessTimes.remove(key);
    }

    public int size() {
        return cache.size();
    }

    public boolean containsKey(String key) {
        return cache.containsKey(key);
    }
}
