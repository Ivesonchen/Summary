# Minimum Vertices to Traverse Directed Graph

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | GRAPH, DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68c4483f70268e95f5f43d5d/practice?questionId=68c4484970268e95f5f43d5e |

## Problem

*(This question is a variation of the LeetCode question [1557. Minimum Number of Vertices to Reach All Nodes](https://leetcode.com/problems/minimum-number-of-vertices-to-reach-all-nodes/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a directed network of `n` servers, numbered from `0` to `n - 1`. The connections between servers are represented as a list of directed  `edges`, where each `edges[i] = [u, v]` denotes a directed connection from server `u` to server `v`, allowing a signal to pass between them.

Your task is to find the **minimum** number of servers that must be activated at the beginning so that every server in the network will eventually receive a signal, either by being activated directly or by receiving the signal via a sequence of directed connections.

The network may contain cycles or disconnected components. Return the **minimum** number of initial servers needed to activate so that all servers become reachable.

**Constraints:**
* 1 ≤ `n` ≤ `$$10^5$$`
* 0 ≤ `edges.length` ≤ `$$10^5$$`

**Example 1:**
> **Input:** n = 5, edges = [[0, 1], [1, 2], [2, 0], [3, 4]]
> **Output:** 2
> **Explanation:** 
> <img src="https://res.cloudinary.com/algro/image/upload/v1757696685/production/post/68c4483f70268e95f5f43d5d/h6n6f50jdhjlejhv618n.png" alt="" height="240" width="400" />
> Nodes 0, 1, and 2 form a cycle, so one starting node in this group covers all three. Nodes 3 and 4 are in a separate chain, so one node 3 is required there as well. A total of 2 starting nodes is the minimum.

**Example 2:**
> **Input:** n = 6, edges = [[0, 1], [1, 0], [2, 1], [2, 5], [5, 4], [1, 3]]
> **Output:** 1

**Example 3:**
> **Input:** n = 6, edges = [[0, 1], [1, 0], [2, 1], [1, 3], [5, 4]]
> **Output:** 2

## Signature

```java
public int minStartPoints(int n, int[][] edges)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    edges = [[0, 1], [1, 2], [2, 0], [3, 4]]
Expected: 2
```

**Case 2**

```
Input:    n = 6
Input:    edges = [[0, 1], [1, 0], [2, 1], [2, 5], [5, 4], [1, 3]]
Expected: 1
```

**Case 3**

```
Input:    n = 6
Input:    edges = [[0, 1], [1, 0], [2, 1], [1, 3], [5, 4]]
Expected: 2
```

**Case 4**

```
Input:    n = 4
Input:    edges = []
Expected: 4
```

**Case 5**

```
Input:    n = 3
Input:    edges = [[0, 1], [1, 0], [0, 2], [2, 0], [1, 2], [2, 1]]
Expected: 1
```

**Case 6**

```
Input:    n = 8
Input:    edges = [[0, 1], [1, 2], [2, 0], [3, 4], [4, 5], [5, 3], [6, 7], [7, 6]]
Expected: 3
```

**Case 7**

```
Input:    n = 5
Input:    edges = [[0, 1], [1, 2], [2, 3], [3, 4]]
Expected: 1
```

**Case 8**

```
Input:    n = 7
Input:    edges = [[0, 1], [1, 2], [3, 4], [4, 5], [5, 3], [6, 0], [6, 3]]
Expected: 1
```
