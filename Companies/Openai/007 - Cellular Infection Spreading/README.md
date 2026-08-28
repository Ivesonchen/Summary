# Cellular Infection Spreading

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 3 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69d4147079bf03c0074bcec0/practice?questionId=69d414a179bf03c0074bcec1 |

## Problem

*(This question is a variation of the LeetCode question [994. Rotting Orange](https://leetcode.com/problems/rotting-oranges/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A research lab is monitoring the spread of a plant disease across a grid of plants. You are given an `m x n` grid where each plant is either healthy (`0`) or infected (`1`). 

The disease spreads simultaneously across all plants each day. A healthy plant becomes infected if **at least** `threshold` of its 8 neighboring cells (including diagonals) are currently infected. Once a plant becomes infected, it remains infected forever.

Return the number of days until the epidemic stabilizes, meaning a full day passes with no new infections. If the grid is already stable, return `0`.

**Constraints:**
- `1` ≤ `grid.length` ≤ `200`
- `1` ≤ `grid[i].length` ≤ `200`
- `grid` is rectangular
- `1` ≤ `threshold` ≤ `8`
- Each cell is either `0` or `1`
- The answer fits in a 32-bit signed integer

**Example 1:**
> **Input:** 
grid = [[1,0,0],
> &nbsp;       [0,0,0],
> &nbsp;       [0,0,0]], 
threshold = 1
> **Output:** 2
> **Explanation:** The inflection precoess are as follows:
> - On day 1, the three cells adjacent to the top-left corner become infected because each has at least one infected neighbor. 
> - On day 2, the remaining five cells become infected. 
> - After day 2, no further changes occur, so the epidemic stabilizes after 2 days.

**Example 2:**
> **Input:** grid = [[1,0],[0,0]], threshold = 2
> **Output:** 0
> **Explanation:** No healthy cell has 2 or more infected neighbors, so no new infections occur.

**Example 3:**
> **Input:** grid = [[1,1,0],[0,0,0],[0,0,0]], threshold = 2
> **Output:** 3

## Signature

```java
public int daysToStabilize(int[][] grid, int threshold)
```

## Test cases

**Case 1**

```
Input:    grid = [[1, 0, 0], [0, 0, 0], [0, 0, 0]]
Input:    threshold = 1
Expected: 2
```

**Case 2**

```
Input:    grid = [[1, 0], [0, 0]]
Input:    threshold = 2
Expected: 0
```

**Case 3**

```
Input:    grid = [[1, 1, 0], [0, 0, 0], [0, 0, 0]]
Input:    threshold = 2
Expected: 3
```

**Case 4**

```
Input:    grid = [[1, 0, 1, 0], [0, 0, 0, 0], [1, 0, 0, 0], [0, 0, 0, 1]]
Input:    threshold = 2
Expected: 3
```

**Case 5**

```
Input:    grid = [[1, 0, 0, 0, 0], [0, 0, 0, 0, 1]]
Input:    threshold = 1
Expected: 2
```

**Case 6**

```
Input:    grid = [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
Input:    threshold = 8
Expected: 1
```

**Case 7**

```
Input:    grid = [[1], [1]]
Input:    threshold = 1
Expected: 0
```

**Case 8**

```
Input:    grid = [[0]]
Input:    threshold = 1
Expected: 0
```
