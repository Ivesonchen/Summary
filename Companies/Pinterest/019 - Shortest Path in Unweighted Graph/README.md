# Shortest Path in Unweighted Graph

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | EASY |
| Topics | BREADTH_FIRST_SEARCH, GRAPH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/680a9bbdcbb5948f87732bbe/practice?questionId=680aa01ecbb5948f87732bc0 |

## Problem

Given an undirected graph consisting of `n` nodes labeled `0` through `n − 1`, and an edge list `edges` where each pair `[u, v]` denotes a bidirectional connection between nodes `u` and `v`. Returns the shortest distance from the source node to the target node. If no path exists, return `-1`. 

**Constraints**

* 1 ≤ `n` ≤ 10⁵ 
* Total number of undirected edges ≤ 10⁵  

**Example 1**  
<img src="https://res.cloudinary.com/algro/image/upload/v1745889710/production/post/680a9bbdcbb5948f87732bbe/u9hu1eels4bzupjescir.png" alt="" height="300" width="300" />  

> **Input:** n = 4, edges = [[0,1],[0,2],[1,3],[2,3]], source = 0, target = 3 
> **Output:** 2 
> **Explanation:** The shortest distance from the source node to the target node is achieved by 0 → 1 → 3 or 0 → 2 → 3.

**Example 2**  
> **Input:** n = 5, edges = [[0,1],[0,2],[1,2],[3,4]], source = 0, target = 4 
> **Output:** -1  

**Example 3**  
> **Input:** n = 5, edges = [[0,1],[1,2],[2,3],[3,4]], source = 0, target = 4 
> **Output:** 4

## Signature

```java
public int shortestDistance(int n, int[][] edges, int source, int target)
```

## Test cases

**Case 1**

```
Input:    n = 4
Input:    edges = [[0, 1], [0, 2], [1, 3], [2, 3]]
Input:    source = 0
Input:    target = 3
Expected: 2
```

**Case 2**

```
Input:    n = 5
Input:    edges = [[0, 1], [0, 2], [1, 2], [3, 4]]
Input:    source = 0
Input:    target = 4
Expected: -1
```

**Case 3**

```
Input:    n = 5
Input:    edges = [[0, 1], [1, 2], [2, 3], [3, 4]]
Input:    source = 0
Input:    target = 4
Expected: 4
```

**Case 4**

```
Input:    n = 3
Input:    edges = [[0, 1], [0, 2], [1, 2]]
Input:    source = 1
Input:    target = 1
Expected: 0
```

**Case 5**

```
Input:    n = 5
Input:    edges = [[0, 1], [0, 2], [0, 3], [1, 2], [2, 3], [3, 4]]
Input:    source = 0
Input:    target = 3
Expected: 1
```
