# Rotting Oranges

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |
| Source | <https://leetcode.com/problems/rotting-oranges/> |

## Problem

In a given grid, each cell can have one of three values:

the value 0 representing an empty cell; the value 1 representing a fresh orange; the value 2 representing a rotten orange. Every minute, any fresh orange that is adjacent (4-directionally) to a rotten orange becomes rotten.

Return the minimum number of minutes that must elapse until no cell has a fresh orange.  If this is impossible, return -1 instead. https://leetcode.com/problems/rotting-oranges/

## 推荐算法

**从所有腐烂橙子同时出发，按分钟做多源 BFS**

每分钟只能传染到相邻一格。先固定这一层的橙子数，本轮刚腐烂的橙子就要等到下一分钟才能继续传播。发现新鲜橙子时立刻把原格改成 2，多个邻居也只会把它计数一次。队列空了还剩新鲜橙子，就说明它们被空格隔开了。

网格有 m 行 n 列，时间 O(mn)，队列的额外空间 O(mn)。

## 伪代码

```text
若网格没有行，返回 0
把所有值为 2 的格子入队，统计值为 1 的格数 fresh，分钟数 ← 0
当 fresh > 0 且队列不空：
    记下当前队列长度，本轮只取出这么多个格子
    对每个取出的格子，检查上下左右四个位置：
        若在界内且值为 1，改为 2，fresh 减 1，并入队
    分钟数加 1
若 fresh 为 0，返回分钟数，否则返回 −1
```

## Solution

```java
import java.util.*;

class Solution {
    private record Cell(int row, int col) {}

    public int orangesRotting(int[][] grid) {
        if (grid.length == 0) return 0;
        int m = grid.length, n = grid[0].length;
        Queue<Cell> queue = new ArrayDeque<>();
        int fresh = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 2) queue.add(new Cell(r, c));
                if (grid[r][c] == 1) fresh++;
            }
        }
        int minutes = 0;
        int[] dir = {-1, 0, 1, 0, -1};
        while (fresh > 0 && !queue.isEmpty()) {
            for (int left = queue.size(); left > 0; left--) {
                Cell p = queue.remove();
                for (int d = 0; d < 4; d++) {
                    int r = p.row + dir[d], c = p.col + dir[d + 1];
                    if (r < 0 || r >= m || c < 0 || c >= n || grid[r][c] != 1) continue;
                    grid[r][c] = 2;
                    fresh--;
                    queue.add(new Cell(r, c));
                }
            }
            minutes++;
        }
        return fresh == 0 ? minutes : -1;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public int orangesRotting(int[][] grid) {
        if(grid == null || grid.length == 0) return 0;
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int count_fresh = 0;
        //Put the position of all rotten oranges in queue
        //count the number of fresh oranges
        for(int i = 0 ; i < rows ; i++) {
            for(int j = 0 ; j < cols ; j++) {
                if(grid[i][j] == 2) {
                    queue.offer(new int[]{i , j});
                } else if(grid[i][j] == 1) {
                    count_fresh++;
                }
            }
        }
        //if count of fresh oranges is zero --> return 0 
        if(count_fresh == 0) return 0;
        int count = 0;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        //bfs starting from initially rotten oranges
        while(!queue.isEmpty()) {
            ++count;
            int size = queue.size();
            for(int i = 0 ; i < size ; i++) {
                int[] point = queue.poll();
                for(int dir[] : dirs) {
                    int x = point[0] + dir[0];
                    int y = point[1] + dir[1];
                    //if x or y is out of bound
                    //or the orange at (x , y) is already rotten
                    //or the cell at (x , y) is empty
                        //we do nothing
                    if(x < 0 || y < 0 || x >= rows || y >= cols || grid[x][y] == 0 || grid[x][y] == 2) continue;
                    //mark the orange at (x , y) as rotten
                    grid[x][y] = 2;
                    //put the new rotten orange at (x , y) in queue
                    queue.offer(new int[]{x , y});
                    //decrease the count of fresh oranges by 1
                    count_fresh--;
                }
            }
        }
        return count_fresh == 0 ? count-1 : -1;
    }
}
```
