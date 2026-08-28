# Weighted Cache

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/68d302ecd490dee995152f5a/practice?questionId=68d30311d490dee995152f5b |

## Problem

You are asked to design a **weighted cache** that stores key-value pairs with an associated positive integer weight. The cache has a maximum capacity defined by `maxTotalWeight`. The cache should only keep items such that the sum of their weights does not exceed `maxTotalWeight`. 

If inserting or updating an item causes the total weight to exceed this limit:
- The cache should evict items with the **largest weight first**.
- If multiple items have the **same weight**, you may evict any of them.

Implement the `WeightedCache` class:

- `WeightedCache(int maxTotalWeight)` Initialize the cache with a maximum total weight.

- `String get(String key)` Return the value associated with `key` if it exists in the cache. Return `""` if the key does not exist.

- `void put(String key, String value, int weight)` Insert the key with the given `value` and `weight`. If the key already exists, update its weight and value.
    - If the weight exceeds `maxTotalWeight`, this operation should be ignored. 
    - Ensure that the total weight of the cache does not exceed `maxTotalWeight` after insertion or update by evicting items with the highest weights.

**Constraints:**

- 1 ≤ `maxTotalWeight` ≤ 10<sup>9</sup>
- Each `weight` is a positive integer.
- Keys and values are non-empty strings consisting of printable ASCII characters.
- The number of operations (`put` + `get`) will not exceed 10<sup>5</sup>.

**Example:**
> **Input:**
> ["WeightedCache", "put", "put", "put", "get", "get", "get", "put", "get", "get"]
> [[10], ["a", "apple", 3], ["b", "banana", 5], ["c", "cherry", 4], ["a"], ["b"], ["c"], ["a", "apple", 7], ["a"], ["c"]]
>
> **Output:**
> [null, null, null, null, "apple", "", "cherry", null, "apple", ""]
>
> **Explanation:**
>
> * `WeightedCache cache = new WeightedCache(10);` 
> * `cache.put("a", "apple", 3);` // total weight = 3.
> * `cache.put("b", "banana", 5);` // total weight = 8.
> * `cache.put("c", "cherry", 4);` // total weight would be 12 -> evict "b" (weight 5), keep "a" and "c".
> * `cache.get("a");` // Returns "apple".
> * `cache.get("b");` // Returns "" (evicted).
> * `cache.get("c");` // Returns "cherry".
> * `cache.put("a", "apple", 7);` // update weight of "a" to 7, total = 11 -> evict "c" (weight 4), keep only "a".
> * `cache.get("a");` // Returns "apple".
> * `cache.get("c");` // Returns "" (evicted).

## Signature

```java
public String get(String key)
public void put(String key, String value, int weight)
```

## Test cases

**Case 1**

```
# WeightedCache
Input:    arg0 = 10
Expected: null
# put
Input:    key = "a"
Input:    value = "apple"
Input:    weight = 3
Expected: null
# put
Input:    key = "b"
Input:    value = "banana"
Input:    weight = 5
Expected: null
# put
Input:    key = "c"
Input:    value = "cherry"
Input:    weight = 4
Expected: null
# get
Input:    key = "a"
Expected: "apple"
# get
Input:    key = "b"
Expected: ""
# get
Input:    key = "c"
Expected: "cherry"
# put
Input:    key = "a"
Input:    value = "apple"
Input:    weight = 7
Expected: null
# get
Input:    key = "a"
Expected: ""
# get
Input:    key = "c"
Expected: "cherry"
```

**Case 2**

```
# WeightedCache
Input:    arg0 = 10
Expected: null
# put
Input:    key = "a"
Input:    value = "apple"
Input:    weight = 3
Expected: null
# get
Input:    key = "a"
Expected: "apple"
# get
Input:    key = "b"
Expected: ""
```

**Case 3**

```
# WeightedCache
Input:    arg0 = 8
Expected: null
# put
Input:    key = "a"
Input:    value = "apple"
Input:    weight = 3
Expected: null
# put
Input:    key = "b"
Input:    value = "banana"
Input:    weight = 4
Expected: null
# put
Input:    key = "c"
Input:    value = "cherry"
Input:    weight = 6
Expected: null
# get
Input:    key = "a"
Expected: "apple"
# get
Input:    key = "b"
Expected: "banana"
# get
Input:    key = "c"
Expected: ""
```

**Case 4**

```
# WeightedCache
Input:    arg0 = 5
Expected: null
# put
Input:    key = "a"
Input:    value = "apple"
Input:    weight = 3
Expected: null
# put
Input:    key = "b"
Input:    value = "banana"
Input:    weight = 4
Expected: null
# get
Input:    key = "a"
Expected: "apple"
# get
Input:    key = "b"
Expected: ""
```

**Case 5**

```
# WeightedCache
Input:    arg0 = 5
Expected: null
# put
Input:    key = "a"
Input:    value = "apple"
Input:    weight = 10
Expected: null
# get
Input:    key = "a"
Expected: ""
```

**Case 6**

```
# WeightedCache
Input:    arg0 = 6
Expected: null
# put
Input:    key = "a"
Input:    value = "apple"
Input:    weight = 2
Expected: null
# put
Input:    key = "a"
Input:    value = "apple"
Input:    weight = 3
Expected: null
# put
Input:    key = "a"
Input:    value = "apple"
Input:    weight = 5
Expected: null
# get
Input:    key = "a"
Expected: "apple"
# get
Input:    key = "b"
Expected: ""
# put
Input:    key = "a"
Input:    value = "apple"
Input:    weight = 10
Expected: null
# get
Input:    key = "apple"
Expected: ""
```

**Case 7**

```
# WeightedCache
Input:    arg0 = 10
Expected: null
# put
Input:    key = "key1"
Input:    value = "value1"
Input:    weight = 6
Expected: null
# get
Input:    key = "key1"
Expected: "value1"
# put
Input:    key = "key1"
Input:    value = "value1-updated"
Input:    weight = 5
Expected: null
# get
Input:    key = "key1"
Expected: "value1-updated"
# put
Input:    key = "key2"
Input:    value = "value2"
Input:    weight = 10
Expected: null
# get
Input:    key = "key2"
Expected: ""
# put
Input:    key = "key1"
Input:    value = "value1-updated2"
Input:    weight = 10
Expected: null
# put
Input:    key = "key1"
Input:    value = "value1-updated3"
Input:    weight = 12
Expected: null
# get
Input:    key = "key1"
Expected: "value1-updated2"
```
