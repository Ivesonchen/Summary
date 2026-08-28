# Matrix Escape 

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH, SIMULATION |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/6865a598cb498a83f3920c40/practice?questionId=6866f15ea2d59460201f2c7e |

## Problem

*(This question is a variation of the LeetCode question [2258. Escape the Spreading Fire](https://leetcode.com/problems/escape-the-spreading-fire/description/) and [1926. Nearest Exit from Entrance in Maze](https://leetcode.com/problems/nearest-exit-from-entrance-in-maze/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an `m × n` matrix of characters where:
- `'U'` marks your starting position.
- `'P'` marks a spreading threat (like fire or poison).
- `'.'` marks an open cell.
- `'X'` marks a wall you cannot pass.

At each Step:
1. **The threat spreads** from every cell it currently occupies to its four adjacent cells (up, down, left, right), unless blocked by a wall.
2. **You move** one step to any adjacent open cell (up, down, left, or right).
3. If at the end of any step you and the threat occupy the same cell, the **threat wins**.

You are considered to have escaped successfully as soon as you move onto any boundary cell (i.e., any cell in the first or last row, or the first or last column) during a step in which the cell is not threatened. Return the **minimum** number of steps needed to escape before the threat reaches you; if it's impossible, return `-1`.

**Constraints:**
- `$$1$$` ≤ `m, n` ≤ `$$200$$`
- `grid.length = m`, `grid[i].length = n`
- `grid[i][j]` is one of `'U'`, `'P'`, `'.'`, or `'X'`
- Exactly one `'U'` and one `'P'` appear in the grid.

**Example 1:**

> **Input:** grid = [['X', '.', '.', '.', 'X'], ['.', 'U', '.', 'X', '.'], ['.', 'X', '.', '.', '.'],  ['.', '.', '.', 'P', '.'],  ['X', '.', '.', '.', 'X']]  
>
> **Output:** 1
> **Explanation:**
> ```
> X . . . X
> . U . X .
> . X . . .
> . . . P .
> X . . . X
> ```  
> - You start at (1, 1) and  threat at (3, 3).  
> - Step 1 (you move): U → (0, 1), which is on the boundary, so you escape immediately.  
> - The threat would take 5 steps to reach (0, 1), so you arrive safely.

**Example 2:**

> **Input:**  grid = [['.', '.', '.', 'P'], ['.', '.', 'U', '.'], ['.', '.', '.', '.'], ['.', '.', '.', '.']] 
> **Output:** 2

**Example 3:**

> **Input:** grid = [["X","X","X","X"],["X","U",".","X"],["X",".",".","X"],["X","P","X","X"]]
> **Output:** -1

## Signature

```java
public int escapeTime(char[][] grid)
```

## Test cases

**Case 1**

```
Input:    grid = [["X", ".", ".", ".", "X"], [".", "U", ".", "X", "."], [".", "X", ".", ".", "."], [".", ".", ".", "P", "."], ["X", ".", ".", ".", "X"]]
Expected: 1
```

**Case 2**

```
Input:    grid = [[".", ".", ".", "P"], [".", ".", "U", "."], [".", ".", ".", "."], [".", ".", ".", "."]]
Expected: 2
```

**Case 3**

```
Input:    grid = [["X", "X", "X", "X"], ["X", "U", ".", "X"], ["X", ".", ".", "X"], ["X", "P", "X", "X"]]
Expected: -1
```

**Case 4**

```
Input:    grid = [["P", ".", ".", ".", "."], [".", ".", ".", ".", "."], [".", ".", "U", ".", "."], [".", ".", ".", ".", "."], [".", ".", ".", ".", "."]]
Expected: 2
```

**Case 5**

```
Input:    grid = [[".", "P", "."], [".", "U", "."], [".", ".", "."]]
Expected: 1
```

**Case 6**

```
Input:    grid = [[".", ".", "P", "."], ["X", "U", "X", "."], ["X", "X", "X", "X"], [".", ".", ".", "."]]
Expected: -1
```
