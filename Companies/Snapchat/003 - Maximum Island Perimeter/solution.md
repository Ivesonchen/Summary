# Maximum Island Perimeter

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/6933c5bb5f306485cc5f07bf/practice?questionId=6933c5c85f306485cc5f07c0 |

## Problem

*(This question is a variation of the LeetCode question [200. Number of Islands](https://leetcode.com/problems/number-of-islands/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a matrix grid of size `m x n` where each element is either land (`'1'`) or water (`'0'`). A group of connected `'1'`s (land) forms an island. Two land cells are considered connected if they are adjacent vertically or horizontally (not diagonally).

Each land cell has up to four edges. An edge contributes to the island's perimeter if it is either adjacent to water or lies on the boundary of the matrix.

Return the **maximum perimeter** among all islands in the grid. If there is no island, return 0.

**Constraints:**
- 1 ≤  `m` ≤ 100
- 1 ≤ `n` ≤ 100
- Each `grid[i][j]` is either `'0'`(water) or `'1'`(land)

**Example 1:**
> **Input:** grid = [[0, 1, 0, 0], [1, 1, 1, 0], [0, 1, 0, 0], [1, 1, 0, 0]]
> **Output:** 16
> **Explanation:** The grid is shown below:
> <img src="https://res.cloudinary.com/algro/image/upload/v1767157553/production/post/6933c5bb5f306485cc5f07bf/c9rhlmt35suf9hrfzyvq.png" alt="" height="200" width="200" />
>Each edge of a land cell that is adjacent to water or lies on the grid boundary adds to the island's perimeter. Summing all such edges gives a total perimeter of 16.

**Example 2:**
> **Input:** grid = [[1, 0], [0, 1]]
> **Output:** 4

**Example 3:**
> **Input:** grid = [[1]]
> **Output:** 4

## 推荐算法

**用广度优先搜索逐岛统计临水或越界的边**

周长按边计算，不按海岸上的格子计算。检查一块陆地的四条边，邻格是水或在网格外才贡献一条边，岛内水洞也算。用队列遍历整座岛，避免大片连通陆地使递归过深。

网格有 m 行 n 列。每块陆地至多入队一次，时间 O(mn)，访问标记和队列占 O(mn) 空间。

## 伪代码

```text
最大周长置零，逐行寻找尚未访问的陆地
    每找到一块就将它标记并入队，本岛周长清零
    队列非空时，取出一块陆地，检查上、下、左、右四个邻格
        若邻格越界或为水，本岛周长加一
        若是未访问的陆地，先标记再入队
    队列清空后，用本岛周长更新最大值
返回最大周长，只有水时返回 0
```

## Solution

```java
import java.util.ArrayDeque;
import java.util.Queue;

public class Solution {
    private static final int[] DIR = {-1, 0, 1, 0, -1};

    public int maxPerimeter(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] seen = new boolean[rows][cols];
        Queue<Integer> queue = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 0 || seen[i][j]) continue;
                seen[i][j] = true;
                queue.add(i * cols + j);
                int perimeter = 0;
                while (!queue.isEmpty()) {
                    int cell = queue.remove();
                    for (int d = 0; d < 4; d++) {
                        int r = cell / cols + DIR[d];
                        int c = cell % cols + DIR[d + 1];
                        if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] == 0) {
                            perimeter++;
                        } else if (!seen[r][c]) {
                            seen[r][c] = true;
                            queue.add(r * cols + c);
                        }
                    }
                }
                best = Math.max(best, perimeter);
            }
        }
        return best;
    }
}
```

## Signature

```java
public int maxPerimeter(int[][] grid)
```

## Test cases

**Case 1**

```
Input:    grid = [[0, 1, 0, 0], [1, 1, 1, 0], [0, 1, 0, 0], [1, 1, 0, 0]]
Expected: 16
```

**Case 2**

```
Input:    grid = [[1, 0], [0, 1]]
Expected: 4
```

**Case 3**

```
Input:    grid = [[1]]
Expected: 4
```

**Case 4**

```
Input:    grid = [[0, 0, 0], [0, 0, 0]]
Expected: 0
```

**Case 5**

```
Input:    grid = [[1, 1, 0, 1], [1, 1, 0, 1], [0, 0, 0, 0], [1, 0, 0, 1]]
Expected: 8
```

**Case 6**

```
Input:    grid = [[1, 1, 1], [1, 1, 1], [1, 1, 1]]
Expected: 12
```

**Case 7**

```
Input:    grid = [[1, 1, 0, 0, 0], [1, 0, 0, 1, 1], [0, 0, 0, 1, 0], [1, 1, 1, 0, 0]]
Expected: 8
```

**Case 8**

```
Input:    grid = [[1, 1, 0], [1, 0, 0], [1, 1, 0]]
Expected: 12
```
