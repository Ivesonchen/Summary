# Design KV Store with Rollback

| Field | Value |
| --- | --- |
| Company | Rippling |
| Difficulty | HARD |
| Topics | HASH_TABLE, DESIGN |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/rippling/coding-questions/6920d00b94b324049c3251bc/practice?questionId=6920d01494b324049c3251bd |

## Problem

You are building an in-memory key-value store that supports basic operations to `set`, `get`, and `unset` entries, similar to the data storage layer in many backend systems. The data store should allow efficient insertion, retrieval, and removal of string keys and values.

Implement the `KeyValueStore` class:

* `KeyValueStore()` Initializes a new, empty key-value store.

* `void set(String key, String value)` Associates the specified `key` with the given `value`. If the `key` already exists, its value should be overwritten with the new `value`.

* `String get(String key)` Retrieves the current value associated with `key`. If `key` does **not exist**, returns `"Not Exist"`.

* `void unset(String key)` Removes `key` and its corresponding value from the store. If the key does **not exist**, no action is taken.

**Constraints:**

* All `key` and `value` inputs are non-null strings and may include empty strings or special characters.
* The number of keys and operations is at most `$$10^5$$`.
* The string `"Not Exist"` will never be set as a value in the database.

**Example:**
>
> **Input:**
> ["KeyValueStore", "set", "get", "unset", "get"]
> [[], ["key1", "val1"], ["key1"], ["key1"], ["key1"]]
>
> **Output:**
> [null, null, "val1", null, "Not Exist"]
>
> **Explanation:**
>
> * `KeyValueStore db = new KeyValueStore();` // Returns null. The store is now empty.
> * `db.set("key1", "val1");`
> * `db.get("key1");` // Returns "val1". The value for "key1" is "val1".
> * `db.unset("key1");`
> * `db.get("key1");` // Returns "Not Exist". "key1" no longer exists in the store.

## 推荐算法

**用哈希表保存每个键当前对应的值**

虽然标题提到回滚，题干和接口只定义了写入、查询与删除，所以无需存历史版本。空字符串也可以是有效的键或值。只有查不到键时才返回约定的 Not Exist，不能把空值当成缺失。

设最多同时保存 n 个键，按定长键计，初始化时间 O(1)，写入、查询和删除的平均时间均为 O(1)，表占 O(n) 空间。

## 伪代码

```text
初始化一张空的键值表
写入时让指定键关联到新值，已有的关联直接覆盖
查询时查找这个键
    找到就返回存下的字符串，即使它为空
    没找到就返回 Not Exist
删除时去掉这个键的关联，不存在则保持原样
```

## Solution

```java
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
```

## Signature

```java
public void set(String key, String value)
public String get(String key)
public void unset(String key)
```

## Test cases

**Case 1**

```
# KeyValueStore
Expected: null
# set
Input:    key = "key1"
Input:    value = "val1"
Expected: null
# get
Input:    key = "key1"
Expected: "val1"
# unset
Input:    key = "key1"
Expected: null
# get
Input:    key = "key1"
Expected: "Not Exist"
```

**Case 2**

```
# KeyValueStore
Expected: null
# set
Input:    key = "name"
Input:    value = "John"
Expected: null
# set
Input:    key = "age"
Input:    value = "25"
Expected: null
# get
Input:    key = "name"
Expected: "John"
# get
Input:    key = "age"
Expected: "25"
# set
Input:    key = "name"
Input:    value = "Jane"
Expected: null
# get
Input:    key = "name"
Expected: "Jane"
```

**Case 3**

```
# KeyValueStore
Expected: null
# set
Input:    key = "user1"
Input:    value = "Alice"
Expected: null
# set
Input:    key = "user2"
Input:    value = "Bob"
Expected: null
# set
Input:    key = "user3"
Input:    value = "Charlie"
Expected: null
# set
Input:    key = "user4"
Input:    value = "David"
Expected: null
# set
Input:    key = "user5"
Input:    value = "Eve"
Expected: null
# set
Input:    key = "product1"
Input:    value = "Laptop"
Expected: null
# set
Input:    key = "product2"
Input:    value = "Mouse"
Expected: null
# set
Input:    key = "product3"
Input:    value = "Keyboard"
Expected: null
# get
Input:    key = "user3"
Expected: "Charlie"
# get
Input:    key = "product2"
Expected: "Mouse"
# unset
Input:    key = "user2"
Expected: null
# get
Input:    key = "user2"
Expected: "Not Exist"
# get
Input:    key = "user1"
Expected: "Alice"
# set
Input:    key = "user3"
Input:    value = "Charles"
Expected: null
# get
Input:    key = "user3"
Expected: "Charles"
```

**Case 4**

```
# KeyValueStore
Expected: null
# get
Input:    key = "nonExistent"
Expected: "Not Exist"
# unset
Input:    key = "nonExistent"
Expected: null
# get
Input:    key = "nonExistent"
Expected: "Not Exist"
```

**Case 5**

```
# KeyValueStore
Expected: null
# set
Input:    key = ""
Input:    value = "emptyKey"
Expected: null
# get
Input:    key = ""
Expected: "emptyKey"
# set
Input:    key = "key with spaces"
Input:    value = "value"
Expected: null
# get
Input:    key = "key with spaces"
Expected: "value"
# set
Input:    key = "special@#$"
Input:    value = "special_value"
Expected: null
# get
Input:    key = "special@#$"
Expected: "special_value"
# unset
Input:    key = ""
Expected: null
# get
Input:    key = ""
Expected: "Not Exist"
```
