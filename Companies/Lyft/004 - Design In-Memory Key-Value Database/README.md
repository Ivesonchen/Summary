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
