# Find Shortest Path in Matrix

| Field | Value |
| --- | --- |
| Company | Meta |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/meta/coding-questions/67dcd81b99f4f89b276f1889/practice?questionId=67dcd82499f4f89b276f188a |

## Problem

*(This question is a variation of the LeetCode question [1091. Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an `$$m × n$$` grid where each cell contains a digit, find the shortest path from the top-left corner `$$(0, 0)$$` to the bottom-right corner `$$(m - 1, n - 1)$$`. A cell with a value from `1` to `9` is walkable, while a cell with a value of `0` represents a wall that cannot be traversed. You can move in all eight possible directions (up, down, left, right, and the four diagonals).

Return the shortest path as a list of cell values along the path. If multiple paths of the shortest length exist, return any of them. If no valid path is found, return an empty list.

**Constraints:**
- You can only move through cells with values from `1` to `9`.
- Movement is allowed in 8 directions.
- If either the starting or ending cell is blocked, no path exists.

**Example 1:**  
> **Input**: grid = [[**1**, **2**, 3],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, **4**],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, **5**]]
>   **Output**: [1, 2, 4, 5]
>   **Explanation**: The starting cell is (0, 0) with value 1. We can move right to (0, 1) with value 2, then diagonally down-right to (1, 2) with value 4, and finally down to (2, 2) with value 5. Since we reach the bottom-right cell, we return [1, 2, 4, 5].

**Example 2:**  
> **Input**: grid = [[**1**, 0, **4**, 0],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[2, **3**, 0, **5**],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 7, 0, **6**]]
>   **Output**: [1, 3, 4, 5, 6]

**Example 3:**  
> **Input**: grid = [[1, 0, 0],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 0],
>  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 2]]
>   **Output**: []

## Signature

```java
public List<Integer> findShortestPath(int[][] grid)
```

## Test cases

**Case 1**

```
Input:    grid = [[1, 2, 3], [0, 0, 4], [0, 0, 5]]
Expected: [[1, 2, 4, 5]]
```

**Case 2**

```
Input:    grid = [[1, 0, 4, 0], [2, 3, 0, 5], [0, 7, 0, 6]]
Expected: [[1, 3, 4, 5, 6]]
```

**Case 3**

```
Input:    grid = [[1, 0, 0], [0, 0, 0], [0, 0, 2]]
Expected: [[]]
```

**Case 4**

```
Input:    grid = [[1, 2], [3, 4], [5, 0]]
Expected: [[]]
```

**Case 5**

```
Input:    grid = [[1, 1, 2, 0], [1, 1, 2, 3]]
Expected: [[1, 1, 2, 3]]
```

**Case 6**

```
Input:    grid = [[1, 1, 100, 1, 0], [0, 1, 0, 1, 0], [0, 1, 0, 1, 1], [0, 0, 1, 0, 1]]
Expected: [[1, 1, 1, 1, 1, 1], [1, 1, 100, 1, 1, 1]]
```
