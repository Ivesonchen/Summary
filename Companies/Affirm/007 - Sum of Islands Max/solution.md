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

## 推荐算法

**用队列逐岛搜索，每个连通块只贡献一个最大值**

相邻陆地的数值不能全部相加。先从一块未处理陆地出发，沿上下左右走完整座岛，只记住途中最大的数。格子入队时就标记，既能避免重复计数，也不必改写输入或依赖很深的递归栈。

对 m 行 n 列的可随机访问网格，时间 O(mn)，访问表和队列的额外空间 O(mn)。

## 伪代码

```text
空网格返回 0，否则让总和从 0 开始
逐格检查，遇到未访问的正数格就开始一座新岛，标记起点并入队
    岛内最大值清零，每次从队首取一格并用它的值更新最大值
    对上下左右仍在界内、未访问且为正数的邻居，立即标记并入队
    直到队列清空，把岛内最大值加到总和一次
返回所有岛的最大值之和
```

## Solution

```java
import java.util.*;

class Solution {
    public int sumIslandsMax(List<List<Integer>> grid) {
        if (grid == null || grid.isEmpty()) return 0;
        int rows = grid.size(), cols = grid.get(0).size(), total = 0;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        boolean[][] seen = new boolean[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (seen[r][c] || grid.get(r).get(c) == 0) continue;
                seen[r][c] = true;
                queue.add(new int[]{r, c});
                int best = 0;
                while (!queue.isEmpty()) {
                    int[] cell = queue.remove();
                    best = Math.max(best, grid.get(cell[0]).get(cell[1]));
                    for (int[] d : directions) {
                        int x = cell[0] + d[0], y = cell[1] + d[1];
                        if (x < 0 || x >= rows || y < 0 || y >= cols) continue;
                        if (!seen[x][y] && grid.get(x).get(y) > 0) {
                            seen[x][y] = true;
                            queue.add(new int[]{x, y});
                        }
                    }
                }
                total += best;
            }
        }
        return total;
    }
}
```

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
