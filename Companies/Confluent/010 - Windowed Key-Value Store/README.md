# Windowed Key-Value Store

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, LINKED_LIST |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/67775e328df5ec401f786db1/practice?questionId=6778936c775a4a31045ead0e |

## Problem

*(This question is a variation of LeetCode [146. LRU Cache](https://leetcode.com/problems/lru-cache/description/). If you're not familiar with it, it's recommended to complete that problem first.)*

Implement a data structure that processes a series of incoming key-value pairs with a timestamp, and allows querying pairs within a specified time window. Assume the minimal time unit for all operations is one minute. 

Implement the `WindowedKeyValueStore` class:
- `WindowedKeyValueStore(int capacity, int windowSize)`: Initialize the cache with positive size `capacity` and `windowSize`.
- `void put(int key, int val, int time)`: Update the **time** and **value** of the key if the key exists. Otherwise, add the key-value pair to the cache. If the number of keys exceeds the capacity from this operation, **evict** the least recently used key.
- `int get(int key, int time)`: Retrieves the value associated with the key and updates the **time** if it exists within the past `windowSize` minutes from the given time. If the key does not exist within the window, return **-1**.
- `void remove(int key)`: Removes the pair associated with the given key.
- `double getAverage(int time)`: Returns the average value of all pairs within the past `windowSize` minutes from the given time.

**Constraints:**
- All timestamps are given in minutes and are non-decreasing.
- The number of pairs stored will not exceed the library's capacity.
- Keys are unique identifiers for pairs.

**Example 1:**
> **Input:**
> ["WindowedKeyValueStore", "put", "put", "put", "put", "getAverage", "remove", "get", "getAverage", "put", "getAverage"]
> [[3, 5], [1, 1, 1], [2, 2, 2], [3, 3, 3], [4, 4, 4], [5], [3], [1, 7], [7], [8, 8, 8], [10]]  
> **Output:**
> [null, null, null, null, null, 3.0, null, -1, 3.0, null, 8.0]  
> **Explanation:** 
> - `WindowedKeyValueStore store = new WindowedKeyValueStore(3, 5);`  // Initializes a key-value store with a capacity of 3 and a window size of  5 minutes.
> - `store.put(1, 1, 1);`   // Cache is {1=1 (time 1)}.
> - `store.put(2, 2, 2);`  // Cache is {1=1 (time 1), 2=2 (time 2)}.
> - `store.put(3, 3, 3);`  // Cache is {1=1 (time 1), 2=2 (time 2), 3=3 (time 3)}.
> - `store.put(4, 4, 4);`  // Capacity is exceeded, the oldest key `1` is evicted. Cache now is {2=2 (time 2), 3=3 (time 3), 4=4 (time 4)}.
> - `store.getAverage(5);`  // Return `3.0`. Calculate the average of values in the past 5 minutes at time 5. Valid values are [2, 3, 4]
> - `store.remove(3);`  // Cache is {2=2 (time 2), 4=4 (time 4)}.
> - `store.get(1, 7)` // Return `-1`.
> - `store.getAverage(7);`  // Return `3.0`. Calculates the average of values in the past 5 minutes at time 7. Valid values are [2, 4]
> - `store.put(8, 8, 8);`  // Cache is {4=4 (time 4), 8=8 (time 8)}. Note that you can assume pair {2=2 (time 2)} is evicted since it's beyond the time window.
> - `store.getAverage(10);`  // Return `8.0`. Calculates the average of values in the past 5 minutes at time 10. Valid values are [8]. 
>

## Signature

```java
public int get(int key, int time)
public void put(int key, int value, int time)
public void remove(int key)
public double getAverage(int time)
```

## Test cases

**Case 1**

```
# WindowedKeyValueStore
Input:    arg0 = 3
Input:    arg1 = 5
Expected: null
# put
Input:    key = 1
Input:    value = 1
Input:    time = 1
Expected: null
# put
Input:    key = 2
Input:    value = 2
Input:    time = 2
Expected: null
# put
Input:    key = 3
Input:    value = 3
Input:    time = 3
Expected: null
# put
Input:    key = 4
Input:    value = 4
Input:    time = 4
Expected: null
# getAverage
Input:    time = 5
Expected: 3
# remove
Input:    key = 3
Expected: null
# get
Input:    key = 1
Input:    time = 7
Expected: -1
# getAverage
Input:    time = 7
Expected: 3
# put
Input:    key = 8
Input:    value = 8
Input:    time = 8
Expected: null
# getAverage
Input:    time = 10
Expected: 8
```

**Case 2**

```
# WindowedKeyValueStore
Input:    arg0 = 3
Input:    arg1 = 10
Expected: null
# put
Input:    key = 1
Input:    value = 1
Input:    time = 1
Expected: null
# put
Input:    key = 2
Input:    value = 2
Input:    time = 2
Expected: null
# put
Input:    key = 5
Input:    value = 5
Input:    time = 5
Expected: null
# get
Input:    key = 1
Input:    time = 10
Expected: 1
# put
Input:    key = 12
Input:    value = 12
Input:    time = 12
Expected: null
# get
Input:    key = 2
Input:    time = 12
Expected: -1
# getAverage
Input:    time = 13
Expected: 6
# put
Input:    key = 13
Input:    value = 13
Input:    time = 13
Expected: null
# remove
Input:    key = 12
Expected: null
# getAverage
Input:    time = 14
Expected: 7
# getAverage
Input:    time = 25
Expected: 0
```

**Case 3**

```
# WindowedKeyValueStore
Input:    arg0 = 2
Input:    arg1 = 5
Expected: null
# put
Input:    key = 1
Input:    value = 1
Input:    time = 1
Expected: null
# put
Input:    key = 2
Input:    value = 2
Input:    time = 2
Expected: null
# getAverage
Input:    time = 3
Expected: 1.5
# get
Input:    key = 1
Input:    time = 4
Expected: 1
# put
Input:    key = 5
Input:    value = 5
Input:    time = 5
Expected: null
# get
Input:    key = 2
Input:    time = 5
Expected: -1
# getAverage
Input:    time = 5
Expected: 3
# get
Input:    key = 1
Input:    time = 9
Expected: 1
# remove
Input:    key = 5
Expected: null
# getAverage
Input:    time = 10
Expected: 1
# put
Input:    key = 1
Input:    value = 11
Input:    time = 11
Expected: null
# getAverage
Input:    time = 12
Expected: 11
```
