# Maximize Edge Sum in Graph

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | GRAPH |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67cca7b43363b83a81fc9966/practice?questionId=67ccb2bb3363b83a81fc996a |

## Problem

You are given an undirected graph with `n` nodes and an array `edges` where each element `$$[a_i, b_i]$$`  represents an edge connecting nodes `$$a_i$$` and `$$b_i$$`. You are asked to assign each node a distinct integer label from `1` to `n`. For any edge `$$(𝑢,𝑣)$$`, its value is defined as `$$label(u) + label(v)$$`, where `$$label(u)$$`means the value assigned to the node `$$u$$`. 

Return the **maximum** possible sum of the values of all edges over a valid labeling.

**Example 1** 

> **Input:** n = 3, edge = [[0,1],[1,2]]
> **Output:** 9
> **Explanation:** 
><img src="https://res.cloudinary.com/algro/image/upload/v1743878645/production/post/67cca7b43363b83a81fc9966/muw7qfpyuuasf3zetpil.png" alt="" height="300" width="300" />
>
> Assigning label in this way results in the maximum sum over other ways: `$$ Node(0) = 2, Node(1) = 3,  Node(2) = 1 $$`. Total sum is 1×2 + 2×3 + 1×1 = 9.

**Example 2:**
> Input: n = 4, edge = [[0,1],[1,2],[2,3]]
> **Output:** 17

**Example 3:**
> Input: n = 5, edge = [[0,1],[0,2],[1,2],[2,3],[2,4]]
> **Output:** 37

## Signature

```java
public int getMaxEdgeSum(int[][] edge, int n)
```

## Test cases

**Case 1**

```
Input:    edge = [[0, 1], [1, 2]]
Input:    n = 3
Expected: 9
```

**Case 2**

```
Input:    edge = [[0, 1], [1, 2], [2, 3]]
Input:    n = 4
Expected: 17
```

**Case 3**

```
Input:    edge = [[0, 1], [0, 2], [1, 2], [2, 3], [2, 4]]
Input:    n = 5
Expected: 37
```

**Case 4**

```
Input:    edge = [[0, 1], [1, 2], [2, 3], [3, 0]]
Input:    n = 4
Expected: 20
```

**Case 5**

```
Input:    edge = [[0, 1], [0, 2], [0, 3], [0, 4], [1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]
Input:    n = 5
Expected: 60
```
