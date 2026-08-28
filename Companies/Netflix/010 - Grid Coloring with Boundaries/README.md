# Grid Coloring with Boundaries

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/68edba915abdefad4f6693e2/practice?questionId=68edba975abdefad4f6693e3 |

## Problem

You are given a board represented by a two-dimensional grid, where each cell is classified as **pre-colored black**, **pre-colored white**, **empty**, or **boundary**. The grid is represented as a matrix with `M` rows and `N` columns.

* If a cell is **pre-colored black**, its value is `1`.
* If a cell is **pre-colored white**, its value is `0`.
* If a cell is **empty**, its value is `9`.
* If a cell is a **boundary**, its value is `-1`.

Cells are **adjacent** if they share an edge (up, down, left, or right). You must color all empty cells (with value `9`) using either black (`1`) or white (`0`), following these rules:

* Two adjacent non-boundary cells must not share the same color.
* Boundary cells (`-1`) act as solid walls that divide the board into multiple independent areas. Coloring choices in one area do not affect any cells in other areas separated by boundaries.
* All empty cells must be colored, and no boundary or pre-colored cell may be changed.

Return `true` if it is possible to fill the grid according to the rules above, otherwise return `false`.

**Constraints:**
* 1 ≤ `M`, `N` ≤ 50
* Only values `-1`, `0`, `1`, and `9` appear in the grid
* Boundary cells (value `-1`) may form disconnected regions

**Example 1:**
> **Input:** grid = [[9, -1, 9], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[9,  9, 9], 
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[9, -1, 0]]
> **Output:** true
> **Explanation:** A valid way to color the board is:
> &nbsp;[[0, -1, 0],
> &nbsp; [1,  0, 1],
> &nbsp; [0, -1, 0]]
> All empty cells are filled so that no two adjacent (non-boundary) cells have the same color. 

**Example 2:**
> **Input:** grid = [[9, 9, -1], [1, 9, 9], [9, 9, 9]]
> **Output:** true

**Example 3:**
> **Input:** grid = [[9, 9, 9, 9], [9, -1, -1, 9], [9, 1, 9, 0], [9, -1, -1, 9], [9, 9, 9, 9]]
> **Output:** false

## Signature

```java
public boolean canColorGrid(int[][] grid)
```

## Test cases

**Case 1**

```
Input:    grid = [[9, -1, 9], [9, 9, 9], [9, -1, 0]]
Expected: true
```

**Case 2**

```
Input:    grid = [[9, 9, -1], [1, 9, 9], [9, 9, 9]]
Expected: true
```

**Case 3**

```
Input:    grid = [[9, 9, 9, 9], [9, -1, -1, 9], [9, 1, 9, 0], [9, -1, -1, 9], [9, 9, 9, 9]]
Expected: false
```

**Case 4**

```
Input:    grid = [[9]]
Expected: true
```

**Case 5**

```
Input:    grid = [[-1, 9, -1], [9, 9, 9], [-1, 9, -1]]
Expected: true
```

**Case 6**

```
Input:    grid = [[1, 1]]
Expected: false
```

**Case 7**

```
Input:    grid = [[-1, -1], [-1, -1]]
Expected: true
```

**Case 8**

```
Input:    grid = [[9, -1, 9, 9], [9, -1, 9, 9], [9, 9, -1, 9], [9, 9, -1, 0]]
Expected: true
```

**Case 9**

```
Input:    grid = [[9, 0]]
Expected: true
```
