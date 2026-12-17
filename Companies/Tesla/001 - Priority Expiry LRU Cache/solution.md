# Priority Expiry LRU Cache

| Field | Value |
| --- | --- |
| Company | Tesla |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/tesla/coding-questions/699f70716e73e4abccc9b537/practice?questionId=699f70796e73e4abccc9b539 |

## Problem

Design and implement a cache system named `PriorityExpiryLRUCache` that supports storing key-value pairs with additional metadata, including **priority** and **expiration time**. The cache has a fixed maximum capacity. When the cache is full, it must remove items according to a strict hierarchy of eviction rules involving expiry, priority, and recency of access.

Each cached item internally maintains:
- `value`
- `priority`
- `expiryTime`
- `lastAccessedTime`

The `lastAccessedTime` is updated whenever the item is:
- inserted
- updated
- successfully retrieved using `get`

Implement the `PriorityExpiryLRUCache` class:

- `PriorityExpiryLRUCache(int capacity)`
  Initializes the cache with a fixed maximum `capacity`.

- `void set(String key, String value, int priority, int expiryTime, int currentTime)`
  Adds a new item or updates an existing item.
  - If the `key` already exists, update its `value`, `priority`, `expiryTime`.
  - If the `key` does not exist and the cache is at **full capacity**, the cache must first evict one item according to the eviction rules before inserting the new item.
  - After insertion or update, set the item's `lastAccessedTime` to `currentTime`.

- `String get(String key, int currentTime)`
  Retrieves the value associated with the `key`.
  - If the `key` does not exist, return `""`.
  - If the item is **expired** (`expiryTime` ≤ `currentTime`), remove it from the cache and return `""`.
  - Otherwise, set the item's `lastAccessedTime` to `currentTime` and return the value.

- `String evictItem(int currentTime)`
  Removes **one** item from the cache based on the following hierarchical rules and returns the removed `key`. If the cache is empty, return `""`.
  1. **Expiry First**: If any items are expired (`expiryTime` ≤ `currentTime`), evict an expired item (preferably the one with the **earliest** expiry time).
  2. **Priority Second**: If no items are expired, evict the item with the **lowest** `priority` value.
  3. **LRU Tie-breaker**: If multiple items share the same lowest priority, evict the item with the **smallest** `lastAccessedTime` (Least Recently Used).

**Constraints:**
- 1 ≤ `capacity`, `priority` ≤ 10<sup>4</sup>
- 0 ≤ `expiryTime`, `currentTime` ≤ 10<sup>5</sup>
- The number of method calls will not exceed 10<sup>5</sup>.

**Example:**
> **Input:**
> ["PriorityExpiryLRUCache","set","set","set","evictItem","get","set","evictItem","set","evictItem","get","get","set","get","set","set","set","get"]
[[3],["A","valueA",10,100,10],["B","valueB",5,150,20],["C","valueC",5,200,30],[110],["B",120],["D","valueD",3,300,130],[135],["E","valueE",5,250,140],[145],["Z",145],["B",150],["E","newE",8,400,160],["E",165],["F","valueF",2,500,170],["G","valueG",7,500,175],["H","valueH",6,500,180],["H",185]]
>
> **Output:**
> [null,null,null,null,"A","valueB",null,"D",null,"C","","",null,"newE",null,null,null,"valueH"]
>
> **Explanation:**
> - `PriorityExpiryLRUCache cache = new PriorityExpiryLRUCache(3);`
> - `cache.set("A","valueA",10,100,10);` // Insert A: priority 10, expiry 100.
> - `cache.set("B","valueB",5,150,20);`  // Insert B: priority 5,  expiry 150.
> - `cache.set("C","valueC",5,200,30);`  // Insert C: priority 5,  expiry 200.
> - `cache.evictItem(110);`              // Returns "A". At time 110, A is expired (100 <= 110), so expired items are evicted first.
> - `cache.get("B",120);`                // Returns "valueB". A successful get refreshes B's lastAccessedTime to 120.
> - `cache.set("D","valueD",3,300,130);` // Insert D: priority 3, expiry 300.
> - `cache.evictItem(135);`              // Returns "D". No expired items at time 135, so evict the lowest-priority item (D has priority 3).
> - `cache.set("E","valueE",5,250,140);` // Insert E: priority 5, expiry 250.
> - `cache.evictItem(145);`              // Returns "C". Lowest priority is 5 (B, C, E). Tie-break by LRU: C has the smallest lastAccessedTime.
> - `cache.get("Z",145);`                // Returns "" (key does not exist).
> - `cache.get("B",150);`                // Returns "" and removes B because it is expired at the boundary (150 <= 150).
> - `cache.set("E","newE",8,400,160);`   // Update E's value/priority/expiry and refresh lastAccessedTime to 160.
> - `cache.get("E",165);`                // Returns "newE".
> - `cache.set("F","valueF",2,500,170);` // Insert F: priority 2, expiry 500.
> - `cache.set("G","valueG",7,500,175);` // Insert G: priority 7, expiry 500.
> - `cache.set("H","valueH",6,500,180);` // Cache is full, so auto-evict one item before inserting H. No expired items, so evict the lowest-priority item (F).
> - `cache.get("H",185);`                // Returns "valueH".

## 推荐算法

**用同键哈希表记录元数据，淘汰时按层级扫描**

过期优先于优先级，最近访问时间只在最低优先级内打破平局。用键关联值、优先级、到期时刻和最近访问时刻，读写只改一个键。淘汰时再扫描，避免访问后维护额外的排序结构。

容量为 c。读取、更新、未满时插入、查大小和查键平均时间 O(1)，主动淘汰和满时插入平均时间 O(c)，空间 O(c)。

## 伪代码

```text
初始化容量及四张按键索引的空表，删除时同步清除四份记录
读取键时，缺失就返回空串
    到期时刻不晚于当前时刻则删除并返回空串，否则刷新访问时刻并返回值
写入时，只有新增键且已满才先淘汰一项
    写入或覆盖值、优先级和到期时刻，把访问时刻设为当前时刻
淘汰时，若缓存为空则返回空串
    先从已过期项中选到期最早者
    若无人过期，找出最小优先级，再从该级中选访问时刻最早者
    删除选中项并返回其键
查询大小或是否含键时直接查看值表，不触发清理或刷新
```

## Solution

```java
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
```

## Signature

```java
public String get(String key, int currentTime)
public void set(String key, String value, int priority, int expiryTime, int currentTime)
public String evictItem(int currentTime)
```

## Test cases

**Case 1**

```
# PriorityExpiryLRUCache
Input:    arg0 = 3
Expected: null
# set
Input:    key = "A"
Input:    value = "valueA"
Input:    priority = 10
Input:    expiryTime = 100
Input:    currentTime = 10
Expected: null
# set
Input:    key = "B"
Input:    value = "valueB"
Input:    priority = 5
Input:    expiryTime = 150
Input:    currentTime = 20
Expected: null
# set
Input:    key = "C"
Input:    value = "valueC"
Input:    priority = 5
Input:    expiryTime = 200
Input:    currentTime = 30
Expected: null
# evictItem
Input:    currentTime = 110
Expected: "A"
# get
Input:    key = "B"
Input:    currentTime = 120
Expected: "valueB"
# set
Input:    key = "D"
Input:    value = "valueD"
Input:    priority = 3
Input:    expiryTime = 300
Input:    currentTime = 130
Expected: null
# evictItem
Input:    currentTime = 135
Expected: "D"
# set
Input:    key = "E"
Input:    value = "valueE"
Input:    priority = 5
Input:    expiryTime = 250
Input:    currentTime = 140
Expected: null
# evictItem
Input:    currentTime = 145
Expected: "C"
# get
Input:    key = "Z"
Input:    currentTime = 145
Expected: ""
# get
Input:    key = "B"
Input:    currentTime = 150
Expected: ""
# set
Input:    key = "E"
Input:    value = "newE"
Input:    priority = 8
Input:    expiryTime = 400
Input:    currentTime = 160
Expected: null
# get
Input:    key = "E"
Input:    currentTime = 165
Expected: "newE"
# set
Input:    key = "F"
Input:    value = "valueF"
Input:    priority = 2
Input:    expiryTime = 500
Input:    currentTime = 170
Expected: null
# set
Input:    key = "G"
Input:    value = "valueG"
Input:    priority = 7
Input:    expiryTime = 500
Input:    currentTime = 175
Expected: null
# set
Input:    key = "H"
Input:    value = "valueH"
Input:    priority = 6
Input:    expiryTime = 500
Input:    currentTime = 180
Expected: null
# get
Input:    key = "H"
Input:    currentTime = 185
Expected: "valueH"
```

**Case 2**

```
# PriorityExpiryLRUCache
Input:    arg0 = 3
Expected: null
# get
Input:    key = "X"
Input:    currentTime = 0
Expected: ""
# set
Input:    key = "A"
Input:    value = "v1"
Input:    priority = 5
Input:    expiryTime = 100
Input:    currentTime = 10
Expected: null
# set
Input:    key = "B"
Input:    value = "v2"
Input:    priority = 5
Input:    expiryTime = 100
Input:    currentTime = 20
Expected: null
# get
Input:    key = "C"
Input:    currentTime = 30
Expected: ""
# get
Input:    key = "A"
Input:    currentTime = 50
Expected: "v1"
# get
Input:    key = "B"
Input:    currentTime = 99
Expected: "v2"
# get
Input:    key = "A"
Input:    currentTime = 100
Expected: ""
# evictItem
Input:    currentTime = 3
Expected: "B"
# evictItem
Input:    currentTime = 0
Expected: ""
# set
Input:    key = "K"
Input:    value = "vk"
Input:    priority = 1
Input:    expiryTime = 100
Input:    currentTime = 10
Expected: null
# get
Input:    key = "K"
Input:    currentTime = 100
Expected: ""
# get
Input:    key = "K"
Input:    currentTime = 101
Expected: ""
```

**Case 3**

```
# PriorityExpiryLRUCache
Input:    arg0 = 2
Expected: null
# set
Input:    key = "A"
Input:    value = "v1"
Input:    priority = 3
Input:    expiryTime = 100
Input:    currentTime = 10
Expected: null
# set
Input:    key = "B"
Input:    value = "v2"
Input:    priority = 5
Input:    expiryTime = 200
Input:    currentTime = 20
Expected: null
# set
Input:    key = "A"
Input:    value = "v1_new"
Input:    priority = 8
Input:    expiryTime = 300
Input:    currentTime = 30
Expected: null
# get
Input:    key = "A"
Input:    currentTime = 35
Expected: "v1_new"
# evictItem
Input:    currentTime = 40
Expected: "B"
```

**Case 4**

```
# PriorityExpiryLRUCache
Input:    arg0 = 4
Expected: null
# set
Input:    key = "A"
Input:    value = "v1"
Input:    priority = 100
Input:    expiryTime = 50
Input:    currentTime = 10
Expected: null
# set
Input:    key = "B"
Input:    value = "v2"
Input:    priority = 1
Input:    expiryTime = 80
Input:    currentTime = 20
Expected: null
# set
Input:    key = "C"
Input:    value = "v3"
Input:    priority = 50
Input:    expiryTime = 60
Input:    currentTime = 30
Expected: null
# set
Input:    key = "D"
Input:    value = "v4"
Input:    priority = 10
Input:    expiryTime = 200
Input:    currentTime = 40
Expected: null
# evictItem
Input:    currentTime = 90
Expected: "A"
# evictItem
Input:    currentTime = 90
Expected: "C"
# evictItem
Input:    currentTime = 90
Expected: "B"
# evictItem
Input:    currentTime = 90
Expected: "D"
```

**Case 5**

```
# PriorityExpiryLRUCache
Input:    arg0 = 4
Expected: null
# set
Input:    key = "A"
Input:    value = "v1"
Input:    priority = 10
Input:    expiryTime = 500
Input:    currentTime = 10
Expected: null
# set
Input:    key = "B"
Input:    value = "v2"
Input:    priority = 3
Input:    expiryTime = 500
Input:    currentTime = 20
Expected: null
# set
Input:    key = "C"
Input:    value = "v3"
Input:    priority = 7
Input:    expiryTime = 500
Input:    currentTime = 30
Expected: null
# set
Input:    key = "D"
Input:    value = "v4"
Input:    priority = 5
Input:    expiryTime = 500
Input:    currentTime = 40
Expected: null
# evictItem
Input:    currentTime = 50
Expected: "B"
# evictItem
Input:    currentTime = 50
Expected: "D"
```

**Case 6**

```
# PriorityExpiryLRUCache
Input:    arg0 = 4
Expected: null
# set
Input:    key = "A"
Input:    value = "v1"
Input:    priority = 5
Input:    expiryTime = 500
Input:    currentTime = 10
Expected: null
# set
Input:    key = "B"
Input:    value = "v2"
Input:    priority = 5
Input:    expiryTime = 500
Input:    currentTime = 20
Expected: null
# set
Input:    key = "C"
Input:    value = "v3"
Input:    priority = 5
Input:    expiryTime = 500
Input:    currentTime = 30
Expected: null
# set
Input:    key = "D"
Input:    value = "v4"
Input:    priority = 10
Input:    expiryTime = 500
Input:    currentTime = 5
Expected: null
# evictItem
Input:    currentTime = 50
Expected: "A"
# evictItem
Input:    currentTime = 50
Expected: "B"
```

**Case 7**

```
# PriorityExpiryLRUCache
Input:    arg0 = 3
Expected: null
# set
Input:    key = "A"
Input:    value = "v1"
Input:    priority = 5
Input:    expiryTime = 500
Input:    currentTime = 10
Expected: null
# set
Input:    key = "B"
Input:    value = "v2"
Input:    priority = 5
Input:    expiryTime = 500
Input:    currentTime = 20
Expected: null
# set
Input:    key = "C"
Input:    value = "v3"
Input:    priority = 5
Input:    expiryTime = 500
Input:    currentTime = 30
Expected: null
# get
Input:    key = "A"
Input:    currentTime = 100
Expected: "v1"
# evictItem
Input:    currentTime = 100
Expected: "B"
# get
Input:    key = "C"
Input:    currentTime = 110
Expected: "v3"
# evictItem
Input:    currentTime = 110
Expected: "A"
```

**Case 8**

```
# PriorityExpiryLRUCache
Input:    arg0 = 2
Expected: null
# set
Input:    key = "A"
Input:    value = "v1"
Input:    priority = 5
Input:    expiryTime = 100
Input:    currentTime = 10
Expected: null
# set
Input:    key = "B"
Input:    value = "v2"
Input:    priority = 10
Input:    expiryTime = 200
Input:    currentTime = 20
Expected: null
# set
Input:    key = "C"
Input:    value = "v3"
Input:    priority = 3
Input:    expiryTime = 300
Input:    currentTime = 110
Expected: null
# get
Input:    key = "A"
Input:    currentTime = 111
Expected: ""
# get
Input:    key = "C"
Input:    currentTime = 115
Expected: "v3"
# get
Input:    key = "B"
Input:    currentTime = 115
Expected: "v2"
# set
Input:    key = "D"
Input:    value = "v4"
Input:    priority = 8
Input:    expiryTime = 400
Input:    currentTime = 120
Expected: null
# get
Input:    key = "C"
Input:    currentTime = 121
Expected: ""
# get
Input:    key = "D"
Input:    currentTime = 125
Expected: "v4"
```

**Case 9**

```
# PriorityExpiryLRUCache
Input:    arg0 = 1
Expected: null
# evictItem
Input:    currentTime = 0
Expected: ""
# set
Input:    key = "A"
Input:    value = "v1"
Input:    priority = 5
Input:    expiryTime = 200
Input:    currentTime = 10
Expected: null
# get
Input:    key = "A"
Input:    currentTime = 15
Expected: "v1"
# set
Input:    key = "B"
Input:    value = "v2"
Input:    priority = 3
Input:    expiryTime = 300
Input:    currentTime = 20
Expected: null
# get
Input:    key = "A"
Input:    currentTime = 21
Expected: ""
# get
Input:    key = "B"
Input:    currentTime = 25
Expected: "v2"
# evictItem
Input:    currentTime = 0
Expected: "B"
# evictItem
Input:    currentTime = 0
Expected: ""
# set
Input:    key = "X"
Input:    value = "vx"
Input:    priority = 5
Input:    expiryTime = 50
Input:    currentTime = 10
Expected: null
# get
Input:    key = "X"
Input:    currentTime = 49
Expected: "vx"
# evictItem
Input:    currentTime = 50
Expected: "X"
```
