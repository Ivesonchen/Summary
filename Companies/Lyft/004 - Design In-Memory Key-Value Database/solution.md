# Design In-Memory Key-Value Database

| Field | Value |
| --- | --- |
| Company | Lyft |
| Difficulty | HARD |
| Topics | DESIGN, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/lyft/coding-questions/67a19b2ab41c4108d8ccb3d3/practice?questionId=67a19e53b41c4108d8ccb3d4 |

## Problem

Design an in-memory key-value store that supports **nested** transactions. The store should allow basic operations like setting a key-value pair, retrieving a value by key, removing a key, and counting how many records share a particular value. On top of these, you must provide transactional operations to start a transaction (`begin`), roll back recent changes (`rollback`), and apply them permanently (`commit`).

Implement the `InMemoryKVDB` class:

- `InMemoryKVDB()`: Initializes the key-value database.
- `void set(String key, String value)`: Sets or updates the value associated with the key.
- `String get(String key)`: Returns the current value for the key if it exists; otherwise, returns `"Not Exist"`.
- `void unset(String key)`: Removes the key (and its associated value) from the database if it exists.
- `int countValues(String value)`: Retrieves the number of records assigned the specified value, including any uncommitted changes.
- `void begin()`: Starts a new transaction block.
- `string rollback()`: Restores the database state to the point when the most recent transaction block began, undoing all changes made within that transaction block.
   - Returns `true` if the operation is successful.
  - Returns `false` if there's no active transaction block.
- `void commit()`: Commits **all** open transaction blocks, permanently applying all pending changes and clearing the transaction stack.

**Example:**
> **Input:**
> ["InMemoryKVDB", "set", "begin", "get", "set", "begin", "set", "get", "rollback", "get", "begin", "set", "set", "commit", "get", "get", "countValues", "countValues", "countValues", "unset", "get"]
> [[], ["a", "1"], [], ["a"], ["a", "2"], [], ["a", "3"], ["a"], [], ["a"], [], ["a", "5"], ["b", "1"], [], ["a"], ["b"], ["1"], ["5"], ["2"], ["a"], ["a"]]
> **Output:**
> [null, null, null, "1", null, null, null, "3", true, "2", null, null, null, null, "5", "1", 1, 1, 0, null, "Not Exist"]
> **Explanation:**
> - `InMemoryKVDB db = new InMemoryKVDB();` // Initializes the database.
> - `db.set("a", "1");` // Sets key `"a"` to `"1"`.
> - `db.begin();` // Starts transaction T1. Output: `null`.
> - `db.get("a");` // Returns `"1"` because `"a"` was set to `"1"`.
> - `db.set("a", "2");` // In transaction T1, updates `"a"` to `"2"`.
> - `db.begin();` // Starts a nested transaction T2 inside T1.
> - `db.set("a", "3");` // In T2, updates `"a"` to `"3"`.
> - `db.get("a");` // Returns `"3"`, the most recent value in T2.
> - `db.rollback();` // Rollbacks T2, reverting `"a"` back to `"2"` as set in T1.
> - `db.get("a");` // Returns `"2"`, the value in T1 after rollback.
> - `db.begin();` // Starts a new transaction T3.
> - `db.set("a", "5");` // In T3, updates `"a"` to `"5"`.
> - `db.set("b", "1");` // In T3, sets key `"b"` to `"1"`.
> - `db.commit();` // Commits all open transactions (T1 and T3), making the changes permanent.
> - `db.get("a");` // Returns `"5"` (committed value for `"a"`).
> - `db.get("b");` // Returns `"1"` (committed value for `"b"`).
> - `db.countValues("1");` // Returns `1` because only key `"b"` is set to `"1"`.
> - `db.countValues("5");` // Returns `1` because only key `"a"` is set to `"5"`.
> - `db.countValues("2");` // Returns `0` because no key is set to `"2"` after the commit.
> - `db.unset("a");` // Removes key `"a"` from the database.
> - `db.get("a");` // Returns `"Not Exist"` because `"a"` has been removed.

## 推荐算法

**同步维护键值表和频次表，用双表快照栈支持嵌套事务**

读取和计数都要看到尚未提交的修改，所以直接修改当前的两张表。开始一层事务时复制两表，回滚就能一起恢复，避免键值已还原而计数仍是新值。提交针对所有层，只需丢弃快照。

按键和值长度有界计，最多同时有 n 个键、嵌套 d 层。读写、删除和计数平均时间 O(1)，begin 平均时间 O(n + 1)，rollback 常规时间 O(1)，commit 时间 O(d + 1)，总空间 O((n + 1)(d + 1))。

## 伪代码

```text
初始化空键值表、各值的出现次数表和空快照栈
set 或 unset 已有键时，先扣减旧值次数，降到零就移除该计数
    set 写入新值并增加其次数，unset 删掉键，不存在的键无需删除
get 从当前表取值，缺失返回 Not Exist，countValues 从频次表取数，缺失返回 0
begin 复制当前两张表，把这一对快照一起压栈
rollback 若栈为空就返回假，否则弹出最近的一对快照替换当前两表，返回真
commit 保留当前两张表，清空所有层的快照
```

## Solution

```java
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
```

## Signature

```java
public void set(String key, String value)
public String get(String key)
public void unset(String key)
public int countValues(String value)
public void begin()
public boolean rollback()
public void commit()
```

## Test cases

**Case 1**

```
# InMemoryKVDB
Expected: null
# set
Input:    key = "a"
Input:    value = "1"
Expected: null
# begin
Expected: null
# get
Input:    key = "a"
Expected: "1"
# set
Input:    key = "a"
Input:    value = "2"
Expected: null
# begin
Expected: null
# set
Input:    key = "a"
Input:    value = "3"
Expected: null
# get
Input:    key = "a"
Expected: "3"
# rollback
Expected: true
# get
Input:    key = "a"
Expected: "2"
# begin
Expected: null
# set
Input:    key = "a"
Input:    value = "5"
Expected: null
# set
Input:    key = "b"
Input:    value = "1"
Expected: null
# commit
Expected: null
# get
Input:    key = "a"
Expected: "5"
# get
Input:    key = "b"
Expected: "1"
# countValues
Input:    value = "1"
Expected: 1
# countValues
Input:    value = "5"
Expected: 1
# countValues
Input:    value = "2"
Expected: 0
# unset
Input:    key = "a"
Expected: null
# get
Input:    key = "a"
Expected: "Not Exist"
```

**Case 2**

```
# InMemoryKVDB
Expected: null
# rollback
Expected: false
# begin
Expected: null
# set
Input:    key = "a"
Input:    value = "1"
Expected: null
# get
Input:    key = "b"
Expected: "Not Exist"
# set
Input:    key = "c"
Input:    value = "1"
Expected: null
# countValues
Input:    value = "1"
Expected: 2
# commit
Expected: null
```

**Case 3**

```
# InMemoryKVDB
Expected: null
# set
Input:    key = "a"
Input:    value = "1"
Expected: null
# begin
Expected: null
# set
Input:    key = "b"
Input:    value = "1"
Expected: null
# begin
Expected: null
# set
Input:    key = "c"
Input:    value = "1"
Expected: null
# rollback
Expected: true
# commit
Expected: null
# countValues
Input:    value = "1"
Expected: 2
```
