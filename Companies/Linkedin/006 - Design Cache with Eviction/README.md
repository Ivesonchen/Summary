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
