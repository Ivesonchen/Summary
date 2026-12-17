# Design A Temporal Key-Value Store

| Field | Value |
| --- | --- |
| Company | Perplexity |
| Difficulty | MEDIUM |
| Topics | DESIGN, HASH_TABLE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/perplexity/coding-questions/69d3f7f779bf03c0074bce15/practice?questionId=69d3f7fd79bf03c0074bce16 |

## Problem

Design and implement a **Temporal Key-Value Store** that maintains multiple values for the same key at different timestamps and allows querying the value at specific points in time. This problem requires implementing basic operations: initialization, get, set, and remove. The implementation must be efficient enough to handle high-throughput workloads with a focus on performance optimization.

Implement the `TemporalKVStore` class:

- `TemporalKVStore()` Initializes an empty temporal key-value store.

- `String get(String key, int timestamp)` Retrieves the value associated with `key` at the specified `timestamp`. Returns the most recent value set at or before the given timestamp, unless a deletion event occurred between the set and the query timestamp. If no value exists or the key is removed at the query timestamp, returns `""`.

- `void set(String key, String value, int timestamp)` Associates the `value` with `key` at the specified `timestamp`. This creates a timestamped historical event in the key's timeline.
  - For the same key, all mutation operations (`set` and `remove`) must have strictly increasing timestamps in the order they are called. For example, if you call `set(key, v1, 100)`, the next mutation must use a timestamp greater than `100`.
  - The `set` operation is always valid as long as the timestamp monotonicity constraint is satisfied, even if the key was previously removed.

- `void remove(String key, int timestamp)` Records a deletion event for `key` at the specified `timestamp`. This creates a deletion marker that represents the key being absent from that timestamp onward until a later `set` occurs, causing queries at or after this timestamp to return `null`. Historical queries before this timestamp remain unaffected. The `remove` operation is always valid, even if the key has never been set or is already removed.

**Constraints:**
- 1 ≤ `key.length` ≤ 100
- 1 ≤ `value.length` ≤ 1000
- 1 ≤ `timestamp` ≤ 10<sup>9</sup>
- All method calls satisfy the timestamp monotonicity constraint
- Keys and values consist of alphanumeric characters and spaces
- The store should handle up to 500,000 operations efficiently

**Example**

> **Input:**
> ["TemporalKVStore", "set", "set", "set", "get", "get", "get", "get", "remove", "get", "get", "get", "get", "set", "get", "get"]
> [[], ["config", "v1", 100], ["config", "v2", 200], ["config", "v3", 300], ["config", 150], ["config", 200], ["config", 350], ["config", 50], ["config", 350], ["config", 200], ["config", 300], ["config", 350], ["config", 400], ["config", "v4", 450], ["config", 400], ["config", 450]]
>
> **Output:**
> [null, null, null, null, "v1", "v2", "v3", "", null, "v2", "v3", "", "", null, "", "v4"]
>
> **Explanation:**
> - `TemporalKVStore store = new TemporalKVStore();`
> - `store.set("config", "v1", 100);`
> - `store.set("config", "v2", 200);`
> - `store.set("config", "v3", 300);`
> - `store.get("config", 150);` // Returns "v1". At timestamp 150, the most recent value is "v1" set at timestamp 100.
> - `store.get("config", 200);` // Returns "v2". At timestamp 200, the value is "v2" set at that timestamp.
> - `store.get("config", 350);` // Returns "v3". At timestamp 350, the most recent value is "v3" set at timestamp 300.
> - `store.get("config", 50);` // Returns "". No value has been set before timestamp 50.
> - `store.remove("config", 350);` // Creates a deletion marker at timestamp 350.
> - `store.get("config", 200);` // Returns "v2". Query at timestamp 200 occurs before the remove event at 350, so the historical value is visible.
> - `store.get("config", 300);` // Returns "v3". Query at timestamp 300 occurs before the remove event at 350, so the historical value is visible.
> - `store.get("config", 350);` // Returns "".
> - `store.get("config", 400);` // Returns "".
> - `store.set("config", "v4", 450);`
> - `store.get("config", 400);` // Returns "". Timestamp 400 is still in the removed state because it is after the remove at 350 but before the new set at 450.
> - `store.get("config", 450);` // Returns "v4". New value set at timestamp 450 is now visible.

## 推荐算法

**为每个键保留有序事件表，查询不晚于目标时刻的最后一条**

删除本身也是事件，不能抹去旧值。最近的事件若是删除，就不能再往前找旧值。之后的新写入又能使键恢复可见。题面提到 null，但这里按 get 的约定和示例返回空串。

设某键有 h 条历史事件，全部事件数为 H。键长有界，哈希定位平均 O(1)，读、写、删各需 O(log(h+2)) 时间，总空间 O(H)。

## 伪代码

```text
初始化从键到有序时间表的空索引
写入时，若该键还没有时间表，先建表，再按给定时间记录值
删除时也按需建表，在删除时刻写入特殊标记，保留此前的所有事件
查询键在时刻 t 的值时
    若没有该键的时间表，返回空串
    找到时间不大于 t 的最后一条事件
    若没找到，或该事件为删除标记，返回空串；否则返回事件中的值
```

## Solution

```java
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
```

## Signature

```java
public String get(String key, int timestamp)
public void set(String key, String value, int timestamp)
public void remove(String key, int timestamp)
```

## Test cases

**Case 1**

```
# TemporalKVStore
Expected: null
# set
Input:    key = "config"
Input:    value = "v1"
Input:    timestamp = 100
Expected: null
# set
Input:    key = "config"
Input:    value = "v2"
Input:    timestamp = 200
Expected: null
# set
Input:    key = "config"
Input:    value = "v3"
Input:    timestamp = 300
Expected: null
# get
Input:    key = "config"
Input:    timestamp = 150
Expected: "v1"
# get
Input:    key = "config"
Input:    timestamp = 200
Expected: "v2"
# get
Input:    key = "config"
Input:    timestamp = 350
Expected: "v3"
# get
Input:    key = "config"
Input:    timestamp = 50
Expected: ""
# remove
Input:    key = "config"
Input:    timestamp = 350
Expected: null
# get
Input:    key = "config"
Input:    timestamp = 200
Expected: "v2"
# get
Input:    key = "config"
Input:    timestamp = 300
Expected: "v3"
# get
Input:    key = "config"
Input:    timestamp = 350
Expected: ""
# get
Input:    key = "config"
Input:    timestamp = 400
Expected: ""
# set
Input:    key = "config"
Input:    value = "v4"
Input:    timestamp = 450
Expected: null
# get
Input:    key = "config"
Input:    timestamp = 400
Expected: ""
# get
Input:    key = "config"
Input:    timestamp = 450
Expected: "v4"
```

**Case 2**

```
# TemporalKVStore
Expected: null
# remove
Input:    key = "ghost"
Input:    timestamp = 100
Expected: null
# get
Input:    key = "ghost"
Input:    timestamp = 50
Expected: ""
# get
Input:    key = "ghost"
Input:    timestamp = 100
Expected: ""
# get
Input:    key = "ghost"
Input:    timestamp = 200
Expected: ""
# set
Input:    key = "ghost"
Input:    value = "appeared"
Input:    timestamp = 200
Expected: null
# get
Input:    key = "ghost"
Input:    timestamp = 150
Expected: ""
# get
Input:    key = "ghost"
Input:    timestamp = 200
Expected: "appeared"
```

**Case 3**

```
# TemporalKVStore
Expected: null
# set
Input:    key = "a"
Input:    value = "a1"
Input:    timestamp = 100
Expected: null
# set
Input:    key = "b"
Input:    value = "b1"
Input:    timestamp = 150
Expected: null
# remove
Input:    key = "a"
Input:    timestamp = 200
Expected: null
# set
Input:    key = "a"
Input:    value = "a2"
Input:    timestamp = 300
Expected: null
# remove
Input:    key = "b"
Input:    timestamp = 250
Expected: null
# get
Input:    key = "a"
Input:    timestamp = 100
Expected: "a1"
# get
Input:    key = "a"
Input:    timestamp = 200
Expected: ""
# get
Input:    key = "a"
Input:    timestamp = 300
Expected: "a2"
# get
Input:    key = "b"
Input:    timestamp = 150
Expected: "b1"
# get
Input:    key = "b"
Input:    timestamp = 250
Expected: ""
# get
Input:    key = "b"
Input:    timestamp = 300
Expected: ""
```

**Case 4**

```
# TemporalKVStore
Expected: null
# set
Input:    key = "k"
Input:    value = "a"
Input:    timestamp = 100
Expected: null
# remove
Input:    key = "k"
Input:    timestamp = 200
Expected: null
# set
Input:    key = "k"
Input:    value = "b"
Input:    timestamp = 300
Expected: null
# get
Input:    key = "k"
Input:    timestamp = 99
Expected: ""
# get
Input:    key = "k"
Input:    timestamp = 100
Expected: "a"
# get
Input:    key = "k"
Input:    timestamp = 199
Expected: "a"
# get
Input:    key = "k"
Input:    timestamp = 200
Expected: ""
# get
Input:    key = "k"
Input:    timestamp = 299
Expected: ""
# get
Input:    key = "k"
Input:    timestamp = 300
Expected: "b"
```

**Case 5**

```
# TemporalKVStore
Expected: null
# set
Input:    key = "x"
Input:    value = "val"
Input:    timestamp = 100
Expected: null
# remove
Input:    key = "x"
Input:    timestamp = 200
Expected: null
# remove
Input:    key = "x"
Input:    timestamp = 300
Expected: null
# set
Input:    key = "x"
Input:    value = "revived"
Input:    timestamp = 400
Expected: null
# remove
Input:    key = "x"
Input:    timestamp = 500
Expected: null
# set
Input:    key = "x"
Input:    value = "final"
Input:    timestamp = 600
Expected: null
# get
Input:    key = "x"
Input:    timestamp = 100
Expected: "val"
# get
Input:    key = "x"
Input:    timestamp = 200
Expected: ""
# get
Input:    key = "x"
Input:    timestamp = 300
Expected: ""
# get
Input:    key = "x"
Input:    timestamp = 399
Expected: ""
# get
Input:    key = "x"
Input:    timestamp = 400
Expected: "revived"
# get
Input:    key = "x"
Input:    timestamp = 500
Expected: ""
# get
Input:    key = "x"
Input:    timestamp = 600
Expected: "final"
```
