# Count Islands and Water Boundary

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/6933a7a0e8ebbb1c53caf333/practice?questionId=6933ae8be8ebbb1c53caf339 |

## Problem

*(This question is a variation of the LeetCode question [200. Number of Islands](https://leetcode.com/problems/number-of-islands/description/). If you haven't completed that question yet, it is recommended to solve it first.)*
 
You are given a 2D binary grid of size `m × n`, where each cell is either `'0'`(water) or `'1'`(land). An island is defined as a group of connected land cells (`1`s) where connection is only possible through vertical or horizontal neighbors.

For each island in the grid, compute:
- The **area**: the total number of land cells in the island. 
- The number of **distinct** water cells horizontally or vertically adjacent to the island (the **water boundary** count). A water cell is counted at most once for each island, even if it touches multiple sides of the island. Do not count grid boundaries as water cells.

Return a list of pairs, where each pair contains the area and the water boundary count for an island. The order of the pairs in the output list does not matter.

**Constraints:**
- 1 ≤ `m`, `n` ≤ 100
- Each `grid[i][j]` is either `'0'` or `'1'`.

**Example 1:**
> **Input:** grid = [[0, 1, 0], [1, 1, 0], [0, 0, 0]]
> **Output:** [[3, 5]]
> **Explanation:** The single island consists of three land cells. The five distinct water cells adjacent to it are located at: (0, 0), (0, 2), (1, 2), (2, 0), and (2, 1). The grid is shown below:
> <img src="https://res.cloudinary.com/algro/image/upload/v1767158358/production/post/6933a7a0e8ebbb1c53caf333/gayqrcea0uo55j4nbzat.png" alt="" height="200" width="200" />

**Example 2:**
> **Input:** grid = [[1, 0, 1], [0, 0, 0], [1, 0, 1]]
> **Output:** [[1, 2], [1, 2], [1, 2], [1, 2]]

**Example 3:**
> **Input:** grid = [[1, 1, 0, 0, 0], [1, 0, 0, 1, 1], [0, 0, 0, 1, 0], [0, 1, 1, 0, 0]]
> **Output:** [[3, 3], [3, 6], [2, 4]]

## Signature

```java
public List<List<Integer>> islandAreasAndBoundaries(int[][] grid)
```

## Test cases

**Case 1**

```
Input:    grid = [[0, 1, 0], [1, 1, 0], [0, 0, 0]]
Expected: [[3, 5]]
```

**Case 2**

```
Input:    grid = [[1, 0, 1], [0, 0, 0], [1, 0, 1]]
Expected: [[1, 2], [1, 2], [1, 2], [1, 2]]
```

**Case 3**

```
Input:    grid = [[1, 1, 0, 0, 0], [1, 0, 0, 1, 1], [0, 0, 0, 1, 0], [0, 1, 1, 0, 0]]
Expected: [[3, 3], [3, 6], [2, 4]]
```

**Case 4**

```
Input:    grid = [[0, 0, 0], [0, 1, 0], [0, 0, 0]]
Expected: [[1, 4]]
```

**Case 5**

```
Input:    grid = [[1, 1, 1], [1, 1, 1], [1, 1, 1]]
Expected: [[9, 0]]
```

**Case 6**

```
Input:    grid = [[0, 0, 0], [0, 0, 0]]
Expected: []
```

**Case 7**

```
Input:    grid = [[1, 1, 0, 1, 0], [1, 0, 0, 1, 1], [0, 1, 1, 0, 0], [1, 0, 0, 1, 0]]
Expected: [[3, 3], [3, 5], [2, 6], [1, 2], [1, 3]]
```

**Case 8**

```
Input:    grid = [[1, 0, 1, 1, 0]]
Expected: [[1, 1], [2, 2]]
```
