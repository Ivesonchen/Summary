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

## 推荐算法

**按天分层推进网格状态，累加八邻格中已变为 1 的个数**

每个格子只会从 0 变为 1 一次，因此只需在它新变为 1 时给邻格贡献一次计数。当天达到阈值的格子要等下一层再处理，不能在同一天继续影响其他格子。只有出现变化的天才计入答案。

设网格有 m 行 n 列。每个格子至多入队一次并检查八个邻格，时间 O(mn)，计数表、标记表和队列占空间 O(mn)。

## 伪代码

```text
将初始为 1 的格子全部入队，邻居计数和天数清零，若队列为空就返回 0
每轮只取出轮初队列里的格子，另建下一轮列表
    对每个出队格，查看八个方向上未越界、仍为 0 且尚未排入下一轮的邻格
        将该邻格的累计计数加 1，达到阈值就做标记并加入下一轮列表
    若下一轮列表为空，结束
    统一把列表中的格子改为 1 并入队，天数加 1
返回天数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int daysToStabilize(int[][] grid, int threshold) {
        int rows = grid.length;
        int cols = grid[0].length;

        int[][] neighborCount = new int[rows][cols];
        boolean[][] scheduled = new boolean[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    queue.add(new int[] {r, c});
                }
            }
        }

        if (queue.isEmpty()) {
            return 0;
        }

        int[][] dirs = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
        int days = 0;

        while (!queue.isEmpty()) {
            List<int[]> nextFrontier = new ArrayList<>();
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                int[] cell = queue.poll();
                int row = cell[0];
                int col = cell[1];

                for (int[] dir : dirs) {
                    int nr = row + dir[0];
                    int nc = col + dir[1];

                    if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                        continue;
                    }
                    if (grid[nr][nc] != 0 || scheduled[nr][nc]) {
                        continue;
                    }

                    neighborCount[nr][nc]++;

                    if (neighborCount[nr][nc] >= threshold) {
                        scheduled[nr][nc] = true;
                        nextFrontier.add(new int[] {nr, nc});
                    }
                }
            }

            if (nextFrontier.isEmpty()) {
                break;
            }

            for (int[] cell : nextFrontier) {
                grid[cell[0]][cell[1]] = 1;
                queue.add(cell);
            }

            days++;
        }

        return days;
    }
}
```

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
