# Circular Storage Allocator

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | ARRAY, SIMULATION |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a1f2f5a8b879849ebc10f99/practice?questionId=6a1f2f7c8b879849ebc10f9a |

## Problem

*(This question is a variation of the LeetCode question [2502. Design Memory Allocator](https://leetcode.com/problems/design-memory-allocator/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a circular storage system with `totalSlots` slots indexed `0` through `totalSlots - 1`, all initially empty. Given an array of requests, process them in order and return one integer result per request.

Each request is an array of 3 strings. Two request types are supported:

- **Store**: `["store", "<startIndex>", "<numberOfSlots>"]`: Attempts to allocate `numberOfSlots` **consecutive** free slots. Starting at `startIndex`, scan positions circularly until a position is found where `numberOfSlots` consecutive circular slots are all free. If found, mark those slots as used and return the actual starting index. If no valid position exists after checking all `totalSlots` candidate positions, return `-1` without modifying storage.

- **Free**: `["free", "<startIndex>", "<numberOfSlots>"]`: Marks `numberOfSlots` consecutive circular slots starting at `startIndex` as empty, even if some slots are already empty. Returns `startIndex`. A free request always succeeds.

**Constraints:**
- 1 ≤ `totalSlots` ≤ 1000
- 1 ≤ `requests.size()` ≤ 10<sup>4</sup>
- For all requests: 0 ≤ `startIndex` < `totalSlots`, 1 ≤ `numberOfSlots` ≤ `totalSlots`
- Request type is either `"store"` or `"free"`.

**Example 1:**
> **Input:** totalSlots = 10, requests = [["store", "0", "6"], ["store", "0", "3"], ["store", "9", "3"], ["free", "9", "3"], ["store", "0", "3"]]
> **Output:** [0, 6, -1, 9, 9]
> **Explanation:** 
> - `store(0, 6)` fills slots 0–5; store(0, 3) scans forward and fills 6 - 8; 
> - `store(9, 3)` finds no 3 consecutive free slots and returns -1; 
> - `free(9, 3)` clears slots 9, 0, 1 (circular wrap); 
> - `store(0, 3)` first checks slots 0, 1, 2, but slot 2 is used. It continues scanning and finds slots 9, 0, 1 all free, so it allocates there and returns 9.

**Example 2:**
> **Input:** totalSlots = 6, requests = [["store", "4", "3"], ["store", "2", "3"], ["store", "0", "1"], ["free", "5", "3"], ["store", "4", "3"]]
> **Output:** [4, 1, -1, 5, 5]

**Example 3:**
> **Input:** totalSlots = 4, requests = [["store", "0", "2"], ["store", "0", "3"], ["free", "0", "1"], ["store", "2", "3"]]
> **Output:** [0, -1, 0, 2]

## Signature

```java
public List<Integer> processRequests(int totalSlots, List<List<String>> requests)
```

## Test cases

**Case 1**

```
Input:    totalSlots = 10
Input:    requests = [["store", "0", "6"], ["store", "0", "3"], ["store", "9", "3"], ["free", "9", "3"], ["store", "0", "3"]]
Expected: [0, 6, -1, 9, 9]
```

**Case 2**

```
Input:    totalSlots = 6
Input:    requests = [["store", "4", "3"], ["store", "2", "3"], ["store", "0", "1"], ["free", "5", "3"], ["store", "4", "3"]]
Expected: [4, 1, -1, 5, 5]
```

**Case 3**

```
Input:    totalSlots = 4
Input:    requests = [["store", "0", "2"], ["store", "0", "3"], ["free", "0", "1"], ["store", "2", "3"]]
Expected: [0, -1, 0, 2]
```

**Case 4**

```
Input:    totalSlots = 5
Input:    requests = [["store", "2", "5"], ["store", "0", "1"], ["free", "4", "2"], ["store", "4", "2"], ["store", "0", "2"]]
Expected: [2, -1, 4, 4, -1]
```

**Case 5**

```
Input:    totalSlots = 3
Input:    requests = [["free", "0", "2"], ["free", "1", "2"], ["store", "0", "3"], ["free", "0", "3"], ["free", "0", "3"], ["store", "1", "2"]]
Expected: [0, 1, 0, 0, 0, 1]
```

**Case 6**

```
Input:    totalSlots = 1
Input:    requests = [["store", "0", "1"], ["store", "0", "1"], ["free", "0", "1"], ["store", "0", "1"]]
Expected: [0, -1, 0, 0]
```

**Case 7**

```
Input:    totalSlots = 3
Input:    requests = [["store", "0", "3"], ["store", "0", "1"], ["store", "0", "2"], ["free", "1", "2"], ["store", "2", "2"]]
Expected: [0, -1, -1, 1, 1]
```
