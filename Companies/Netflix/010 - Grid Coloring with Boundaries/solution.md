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

## 推荐算法

**对每个连通区域二分组，分别检验两种黑白对应方式**

相邻格必须异色，因此在同一连通区域内，起点颜色一旦确定，其余格的颜色就随之确定。先只分组而不直接涂色，再用已有颜色排除不相容的方案。隔墙的区域可以独立选择相反的起始色。

设棋盘为 M 行 N 列。每格至多入队一次，时间 O(MN)，分组表、队列和区域记录占空间 O(MN)。

## 伪代码

```text
把所有格子标为未分组，扫描时跳过墙和已分组的格子
每遇到一个新区域，将起点分到 0 组并入队，记录区域中的格子
    逐格出队，查看四个方向上未越界且不是墙的邻格
        新邻格分到相反组，入队并记入区域；已分组却同组则返回假
    先允许组号直接作颜色，也允许黑白整体对调
    对每个已着色的格子，排除与它冲突的方案，空格不限制方案
    若两种方案都被排除，返回假
所有区域都能选到方案时返回真
```

## Solution

```java
import java.util.*;

public class Solution {
    public boolean canColorGrid(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] group = new int[rows][cols]; // -2 is unvisited, 0/1 is bipartite groups
        for (int r = 0; r < rows; r++) {
            Arrays.fill(group[r], -2);
        }

        int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int sr = 0; sr < rows; sr++) {
            for (int sc = 0; sc < cols; sc++) {
                if (grid[sr][sc] == -1) {
                    continue;
                }
                if (group[sr][sc] != -2) {
                    continue;
                }

                ArrayDeque<int[]> q = new ArrayDeque<>();
                ArrayList<int[]> component = new ArrayList<>();

                q.add(new int[] {sr, sc});
                group[sr][sc] = 0;
                component.add(new int[] {sr, sc});

                // BFS to assign groups, validate bipartite within component
                while (!q.isEmpty()) {
                    int[] cur = q.poll();
                    int r = cur[0];
                    int c = cur[1];

                    for (int[] d : dir) {
                        int nr = r + d[0];
                        int nc = c + d[1];
                        if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                            continue;
                        }
                        if (grid[nr][nc] == -1) {
                            continue;
                        }

                        if (group[nr][nc] == -2) {
                            group[nr][nc] = 1 - group[r][c];
                            q.add(new int[] {nr, nc});
                            component.add(new int[] {nr, nc});
                        } else if (group[nr][nc] == group[r][c]) {
                            return false;
                        }
                    }
                }

                // Check each component can be flipped as a whole
                boolean canA = true;
                boolean canB = true;

                for (int[] cell : component) {
                    int r = cell[0];
                    int c = cell[1];
                    if (grid[r][c] == 0 || grid[r][c] == 1) {
                        int g = group[r][c];
                        int fixed = grid[r][c];

                        if (g != fixed) {
                            canA = false;
                        }
                        if ((1 - g) != fixed) {
                            canB = false;
                        }
                        if (!canA && !canB) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
```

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
