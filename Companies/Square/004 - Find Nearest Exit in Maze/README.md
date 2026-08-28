# Find Nearest Exit in Maze

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/68f7fb6786f7cb4953d41094/practice?questionId=68f93bebd7ff180d0ab95208 |

## Problem

*(This question is a variation of the LeetCode question [1926. Nearest Exit from Entrance in Maze](https://leetcode.com/problems/nearest-exit-from-entrance-in-maze/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a binary matrix `matrix`, where each cell contains either `0` (wall) or `1` (open space), and a starting coordinate `entrance` as an array of two integers. The cell at `entrance` is guaranteed to be an open space.

You may move **up, down, left, or right** to adjacent cells containing `1`. An exit is defined as any cell with value `1` that lies on the first or last row, or the first or last column of `matrix`. The `entrance` cell itself **cannot** be considered an exit, even if it is on the edge.

Return the coordinate `[row, col]` of the **nearest** exit reachable from the `entrance` by walking only on `1`s. And it guarantees that the answer is unique. If no exit is reachable, return `[-1, -1]`.

**Constraints**

* 1 ≤ `matrix.length` ≤ 100
* 1 ≤ `matrix[0].length` ≤ 100
* It guarantees that the entrance is always on `1` cell.

**Example 1:**

> **Input:** matrix = [[0, 0, 1, 0], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 1, 0], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 1, 0], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 0, 0]], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;entrance = [0, 2]
> **Output:** [3, 1]
> **Explanation:** Since the entrance cannot serve as an exit, the only reachable exit on the border is at [3 ,1]

**Example 2:**

> **Input:** matrix = [[1, 1, 0], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 0], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 1]], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;entrance = [0, 1]
> **Output:** [0, 0]

**Example 3:**

> **Input:** matrix = [[1, 0, 0], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 1, 0], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 1]], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;entrance = [0, 0]
> **Output:** [-1, -1]

## Signature

```java
public int[] nearestExit(int[][] matrix, int[] entrance)
```

## Test cases

**Case 1**

```
Input:    matrix = [[0, 0, 1, 0], [0, 0, 1, 0], [0, 1, 1, 0], [0, 1, 0, 0]]
Input:    entrance = [0, 2]
Expected: [3, 1]
```

**Case 2**

```
Input:    matrix = [[1, 1, 0], [0, 1, 0], [0, 1, 1]]
Input:    entrance = [0, 1]
Expected: [0, 0]
```

**Case 3**

```
Input:    matrix = [[1, 0, 0], [0, 1, 0], [0, 0, 1]]
Input:    entrance = [0, 0]
Expected: [-1, -1]
```

**Case 4**

```
Input:    matrix = [[1], [1], [1], [1], [1]]
Input:    entrance = [4, 0]
Expected: [3, 0]
```

**Case 5**

```
Input:    matrix = [[1, 1, 1, 1, 0], [0, 0, 0, 1, 0], [1, 1, 0, 1, 0], [1, 1, 0, 1, 1], [1, 1, 1, 1, 1]]
Input:    entrance = [2, 0]
Expected: [3, 0]
```

**Case 6**

```
Input:    matrix = [[1, 1, 1, 1, 0, 0], [0, 0, 0, 1, 0, 0], [0, 1, 0, 1, 0, 0], [0, 1, 1, 1, 1, 1], [0, 1, 0, 0, 0, 1], [0, 1, 1, 1, 1, 1]]
Input:    entrance = [3, 3]
Expected: [3, 5]
```

**Case 7**

```
Input:    matrix = [[1]]
Input:    entrance = [0, 0]
Expected: [-1, -1]
```

**Case 8**

```
Input:    matrix = [[0, 0, 0, 0], [0, 1, 1, 0], [0, 1, 1, 0], [0, 0, 0, 0]]
Input:    entrance = [1, 1]
Expected: [-1, -1]
```
