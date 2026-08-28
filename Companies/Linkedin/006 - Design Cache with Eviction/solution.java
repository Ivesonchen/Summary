import java.util.*;

// --- Interface for rankable objects ---
interface Rankable {
    int getRank();
}

// --- Interface for data source ---
interface DataSource<K, V extends Rankable> {
    V get(K key);
}

// --- Data record from data source ---
class Record implements Rankable {
    private final String value;
    private final int rank;

    public Record(String value, int rank) {
        this.value = value;
        this.rank = rank;
    }

    @Override
    public int getRank() {
        return rank;
    }

    @Override
    public String toString() {
        return value + "(rank=" + rank + ")";
    }
}

class MockDataSource implements DataSource<String, Record> {
    private final Map<String, Record> db = new HashMap<>();

    public void put(String key, Record value) {
        db.put(key, value);
    }

    @Override
    public Record get(String key) {
        return db.get(key);
    }
}

public class Cache<K, V extends Rankable> {
    private final DataSource<K, V> ds;
    private final int capacity;
    private final Map<K, V> cache;
    private final TreeMap<Integer, HashSet<K>> rankToKeys;

    public Cache(DataSource<K, V> ds, int capacity) {
        this.ds = ds;
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.rankToKeys = new TreeMap<>();
    }

    public V get(K key) {
        // If present in cache, return it directly.
        if (cache.containsKey(key)) {
            return cache.get(key);
        }

        // Not in cache: get from data source.
        V value = ds.get(key);
        if (value == null) {
            return null;
        }

        if (cache.size() < capacity) {
            // If cache has space, simply add it.
            cache.put(key, value);
            addToRankMap(key, value.getRank());
        } else {
            // Evict the lowest rank entry
            int lowestRank = rankToKeys.firstKey();
            HashSet<K> keys = rankToKeys.get(lowestRank);
            K evictKey = keys.iterator().next();
            keys.remove(evictKey);

            if (keys.isEmpty()) {
                rankToKeys.remove(lowestRank);
            }
            cache.remove(evictKey);

            // Add new entry
            cache.put(key, value);
            addToRankMap(key, value.getRank());
        }
        return value;
    }

    private void addToRankMap(K key, int rank) {
        rankToKeys.putIfAbsent(rank, new HashSet<>());
        rankToKeys.get(rank).add(key);
    }

    /**
     * Helper method for visualizing the current state of the cache.
     */
    public Map<K, V> getCacheState() {
        return cache;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println("=== Test 1 ===");
        MockDataSource ds = new MockDataSource();
        ds.put("A", new Record("a", 10));
        ds.put("B", new Record("b", 5));
        ds.put("C", new Record("c", 20));
        ds.put("D", new Record("d", 7));

        // Cache with capacity 2
        Cache<String, Record> cache = new Cache<>(ds, 2);
        System.out.println(cache.get("A")); // Expected: a(rank=10)
        System.out.println(cache.getCacheState()); // Expected: {A=a(rank=10)}

        System.out.println(cache.get("B")); // Expected: b(rank=5)
        System.out.println(cache.getCacheState()); // Expected: {A=a(rank=10), B=b(rank=5)}

        System.out.println(cache.get("A")); // Expected: a(rank=10)
        System.out.println(cache.getCacheState()); // Expected: {A=a(rank=10), B=b(rank=5)}

        System.out.println(cache.get("C")); // Expected: c(rank=20) - evicts B(rank=5)
        System.out.println(cache.getCacheState()); // Expected: {A=a(rank=10), C=c(rank=20)}

        System.out.println(cache.get("B")); // Expected: b(rank=5) - evicts A(rank=10)
        System.out.println(cache.getCacheState()); // Expected: {B=b(rank=5), C=c(rank=20)}

        System.out.println(cache.get("D")); // Expected: d(rank=7) - evicts B(rank=5)
        System.out.println(cache.getCacheState()); // Expected: {C=c(rank=20), D=d(rank=7)}

        System.out.println(cache.get("E")); // Expected: null
        System.out.println(cache.getCacheState()); // Expected: {C=c(rank=20), D=d(rank=7)}
    }

    private static void test2() {
        System.out.println("\n=== Test 2 ===");
        MockDataSource ds = new MockDataSource();
        ds.put("X", new Record("x", 15));
        ds.put("Y", new Record("y", 16));
        ds.put("Z", new Record("z", 17));
        ds.put("W", new Record("w", 10));
        ds.put("V", new Record("v", 25));
        ds.put("U", new Record("u", 8));

        // Cache with capacity 4
        Cache<String, Record> cache = new Cache<>(ds, 4);

        System.out.println(cache.get("X")); // Expected: x(rank=15)
        System.out.println(cache.getCacheState()); // Expected: {X=x(rank=15)}

        System.out.println(cache.get("Y")); // Expected: y(rank=15)
        System.out.println(cache.getCacheState()); // Expected: {X=x(rank=15), Y=y(rank=16)}

        System.out.println(cache.get("W")); // Expected: w(rank=10)
        System.out.println(cache.getCacheState()); // Expected: {X=x(rank=15), Y=y(rank=16), W=w(rank=10)}

        System.out.println(cache.get("V")); // Expected: v(rank=25)
        System.out.println(cache.getCacheState()); // Expected: {X=x(rank=15), Y=y(rank=16), W=w(rank=10), V=v(rank=25)}

        System.out.println(cache.get("Z")); // Expected: z(rank=17) - evicts W(rank=10)
        System.out.println(cache.getCacheState()); // Expected: {X=x(rank=15), Y=y(rank=16), V=v(rank=25), Z=z(rank=17)}

        System.out.println(cache.get("U")); // Expected: u(rank=8)
        System.out.println(cache.getCacheState()); // Expected: {U=u(rank=8), V=v(rank=25), Y=y(rank=16), Z=z(rank=17)}
    }

    private static void test3() {
        System.out.println("\n=== Test 3 ===");
        MockDataSource ds = new MockDataSource();
        ds.put("SINGLE", new Record("single", 42));
        ds.put("FIRST", new Record("first", 100));
        ds.put("SECOND", new Record("second", 50));

        // Cache with capacity 1
        Cache<String, Record> smallCache = new Cache<>(ds, 1);
        System.out.println(smallCache.get("SINGLE")); // Expected: single(rank=42)
        System.out.println(smallCache.getCacheState()); // Expected: {SINGLE=single(rank=42)}

        System.out.println(smallCache.get("FIRST")); // Expected: first(rank=100) - evicts SINGLE
        System.out.println(smallCache.getCacheState()); // Expected: {FIRST=first(rank=100)}

        System.out.println(smallCache.get("NONEXISTENT")); // Expected: null
        System.out.println(smallCache.getCacheState()); // Expected: {FIRST=first(rank=100)}

        System.out.println(smallCache.get("FIRST")); // Expected: first(rank=100)
        System.out.println(smallCache.getCacheState()); // Expected: {FIRST=first(rank=100)}

        System.out.println(smallCache.get("FIRST")); // Expected: first(rank=100)
        System.out.println(smallCache.getCacheState()); // Expected: {FIRST=first(rank=100)}

        System.out.println(smallCache.get("SECOND")); // Expected: second(rank=50) - evicts FIRST
        System.out.println(smallCache.getCacheState()); // Expected: {SECOND=second(rank=50)}
    }
}
