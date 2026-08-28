# Count Intervals Covering Point

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/692fc0e2cd79766b0b31019f/practice?questionId=692fc0f4cd79766b0b3101a0 |

## Problem

*(This question is a variation of the LeetCode question [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a list of closed intervals on the integer number line, build a data structure that can be asked, any number of times, how many intervals cover a point.
An **inclusive** interval `[l, r]` covers a point `x` when `l ≤ x ≤ r`.

Implement the `IntervalCounter` with the specified behaviors:

- `IntervalCounter(int[][] intervals)`: Creates an instance from the two-dimensional array intervals. Each sub-array has exactly two numbers: the left and right endpoints of an interval. 
- `int query(int x)`: Returns the count of intervals that cover the point `x`. This method may be called millions of times. Your implementation must optimize for **fast query performance.**
    

**Constraints:**
- 1 ≤ `intervals.length` ≤ `$${10^5}$$`
- `$${-10^9}$$` ≤ `intervals[i][0]` ≤ `intervals[i][1]` ≤ `$${10^9}$$`
- The total number of query calls is unlimited.
- All input fits in 32-bit signed integers.

**Example:**
> **Input:**
> ["IntervalCounter", "query", "query", "query", "query", "query", "query", "query", "query"]
> [[[1, 3], [2, 5], [4, 6]], [0], [1], [2], [3], [4], [5], [6], [7]]
>
>**Output:**
> [null, 0, 1, 2, 2, 2, 2, 1, 0]
>
> **Explanation:**  
> - `IntervalCounter counter = new IntervalCounter([[1, 3], [2, 5], [4, 6]]);`
> - `counter.query(0);`  // Returns 0. 
> - `counter.query(1);`  // Returns 1. Only `[1, 3]` covers 1.
> - `counter.query(2);`  // Returns 2. Intervals `[1, 3]` and `[2, 5]` cover 2.
> - `counter.query(3);`  // Returns 2. 
> - `counter.query(4);`  // Returns 2. Intervals `[2, 5]` and `[4, 6]` cover 4.
> - `counter.query(5);`  // Returns 2. 
> - `counter.query(6);`  // Returns 1. Only `[4, 6]` covers 6.
> - `counter.query(7);`  // Returns 0.

## Signature

```java
public int query(int x)
```

## Test cases

**Case 1**

```
# IntervalCounter
Input:    arg0 = [[1, 3], [2, 5], [4, 6]]
Expected: null
# query
Input:    x = 0
Expected: 0
# query
Input:    x = 1
Expected: 1
# query
Input:    x = 2
Expected: 2
# query
Input:    x = 3
Expected: 2
# query
Input:    x = 4
Expected: 2
# query
Input:    x = 5
Expected: 2
# query
Input:    x = 6
Expected: 1
# query
Input:    x = 7
Expected: 0
```

**Case 2**

```
# IntervalCounter
Input:    arg0 = [[1, 2], [3, 4], [5, 6]]
Expected: null
# query
Input:    x = 0
Expected: 0
# query
Input:    x = 1
Expected: 1
# query
Input:    x = 2
Expected: 1
# query
Input:    x = 3
Expected: 1
# query
Input:    x = 4
Expected: 1
# query
Input:    x = 5
Expected: 1
# query
Input:    x = 6
Expected: 1
# query
Input:    x = 7
Expected: 0
```

**Case 3**

```
# IntervalCounter
Input:    arg0 = [[1, 10], [2, 5], [3, 7], [8, 9]]
Expected: null
# query
Input:    x = 1
Expected: 1
# query
Input:    x = 2
Expected: 2
# query
Input:    x = 3
Expected: 3
# query
Input:    x = 4
Expected: 3
# query
Input:    x = 5
Expected: 3
# query
Input:    x = 6
Expected: 2
# query
Input:    x = 7
Expected: 2
# query
Input:    x = 8
Expected: 2
# query
Input:    x = 9
Expected: 2
# query
Input:    x = 10
Expected: 1
# query
Input:    x = 11
Expected: 0
```

**Case 4**

```
# IntervalCounter
Input:    arg0 = [[1, 10], [5, 15], [10, 20], [15, 25]]
Expected: null
# query
Input:    x = 1
Expected: 1
# query
Input:    x = 5
Expected: 2
# query
Input:    x = 10
Expected: 3
# query
Input:    x = 15
Expected: 3
# query
Input:    x = 20
Expected: 2
# query
Input:    x = 25
Expected: 1
# query
Input:    x = 26
Expected: 0
```

**Case 5**

```
# IntervalCounter
Input:    arg0 = [[5, 5], [5, 5], [5, 5]]
Expected: null
# query
Input:    x = 4
Expected: 0
# query
Input:    x = 5
Expected: 3
# query
Input:    x = 6
Expected: 0
```

**Case 6**

```
# IntervalCounter
Input:    arg0 = [[100, 200]]
Expected: null
# query
Input:    x = 99
Expected: 0
# query
Input:    x = 100
Expected: 1
# query
Input:    x = 150
Expected: 1
# query
Input:    x = 200
Expected: 1
# query
Input:    x = 201
Expected: 0
```

**Case 7**

```
# IntervalCounter
Input:    arg0 = [[1, 1000], [2, 900], [3, 800], [4, 700]]
Expected: null
# query
Input:    x = 1
Expected: 1
# query
Input:    x = 2
Expected: 2
# query
Input:    x = 3
Expected: 3
# query
Input:    x = 4
Expected: 4
# query
Input:    x = 500
Expected: 4
# query
Input:    x = 700
Expected: 4
# query
Input:    x = 800
Expected: 3
# query
Input:    x = 900
Expected: 2
# query
Input:    x = 1000
Expected: 1
# query
Input:    x = 1001
Expected: 0
```

**Case 8**

```
# IntervalCounter
Input:    arg0 = [[1, 2], [1, 3], [1, 4], [1, 5]]
Expected: null
# query
Input:    x = 0
Expected: 0
# query
Input:    x = 1
Expected: 4
# query
Input:    x = 2
Expected: 4
# query
Input:    x = 3
Expected: 3
# query
Input:    x = 4
Expected: 2
# query
Input:    x = 5
Expected: 1
# query
Input:    x = 6
Expected: 0
```

**Case 9**

```
# IntervalCounter
Input:    arg0 = [[8, 9], [2, 4], [6, 7], [1, 5]]
Expected: null
# query
Input:    x = 0
Expected: 0
# query
Input:    x = 1
Expected: 1
# query
Input:    x = 2
Expected: 2
# query
Input:    x = 3
Expected: 2
# query
Input:    x = 4
Expected: 2
# query
Input:    x = 5
Expected: 1
# query
Input:    x = 6
Expected: 1
# query
Input:    x = 7
Expected: 1
# query
Input:    x = 8
Expected: 1
# query
Input:    x = 9
Expected: 1
# query
Input:    x = 10
Expected: 0
```

**Case 10**

```
# IntervalCounter
Input:    arg0 = []
Expected: null
# query
Input:    x = 0
Expected: 0
# query
Input:    x = 100
Expected: 0
```

**Case 11**

```
# IntervalCounter
Input:    arg0 = [[-1000000000, 1000000000], [0, 500000000]]
Expected: null
# query
Input:    x = -1000000000
Expected: 1
# query
Input:    x = 0
Expected: 2
# query
Input:    x = 500000000
Expected: 2
# query
Input:    x = 1000000000
Expected: 1
```
