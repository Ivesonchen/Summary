# Shortest path to get food

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |

## Problem

You are starving and you want to eat food as quickly as possible. You want to find the shortest path to arrive at any food cell.

You are given an m x n character matrix, grid, of these different types of cells:

'*' is your location. There is exactly one '*' cell. '#' is a food cell. There may be multiple food cells. 'O' is free space, and you can travel through these cells. 'X' is an obstacle, and you cannot travel through these cells. You can travel to any adjacent cell north, east, south, or west of your current location if there is not an obstacle.

Return the length of the shortest path for you to reach any food cell. If there is no path for you to reach food, return -1.

## 推荐算法

**从星号出发，按步数分层搜索最近的食物**

把非障碍格子连成四方向的无权图。队列的一层正好对应相同的最短步数，第一次取出食物就可以返回，不必预先选定哪一份。起点算 0 步，入队时就标记，避免在空地上来回绕圈。

时间 O(mn)，访问表和队列的额外空间合计 O(mn)。

## 伪代码

```text
找到起点 '*'，标记并入队，步数 ← 0
当队列不空：
    固定本层的格子数，依次取出这些格子：
        若当前格是食物 '#'，返回步数
        遍历当前格的四个邻格：
            跳过界外、障碍 'X' 和已访问的位置
            标记其余邻格并放入下一层
    步数加 1
没有找到食物，返回 −1
```

## Solution

```java
import java.util.*;

class Solution {
    private record Cell(int row, int col) {}

    public int getFood(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        Queue<Cell> queue = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == '*') {
                    seen[r][c] = true;
                    queue.add(new Cell(r, c));
                }
            }
        }
        int[] dir = {-1, 0, 1, 0, -1};
        int steps = 0;
        while (!queue.isEmpty()) {
            for (int left = queue.size(); left > 0; left--) {
                Cell p = queue.remove();
                if (grid[p.row][p.col] == '#') return steps;
                for (int d = 0; d < 4; d++) {
                    int r = p.row + dir[d], c = p.col + dir[d + 1];
                    if (r < 0 || r >= m || c < 0 || c >= n) continue;
                    if (grid[r][c] == 'X' || seen[r][c]) continue;
                    seen[r][c] = true;
                    queue.add(new Cell(r, c));
                }
            }
            steps++;
        }
        return -1;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
  int[][] dirs = new int[][]{{1,0},{0,1},{-1,0},{0,-1}};

  public int getFood(char[][] grid) {
    int m = grid.length;
    int n = grid[0].length;

    Queue<int[]> q = new LinkedList<>();
    q.add(findStart(grid));

    boolean[][] visited = new boolean[m][n];

    int step=0;
    while(!q.isEmpty()) {
      int len = q.size();
      for(int i=0; i < len; i++){
        int[] pos = q.poll();

        int x = pos[0];
        int y = pos[1];

        if(grid[x][y] == '#') return step;

        for(int[] dir: dirs){
          int newX = x + dir[0];
          int newY = y + dir[1];

          if(isValid(grid, newX, newY) && !visited[newX][newY]){
            visited[newX][newY] = true;
            q.offer(new int[]{newX, newY});
          }
        }
      }
      step++;
    }

    return -1;
  }

  private int[] findStart(char[][] grid){
    for(int i=0; i < grid.length; i++){
      for(int j=0; j < grid[0].length; j++){
        if(grid[i][j] == '*'){
          return new int[]{i, j};
        }
      }
    }
    throw new RuntimeException();
  }
  
  // 不出界 不撞墙
  private boolean isValid(char[][] grid, int i, int j){
    return i >= 0 && i < grid.length && j >= 0 && j < grid[0].length && grid[i][j] != 'X';
  }
}
```
