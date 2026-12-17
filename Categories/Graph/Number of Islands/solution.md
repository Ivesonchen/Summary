# Number of Islands

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 1 - Basic |

## Problem

Given a 2d grid map of 1s (land) and 0s (water), count the number of islands. An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are all surrounded by water.

Example 1:

11110 11010 11000 00000 Answer: 1

Example 2:

11000 11000 00100 00011 Answer: 3

```text
类似例题 还有 695   Max Area of Island    维持一个global 的 count     然后不停的取最大
```

## 推荐算法

**逐格找起点，用广度优先搜索划出整座岛**

把每块陆地看成顶点，只给上下左右相邻的陆地连边。扫描时遇到尚未访问的陆地，就发现了一个新连通分量。入队时永久标记，既防止两条路径把同一格重复入队，也让后面的扫描不会再数这座岛。原网格不变。

m 行 n 列的网格，时间 O(mn)，访问表和队列共占额外空间 O(mn)。

## 伪代码

```text
若网格没有行，返回 0
岛数 ← 0，建立全未访问的标记表和空队列
逐格扫描网格：
    跳过水和已访问的陆地
    岛数加 1，标记当前格并入队
    当队列不空：
        取出一格，检查它在界内的四邻格
            若是未访问的陆地，立即标记并入队
返回岛数
```

## Solution

```java
import java.util.*;

class Solution {
    private record Cell(int row, int col) {}

    public int numIslands(char[][] grid) {
        if (grid.length == 0) return 0;
        int m = grid.length, n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        Queue<Cell> queue = new ArrayDeque<>();
        int[] dir = {-1, 0, 1, 0, -1};
        int islands = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] != '1' || seen[i][j]) continue;
                islands++;
                seen[i][j] = true;
                queue.add(new Cell(i, j));
                while (!queue.isEmpty()) {
                    Cell p = queue.remove();
                    for (int d = 0; d < 4; d++) {
                        int r = p.row + dir[d], c = p.col + dir[d + 1];
                        if (r < 0 || r >= m || c < 0 || c >= n) continue;
                        if (grid[r][c] != '1' || seen[r][c]) continue;
                        seen[r][c] = true;
                        queue.add(new Cell(r, c));
                    }
                }
            }
        }
        return islands;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
关键在于 将走过的‘1’ 和相邻的 ‘1’ 变成 ‘0’    然后就可以往下数剩下独立的‘1’    独立的‘1’ 就是 number of islands
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int numIslands(char[][] grid) {
      // Write your solution here
      int rows = grid.length;
      if(rows == 0) return 0;
      int cols = grid[0].length;
  
      int res = 0;
      for(int i = 0; i < rows; i++){
        for(int j = 0; j < cols; j++){
          if(grid[i][j] == '1'){
            helper(i, j, grid);
            res ++;
          }
        }
      }
      return res;
    }
  
    public void helper(int i, int j, char[][] grid){
      if(i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] == '0') return;
      grid[i][j] = '0';

      helper(i + 1, j, grid);
      helper(i, j + 1, grid);
      helper(i - 1, j, grid);
      helper(i, j - 1, grid);
    }
  }
```
