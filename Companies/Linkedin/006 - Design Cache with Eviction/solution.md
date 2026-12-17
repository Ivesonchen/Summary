# Design Cache with Eviction

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | HARD |
| Topics | DESIGN, CONCURRENCY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/688d0798b6c09ad9a4fcc2da/practice?questionId=688d0850b6c09ad9a4fcc2db |

## Problem

A content management system requires a high-speed cache for key–value pairs, where each value has an associated **rank** indicating its priority or importance. Because the primary data source is slow, it's important to keep frequently accessed or high-ranked items readily available in the cache. When the cache is full, it should **evict the entry with the lowest rank**. If several entries share this minimum rank, any one of them can be removed.

You are given the following interfaces and class definitions:

**Java:**
```java
// --- Interface for rankable objects ---
interface Rankable {
    long getRank();
}

// --- Interface for data source ---
interface DataSource<K, V extends Rankable> {
    V get(K key);
}

// --- Data record from the data source ---
class Record implements Rankable {
    long rank;
    K key;
    V value;

    public Record(long rank, K key, V value) {
        ...
    }
}
```

**Python:**
```python
# --- Interface for rankable objects ---
class Rankable(ABC):
    @abstractmethod
    def getRank(self) -> int:
        pass

# --- Interface for data source ---
K = TypeVar('K')
V = TypeVar('V', bound=Rankable)

class DataSource(ABC, Generic[K, V]):
    @abstractmethod
    def get(self, key: K) -> Optional[V]:
        pass

# --- Data record from data source ---
class Record(Rankable):
    def __init__(self, value: str, rank: int):
        self.value = value
        self.rank = rank
    ...

```

Implement the `Cache` class with the following methods:

* `Cache(DataSource<K, V> ds, int capacity)`
  Initializes the cache with the specified slow data source `ds` and a positive integer `capacity`.

* `V get(K key)`
  Retrieves the value for `key` from the cache if it exists. If not, fetch the value from the slow data source, store it in the cache, and return it.

  * If neither the cache nor the data source contains the value, return `null`.
  * If the cache already contains the value, return it immediately.
  * If the cache is at full capacity when adding a new value, **evict** an existing entry to make space.
  * **Eviction policy:** Remove the entry with the **lowest rank**. If multiple entries have the same lowest rank, remove any one of them.

**Constraints:**

* The cache's `capacity` is a positive integer.
* All values implement `Rankable` and provide a valid integer rank.
* Multiple keys may share the same rank.
* All method calls are made sequentially (no need to support concurrency).

**Example**
>
> **Input:**
> Assuming the datasource contains records in format "key:val(rank)": [{"A": "a(rank=10)"}, {"B": "b(rank=5)"}, {"C": "c(rank=20)"}, {"D": "d(rank=7)"}]
>
> \["Cache", "get", "get", "get", "get", "get", "get", "get"]
> \[\[ds, 2], \["A"], \["B"], \["A"], \["C"], \["B"], \["D"], \["E"]]
>
> **Output:**
> \[null, "a", "b", "a", "c", "b", "d", null]
>
> **Explanation:**
>
> - `Cache cache = new Cache(ds, 2);` // Initialize with capacity 2 and a slow data source.
> - `cache.get("A");` // Returns "a"; cache state: {A=a(rank=10)}
> - `cache.get("B")`; // Returns "b"; cache state: {A=a(rank=10), B=b(rank=5)}
> - `cache.get("A");` // Returns "a"; cache state: {A=a(rank=10), B=b(rank=5)}
> - `cache.get("C");` // Returns "c)"; cache is full, evicts "B" (rank=5); cache state: {A=a(rank=10), C=c(rank=20)}
> - `cache.get("B");` // Returns "b"; cache is full, evicts "A" (rank=10); cache state: {B=b(rank=5), C=c(rank=20)}
> - `cache.get("D");` // Returns "d"; cache is full, evicts "B" (rank=5); cache state: {C=c(rank=20), D=d(rank=7)}
> - `cache.get("E");` // Returns null.

## 推荐算法

**按键查值，用有序排名表定位最低排名的旧条目**

命中时不改变排名。未命中时先确认数据源有值，避免为不存在的键腾位置。满容量时淘汰的是原有条目中排名最低的一个，即使新值排名更低，也要先腾出位置再存入它。

容量为 C，有 r 种排名。初始化时间 O(1)，命中平均时间 O(1)，未命中另加数据源读取时间。插入维护排名需 O(log(r + 1) + 1) 时间，淘汰时遍历稀疏哈希桶最坏可达 O(C)。缓存空间 O(C)。

## 伪代码

```text
初始化键值表和按排名升序排列的「排名到键集合」索引
查询时若键已缓存，直接返回值
    否则从数据源取值，未找到就返回 null，保持缓存不变
    若缓存已满，找到最低排名，从对应集合任选一个旧键
        同时删除键值表和排名集合中的旧键，集合空了就删除该排名
    写入新键值，把键加入新值对应的排名集合
    返回取到的值
```

## Solution

```java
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
```
