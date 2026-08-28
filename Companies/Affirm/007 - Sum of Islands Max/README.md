# Sum of Islands Max

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/678dd2dffa7ce9616e190fb9/practice?questionId=678dd668fa7ce9616e190fba |

## Problem

*(This question is a variation of the LeetCode question [Number of Islands](https://leetcode.com/problems/number-of-islands/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a *m × n* 2D grid where each cell contains either a positive integer or 0. A cell with a positive integer represents part of an island, while a cell with 0 is water. An island is a group of connected cells (horizontally or vertically). Each island is separated by water. 

Find the sum of the largest numbers from each island.

**Constraints:**
- 1 <= `m`, `n` <= 300
- Each cell in the grid contains an integer between 0 and `$$10^4$$`

**Example 1:**
> **Input:** 
&nbsp;grid = 
&nbsp;[
&nbsp;&nbsp;[0,2,0,0],
&nbsp;&nbsp;[3,4,0,5],
&nbsp;&nbsp;[0,0,0,6],
&nbsp;&nbsp;[7,0,8,0]
]
**Output:** 25
**Explanation:** The sum of the largest numbers is 4 + 6 + 7 + 8 = 25, because 
> For island [2,4,3], max = 4
> For island [5,6], max = 6
> For island [7], max = 7
> For island [8], max = 8

**Example 2:**
> **Input:** grid = [[[1,0,2],[0,3,0],[4,0,5]]]
**Output:** 15

**Example 3:**
> **Input:** grid = [[0,0,0],[0,0,0],[0,0,0]]
**Output:** 0

## Signature

```java
public int sumIslandsMax(List<List<Integer>> grid)
```

## Test cases

**Case 1**

```
Input:    grid = [[0, 2, 0, 0], [3, 4, 0, 5], [0, 0, 0, 6], [7, 0, 8, 0]]
Expected: 25
```

**Case 2**

```
Input:    grid = [[1, 0, 2], [0, 3, 0], [4, 0, 5]]
Expected: 15
```

**Case 3**

```
Input:    grid = [[0, 0, 0], [0, 0, 0], [0, 0, 0]]
Expected: 0
```

**Case 4**

```
Input:    grid = [[1, 2, 0, 0], [3, 4, 0, 5], [0, 0, 0, 6], [7, 0, 8, 9]]
Expected: 20
```

**Case 5**

```
Input:    grid = [[10, 10, 0, 20], [10, 0, 20, 20], [0, 30, 30, 0], [40, 0, 0, 50]]
Expected: 130
```
