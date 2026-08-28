# Find Path with Minimal Bottleneck

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | HARD |
| Topics | GRAPH, BINARY_SEARCH |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/68a5e9833a368733bb10422d/practice?questionId=68a5e98e3a368733bb10422e |

## Problem

You are given an **undirected weighted graph** with `n` nodes labeled from `1` to `n`, and with multiple bidirectional edges. Each edge is represented as a triple `[u, v, w]`, indicating an edge between node `u` and node `v` with weight `w`.

Your goal is to travel from node `1` (the source) to node `n` (the destination), choosing a path that:

* Uses **at most** `k` edges.
* **Minimizes** the **bottleneck** of the path, where a path's bottleneck is the **maximum** edge weight along that path.

Return the **minimum** possible bottleneck for any path from `1` to `n` that uses at most `k` edges. If no such path exists, return `-1`.

**Constraints:**

* `$$2$$` ≤ `n` ≤ `$$10^5$$`
* `$$1$$` ≤ `k` ≤ `n - 1`
* Each edge is a triple `[u, v, w]`, where `$$1$$` ≤ `u`, `v` ≤ `n`, `u` ≠ `v`, and `$$1$$` ≤ `w` ≤ `$$10^9$$`.

**Example 1:**

> **Input:** n = 4, k = 3, edges = \[\[1, 2, 4], \[1, 3, 2], \[2, 4, 5], \[2, 3, 6]]
> **Output:** 5
> **Explanation:**
> The shortest path from node 1 to node 4 using at most 3 edges has the minimum possible bottleneck value of 5. One possible path is 1 → 2 → 4 with edge weights \[4, 5]; the maximum edge weight is 5.
><img src="https://res.cloudinary.com/algro/image/upload/v1755704762/production/post/68a5e9833a368733bb10422d/f7vyuhoutglrbdcml2hh.png" alt="" height="250" width="300" />

**Example 2:**

> **Input:** n = 3, k = 2, edges = \[\[1, 2, 3], \[2, 3, 1]]
> **Output:** 3

**Example 3:**

> **Input:** n = 4, k = 3, edges = \[ [1, 2, 10], \[1, 3, 5], \[2, 4, 3], \[3, 4, 8]]
> **Output:** 8

## Signature

```java
public int findMinBottleneckPath(int n, int k, int[][] edges)
```

## Test cases

**Case 1**

```
Input:    n = 4
Input:    k = 3
Input:    edges = [[1, 2, 4], [1, 3, 2], [2, 4, 5], [2, 3, 6]]
Expected: 5
```

**Case 2**

```
Input:    n = 3
Input:    k = 2
Input:    edges = [[1, 2, 3], [2, 3, 1]]
Expected: 3
```

**Case 3**

```
Input:    n = 4
Input:    k = 3
Input:    edges = [[1, 2, 10], [1, 3, 5], [2, 4, 3], [3, 4, 8]]
Expected: 8
```

**Case 4**

```
Input:    n = 6
Input:    k = 4
Input:    edges = [[1, 2, 7], [1, 3, 2], [2, 4, 1], [3, 4, 9], [2, 5, 3], [4, 6, 4], [5, 6, 2]]
Expected: 7
```

**Case 5**

```
Input:    n = 6
Input:    k = 5
Input:    edges = [[1, 2, 15], [1, 3, 8], [2, 4, 12], [3, 4, 6], [2, 5, 4], [4, 5, 20], [3, 6, 11], [5, 6, 9]]
Expected: 11
```

**Case 6**

```
Input:    n = 2
Input:    k = 1
Input:    edges = [[1, 2, 5]]
Expected: 5
```

**Case 7**

```
Input:    n = 4
Input:    k = 1
Input:    edges = [[1, 2, 3], [3, 4, 2]]
Expected: -1
```

**Case 8**

```
Input:    n = 4
Input:    k = 3
Input:    edges = [[1, 2, 1], [2, 3, 2], [3, 4, 3]]
Expected: 3
```
