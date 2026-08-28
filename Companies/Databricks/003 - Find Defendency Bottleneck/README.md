# Find Defendency Bottleneck

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/684b54b44023c4f502877db8/practice?questionId=684ba2bf4023c4f502877de9 |

## Problem

Given `n` dependencies labeled from `0` to `n - 1`, and a list of acyclic edges `edges`, where each pair `[u, v]` indicates that dependency `v` depends on the build completion of dependency `u`, identify all **bottleneck** dependencies.

A dependency is considered a bottleneck if, at any time step, it is the **only one** being built. Each dependency takes exactly one time unit to build and can start immediately after all its prerequisites have been completed. Multiple dependencies may be built in parallel if they are ready.

Return a list of all dependencies that act as bottlenecks, and you may return the result in any order.

**Constraints:**

* 1 <= `n` <= 10⁵
* The dependencies are acyclic.

**Example 1:**

> <img src="https://res.cloudinary.com/algro/image/upload/v1749786540/production/post/684b54b44023c4f502877db8/maacg4vm7w5mxxglgscu.jpg" alt="" height="240" width="360" />
>
> **Input:** n = 5, edges = \[\[0, 1], \[0, 2], \[1, 3], \[1, 4]]
> **Output:** \[0]
> **Explanation:** Only dependency 0 must be built individually. Dependencies 1 and 2, as well as 3 and 4, can be built in parallel.

**Example 2:**

> **Input:** n = 4, edges = \[\[0, 1], \[1, 2], \[2, 3]]
> **Output:** \[0, 1, 2, 3]

**Example 3:**

> **Input:** n = 6, edges = \[\[0, 1], \[2, 3], \[4, 5]]
> **Output:** \[]

## Signature

```java
public int[] findBottlenecks(int n, int[][] edges)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    edges = [[0, 1], [0, 2], [1, 3], [1, 4]]
Expected: [0]
```

**Case 2**

```
Input:    n = 4
Input:    edges = [[0, 1], [1, 2], [2, 3]]
Expected: [0, 1, 2, 3]
```

**Case 3**

```
Input:    n = 6
Input:    edges = [[0, 1], [2, 3], [4, 5]]
Expected: []
```

**Case 4**

```
Input:    n = 1
Input:    edges = []
Expected: [0]
```

**Case 5**

```
Input:    n = 7
Input:    edges = [[0, 1], [0, 2], [1, 3], [2, 4], [3, 5], [4, 5], [2, 3], [5, 6]]
Expected: [0, 5, 6]
```
