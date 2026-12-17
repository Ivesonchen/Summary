# The Maze

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |

## Problem

There is a ball in a maze with empty spaces (represented as 0) and walls (represented as 1). The ball can go through the empty spaces by rolling up, down, left or right, but it won't stop rolling until hitting a wall. When the ball stops, it could choose the next direction.

Given the m x n maze, the ball's start position and the destination,

```text
where start = [startrow, startcol] and destination = [destinationrow, destinationcol],
```

return true if the ball can stop at the destination, otherwise return false.

You may assume that the borders of the maze are all walls (see examples).

## 推荐算法

**只把球能停住的位置作为 BFS 顶点**

球不能在途中转弯。选定方向后，一条边要一直走到墙或边界前的最后一个空格，滚过终点不算到达。每个停点能走出的边只由迷宫决定，与来路无关，所以只需在第一次入队时做永久标记。

m 行 n 列最多有 mn 个停点，每个停点向四方试滚共需 O(m+n) 时间。总时间 O(mn(m+n))，额外空间 O(mn)。

## 伪代码

```text
标记起点并入队
当还有停点待检查：
    取出停点 p，若 p 等于终点，返回真
    依次选择上、下、左、右：
        从 p 出发，只要下一格在界内且为空，就继续向该方向滚
        记下最后停住的格子 q
        若 q 尚未访问，标记 q 并入队
所有停点都试过仍未到达，返回假
```

## Solution

```java
import java.util.*;

class Solution {
    private record Stop(int row, int col) {}

    public boolean hasPath(int[][] maze, int[] start, int[] destination) {
        int m = maze.length, n = maze[0].length;
        boolean[][] seen = new boolean[m][n];
        Queue<Stop> queue = new ArrayDeque<>();
        queue.add(new Stop(start[0], start[1]));
        seen[start[0]][start[1]] = true;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        while (!queue.isEmpty()) {
            Stop p = queue.remove();
            if (p.row == destination[0] && p.col == destination[1]) return true;
            for (int[] d : directions) {
                int r = p.row, c = p.col;
                while (r + d[0] >= 0 && r + d[0] < m && c + d[1] >= 0 && c + d[1] < n
                        && maze[r + d[0]][c + d[1]] == 0) {
                    r += d[0];
                    c += d[1];
                }
                if (!seen[r][c]) {
                    seen[r][c] = true;
                    queue.add(new Stop(r, c));
                }
            }
        }
        return false;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
  int[][] dirs = new int[][] {{1,0}, {0,1}, {-1,0}, {0,-1}};

  public boolean hasPath(int[][] maze, int[] start, int[] destination) {
      int m = maze.length, n = maze[0].length;
      boolean[][] visited = new boolean[m][n];
      // int[] dx = new int[]{0, -1, 0, 1};
      // int[] dy = new int[]{1, 0, -1, 0};
      
      Queue<int[]> queue = new LinkedList<>();
      queue.offer(start);
      visited[start[0]][start[1]] = true;
      
      while (!queue.isEmpty()) {
          int[] curPos = queue.poll();
          if (curPos[0] == destination[0] && curPos[1] == destination[1]) {
              return true;
          }
          // try four direction until it hits the wall
          for (int[] dir : dirs) {
              int nx = curPos[0], ny = curPos[1];

              while (nx >= 0 && nx < m && ny >= 0 && ny < n && maze[nx][ny] == 0) {
                  nx += dir[0];
                  ny += dir[1];
              }
              
              //back one step
              nx -= dir[0];
              ny -= dir[1];
              
              if (!visited[nx][ny]) {
                  visited[nx][ny] = true;
                  queue.offer(new int[]{nx, ny});
              }
          }
      }
      return false;
  }
}

/**
 * public class Solution {
    int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    private boolean dfs(int[][] maze, int[] current, int[] destination, boolean[][] visited) {
        if (current[0] == destination[0] && current[1] == destination[1]) return true;
        int x = current[0], y = current[1];
        if (x < 0 || y < 0 || x > maze.length || y > maze[0].length || visited[x][y]) return false;
        visited[x][y] = true;
        for (int i = 0; i < directions.length; i++) {
            int xx = x, yy = y;
            while (xx >= 0 && xx < maze.length && yy >= 0 && yy < maze[0].length && maze[xx][yy] == 0) {
                xx += directions[i][0]; yy += directions[i][1];
            }
            if (dfs(maze, new int[]{xx-directions[i][0], yy-directions[i][1]}, destination, visited)) return true;
        }
        return false;
    }

    public boolean hasPath(int[][] maze, int[] start, int[] destination) {
        if (maze.length == 0 || maze[0].length == 0) return false;
        return dfs(maze, start, destination, new boolean[maze.length][maze[0].length]);
    }
}
 */
```
