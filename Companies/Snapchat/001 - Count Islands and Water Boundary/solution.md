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

## 推荐算法

**按四邻接遍历每座岛，单独收集它接触到的水格**

面积按陆地格数算，水边界按不同水格数算，不是海岸线长度。凹角处同一个水格可能碰到本岛好几块陆地，只应记一次。两座岛却可以分别计入它，所以陆地访问标记全局共用，水格集合每岛新建。

设网格有 m 行 n 列。每块陆地只入队一次，每次检查四邻，平均时间 O(mn)，访问标记、队列和水格集合共占 O(mn) 空间。

## 伪代码

```text
逐格扫描，遇到尚未访问的陆地就开始统计一座新岛
    把起点标记后入队，面积归零，准备空的水格集合
    每次取出一块陆地，面积加 1，检查它的上下左右
        越出网格的方向直接忽略
        遇到水格，把它的位置加入本岛集合
        遇到未访问的陆地，立即标记并入队
    队列清空时，把 [面积，水格集合大小] 加入结果
返回所有岛的统计结果
```

## Solution

```java
import java.util.*;

class Solution {
    private static final int[] DIR = {-1, 0, 1, 0, -1};

    public List<List<Integer>> islandAreasAndBoundaries(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] seen = new boolean[rows][cols];
        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1 && !seen[r][c]) {
                    result.add(measure(grid, seen, r, c));
                }
            }
        }
        return result;
    }

    private List<Integer> measure(int[][] grid, boolean[][] seen, int r, int c) {
        int cols = grid[0].length;
        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> water = new HashSet<>();
        seen[r][c] = true;
        queue.add(r * cols + c);
        int area = 0;
        while (!queue.isEmpty()) {
            int cell = queue.remove();
            area++;
            for (int d = 0; d < 4; d++) {
                int x = cell / cols + DIR[d], y = cell % cols + DIR[d + 1];
                if (x < 0 || x >= grid.length || y < 0 || y >= cols) {
                    continue;
                }
                if (grid[x][y] == 0) {
                    water.add(x * cols + y);
                } else if (!seen[x][y]) {
                    seen[x][y] = true;
                    queue.add(x * cols + y);
                }
            }
        }
        return List.of(area, water.size());
    }
}
```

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
