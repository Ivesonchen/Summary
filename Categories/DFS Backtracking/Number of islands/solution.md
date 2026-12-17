# Number of islands

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |

## Problem

```text
\
```

Given a 2d grid map of '1's (land) and '0's (water), count the number of islands. An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are all surrounded by water.

## 推荐算法

**用显式栈做深度优先搜索，把整片陆地改成水**

扫描到一个仍为 '1' 的格子，说明找到了未计数的新岛。沿四个方向把连通的陆地全部压栈处理，斜角接触不相连。压栈时就在原图把 '1' 改成 '0'，这次访问对整次统计都有效，退栈时不能恢复。显式栈也避免了狭长岛屿造成的深递归。

每格最多压栈一次，时间 O(mn)，最坏栈空间 O(mn)。算法会修改输入网格。

## 伪代码

```text
没有行则返回 0，岛数从 0 开始
依次查看网格每个位置：
    遇到 '1' 时，岛数加 1，把它改成 '0' 后压栈
    只要栈不空：
        弹出一格，沿上下左右找邻格
            对仍为 '1' 的界内邻格，先改成 '0' 再压栈
遍历结束，返回岛数
```

## Solution

```java
import java.util.*;

class Solution {
    private record Cell(int row, int col) {}

    public int numIslands(char[][] grid) {
        if (grid.length == 0) return 0;
        int m = grid.length, n = grid[0].length, count = 0;
        Deque<Cell> stack = new ArrayDeque<>();
        int[] dir = {1, 0, -1, 0, 1};
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] != '1') continue;
                count++;
                grid[i][j] = '0';
                stack.push(new Cell(i, j));
                while (!stack.isEmpty()) {
                    Cell p = stack.pop();
                    for (int d = 0; d < 4; d++) {
                        int r = p.row + dir[d], c = p.col + dir[d + 1];
                        if (r < 0 || r >= m || c < 0 || c >= n || grid[r][c] != '1') continue;
                        grid[r][c] = '0';
                        stack.push(new Cell(r, c));
                    }
                }
            }
        }
        return count;
    }
}
```

## 原有笔记与解法

### 原始笔记

**Input**

- 11110
- 11010
- 11000
- 00000

- Output: 1

### 原始代码（仅供对照）

```java
class Solution {
    public int numIslands(char[][] grid) {
        int res = 0;
        int m = grid.length;
        if(m == 0) return 0;
        int n = grid[0].length;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == '1'){
                    dfs(grid, i, j, m, n);
                    res++;
                }
            }
        }
        return res;
    }
    
    // dfs 感觉很像滴水 晕染
    private void dfs(char[][] grid, int i, int j, int m, int n){
        if(i < 0 || j < 0 || i >= m || j >= n || grid[i][j] == '0' ) return;
        grid[i][j] = '0';
        dfs(grid, i, j + 1, m, n);
        dfs(grid, i, j - 1, m, n);
        dfs(grid, i + 1, j, m, n);
        dfs(grid, i - 1, j, m, n);
    }
}

/**
 * #### DFS
- More or less like a graph problem: visit all nodes connected with the starting node.
- top level 有一个 double for loop, 查看每一个点.
- 每当遇到1, count+1, 然后DFS helper function 把每个跟这个当下island 相关的都Mark成 '0'
- 这样确保每个visited 过得island都被清扫干净
- O(mn) time, visit all nodes
 */
```
