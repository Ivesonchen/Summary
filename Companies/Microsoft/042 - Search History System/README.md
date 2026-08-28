# Search History System

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | HARD |
| Topics | LINKED_LIST, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/678878d0402dc47b67a14945/practice?questionId=678879df402dc47b67a14946 |

## Problem

When a user opens the search bar, the system should provide the most recent `k` search inputs as keyword recommendations. Each new search input should also be recorded and used for future recommendations. If a keyword is searched multiple times, only the most recent occurrence should be considered.

Implement the `SearchHistory` class:
- `SearchHistory(int capacity)`: Initialize the search history with a positive size `capacity`.
- `void add(String term)`: Add a search history to the cache. If the number of keys exceeds the capacity of this operation, evict the least recently used key.
- `List<String> getTopK(int k)`: Return the most recent `k` search inputs.

**Constraints:**
- 1 ≤ `k` ≤ 10<sup>4</sup>
- 0 ≤ Number of search operations ≤ 10<sup>5</sup>
- Search keywords consist of lowercase and uppercase English letters.

**Example:**
> **Input:**
> ["SearchHistory", "add", "add", "getTopK", "add", "getTopK","add","getTopK"]
>[[3], ["paris"], ["tokyo"], [2], ["beijing"], [3], ["toronto"], [3]]
> **Output:** 
>[null, null, null, ["tokyo","paris"], null, ["beijing", "tokyo", "paris"], null, ["toronto", "beijing", "tokyo"] 
> **Explanation:** 
> - `SearchHistory searchHistory = new SearchHistory(3);` // Initialize with capacity 3
> - `searchHistory.add("paris");`
> - `searchHistory.add("tokyo");`
> - `searchHistory.getTopK(2);` // Returns ["tokyo,"paris"]
> - `searchHistory.add("beijing");`
> - `searchHistory.getTopK(3);` // Returns ["beijing","tokyo","paris"]
> - `searchHistory.add("toronto");`
> - `searchHistory.getTopK(3);` // Returns ["toronto","beijing","tokyo"]. Since the capacity is 3, "pairs" was evicted.

## Signature

```java
public void add(String term)
public List<String> getTopK(int k)
```

## Test cases

**Case 1**

```
# SearchHistory
Input:    arg0 = 3
Expected: null
# add
Input:    term = "paris"
Expected: null
# add
Input:    term = "tokyo"
Expected: null
# getTopK
Input:    k = 2
Expected: ["tokyo", "paris"]
# add
Input:    term = "beijing"
Expected: null
# getTopK
Input:    k = 3
Expected: ["beijing", "tokyo", "paris"]
# add
Input:    term = "toronto"
Expected: null
# getTopK
Input:    k = 3
Expected: ["toronto", "beijing", "tokyo"]
```

**Case 2**

```
# SearchHistory
Input:    arg0 = 3
Expected: null
# add
Input:    term = "Paris"
Expected: null
# add
Input:    term = "Beijing"
Expected: null
# add
Input:    term = "New York"
Expected: null
# add
Input:    term = "Toronto"
Expected: null
# getTopK
Input:    k = 1
Expected: ["Toronto"]
```

**Case 3**

```
# SearchHistory
Input:    arg0 = 3
Expected: null
# add
Input:    term = "Paris"
Expected: null
# add
Input:    term = "Toronto"
Expected: null
# add
Input:    term = "Beijing"
Expected: null
# getTopK
Input:    k = 1
Expected: ["Beijing"]
# getTopK
Input:    k = 3
Expected: ["Beijing", "Toronto", "Paris"]
# add
Input:    term = "New york"
Expected: null
# getTopK
Input:    k = 3
Expected: ["New york", "Beijing", "Toronto"]
```
