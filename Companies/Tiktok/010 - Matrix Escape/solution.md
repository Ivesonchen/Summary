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

## 推荐算法

**两轮广度优先搜索，先求威胁到达时间再找安全路径**

威胁的扩散不依赖人的路径，可以先求每格最早变危险的时刻。人在一步结束时必须早于威胁到达目标格，同时到达也算失败。同一格越早到越有利，所以人只需首次到达时入队。

网格有 m 行 n 列。两轮搜索的总时间 O(mn)，时间表、访问标记和队列占空间 O(mn)。

## 伪代码

```text
找到 U 和 P，所有格子的危险时刻先设为无穷大
把 P 的危险时刻设为 0，从它开始按层扩散
    对四邻中界内、非墙且未标时的格子，记为当前时刻加一并入队
另开队列，从 U 和时间 0 开始，标记起点已访问
依次取出位置和时间 t
    若在边界就返回 t，起点在边界时返回 0
    检查每个未访问的界内非墙邻格
        只有 t + 1 严格小于该格危险时刻才标记并入队
队列用尽仍未到达边界则返回 -1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int escapeTime(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] start = new int[2], pStart = new int[2];
        int[][] fireTime = new int[m][n];
        // Initialize fire times and locate U and P
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                fireTime[i][j] = Integer.MAX_VALUE;
                if (grid[i][j] == 'U') {
                    start[0] = i;
                    start[1] = j;
                } else if (grid[i][j] == 'P') {
                    pStart[0] = i;
                    pStart[1] = j;
                }
            }
        }
        // BFS for threat spread
        Queue<int[]> fireQ = new LinkedList<>();
        fireQ.offer(pStart);
        fireTime[pStart[0]][pStart[1]] = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!fireQ.isEmpty()) {
            int[] f = fireQ.poll();
            for (int[] d : dirs) {
                int ni = f[0] + d[0], nj = f[1] + d[1];
                if (ni >= 0 && ni < m && nj >= 0 && nj < n && grid[ni][nj] != 'X'
                        && fireTime[ni][nj] == Integer.MAX_VALUE) {
                    fireTime[ni][nj] = fireTime[f[0]][f[1]] + 1;
                    fireQ.offer(new int[] {ni, nj});
                }
            }
        }
        // BFS for U's escape
        boolean[][] seen = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[] {start[0], start[1], 0});
        seen[start[0]][start[1]] = true;
        while (!q.isEmpty()) {
            int[] u = q.poll();
            int i = u[0], j = u[1], t = u[2];
            // If at boundary → escaped
            if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                return t;
            }
            for (int[] d : dirs) {
                int ni = i + d[0], nj = j + d[1], nt = t + 1;
                if (ni >= 0 && ni < m && nj >= 0 && nj < n && !seen[ni][nj] && grid[ni][nj] != 'X'
                        && nt < fireTime[ni][nj]) {
                    seen[ni][nj] = true;
                    q.offer(new int[] {ni, nj, nt});
                }
            }
        }
        return -1;
    }
}
```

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
