# Maximum Multiplier Path

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH, GRAPH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67e4438350b60b77022f381b/practice?questionId=67e4468750b60b77022f381c |

## Problem

*(This question is a variation of the LeetCode question [1514. Path with Maximum Probability](https://leetcode.com/problems/path-with-maximum-probability/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a directed graph with `n` nodes labeled from `0` to `n−1`, where each edge represents an influence relationship between stocks and carries a multiplier value. Your task is to determine the maximum product of multipliers along any *simple path* (i.e., visiting each node **at most once**) from a given start node to a given end node.

The graph is provided as a list of edges, where each edge is represented as `[u, v, w]`, indicating a directed edge from node `u` to node `v` with a multiplier value `w`.

Return the **maximum** product possible from the start node to the end node. If no such simple path exists from the start node to the end node, return `-1`.

**Constraints:**
- Each multiplier `w` is an integer in the range of [1, 10<sup>5</sup>].
- The start and end nodes are valid indices within the range [0, n - 1].
- The graph may contain cycles, but each edge can be used at most once when calculating the product of multipliers.

**Example 1:**  
<img src="https://res.cloudinary.com/algro/image/upload/v1743714370/production/post/67e4438350b60b77022f381b/jlivqbzxwvygsqhuaefi.png" alt="" height="250" width="400" />

> **Input:** n = 5, edges = [[0, 1, 2], [1, 2, 3], [2, 1, 4], [1, 3, 5], [2, 4, 6], [4, 3, 10]], start = 0, end = 3 
> **Output:** 360 
> **Explanation:** There are two valid simple paths from node 0 to node 3:  
> - Path 0 → 1 → 3 gives a product of 2 × 5 = 10.  
> - Path 0 → 1 → 2 → 4 → 3 gives a product of 2 × 3 × 6 × 10 = 360.  
> The maximum product among these is 360.

**Example 2:**  
> **Input:** n = 4, edges = [[0, 1, 1], [1, 2, 2], [2, 1, 3], [1, 3, 4]], start = 0, end = 3 
> **Output:** 4  

**Example 3:**  
> **Input:** n = 6, edges = [[0, 1, 2], [1, 2, 3], [2, 0, 4], [3, 4, 5], [4, 5, 6]], start = 0, end = 3
> **Output:** -1

## Signature

```java
public int maxMultiplierProduct(int n, List<List<Integer>> edges, int start, int end)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    edges = [[0, 1, 2], [1, 2, 3], [2, 1, 4], [1, 3, 5], [2, 4, 6], [4, 3, 10]]
Input:    start = 0
Input:    end = 3
Expected: 360
```

**Case 2**

```
Input:    n = 4
Input:    edges = [[0, 1, 1], [1, 2, 2], [2, 1, 3], [1, 3, 4]]
Input:    start = 0
Input:    end = 3
Expected: 4
```

**Case 3**

```
Input:    n = 6
Input:    edges = [[0, 1, 2], [1, 2, 3], [2, 0, 4], [3, 4, 5], [4, 5, 6]]
Input:    start = 0
Input:    end = 3
Expected: -1
```

**Case 4**

```
Input:    n = 6
Input:    edges = [[0, 1, 100], [0, 2, 50], [1, 3, 75], [2, 3, 80], [3, 4, 90], [3, 5, 60], [4, 5, 70]]
Input:    start = 0
Input:    end = 5
Expected: 47250000
```

**Case 5**

```
Input:    n = 4
Input:    edges = [[0, 1, 2], [1, 2, 3], [2, 3, 4]]
Input:    start = 0
Input:    end = 3
Expected: 24
```

**Case 6**

```
Input:    n = 5
Input:    edges = [[0, 1, 2], [1, 2, 3], [2, 1, 4], [1, 3, 5], [2, 3, 6]]
Input:    start = 0
Input:    end = 3
Expected: 36
```
