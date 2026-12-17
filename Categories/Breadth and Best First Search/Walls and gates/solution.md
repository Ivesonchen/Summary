# Walls and gates

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |
| Group | 1 - Basic |

## Problem

You are given a m x n 2D grid initialized with these three possible values.

-1 - A wall or an obstacle. 0 - A gate. INF - Infinity means an empty room. We use the value 231 - 1 = 2147483647 to represent INF as you may assume that the distance to a gate is less than 2147483647. Fill each empty room with the distance to its nearest gate. If it is impossible to reach a gate, it should be filled with INF.

For example, given the 2D grid:

INF  -1  0  INF INF INF INF  -1 INF  -1 INF  -1

```text
  0  -1 INF INF
```

After running your function, the 2D grid should be:

```text
  3  -1   0   1
  2   2   1  -1
  1  -1   2  -1
  0  -1   3   4
```

## 推荐算法

**把所有门作为第 0 层，向空房间扩展**

从房间走到门和从门走到房间的距离相同。所有门一起做广度优先搜索，最早进入某房间的一定是最近的门。只给值为 INF 的房间写距离，写完就算访问过了。墙、门和到不了的房间都保持原值。

时间 O(mn)，队列最坏占用 O(mn) 额外空间，距离直接写回 m 行 n 列的输入。

## 伪代码

```text
若没有行，直接返回原矩阵
遍历房间，把所有值为 0 的门入队
当队列不空：
    取出位置 p
    对 p 的每个界内四邻格 q：
        若 q 的值不是 INF，跳过
        房间[q] ← 房间[p] + 1
        把 q 入队
返回更新后的原矩阵
```

## Solution

```java
import java.util.*;

class Solution {
    private record Room(int row, int col) {}

    public int[][] wallsAndGates(int[][] rooms) {
        if (rooms.length == 0) return rooms;
        int m = rooms.length, n = rooms[0].length;
        Queue<Room> queue = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (rooms[r][c] == 0) queue.add(new Room(r, c));
            }
        }
        int[] dir = {0, 1, 0, -1, 0};
        while (!queue.isEmpty()) {
            Room p = queue.remove();
            for (int d = 0; d < 4; d++) {
                int r = p.row + dir[d], c = p.col + dir[d + 1];
                if (r < 0 || r >= m || c < 0 || c >= n) continue;
                if (rooms[r][c] != Integer.MAX_VALUE) continue;
                rooms[r][c] = rooms[p.row][p.col] + 1;
                queue.add(new Room(r, c));
            }
        }
        return rooms;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[][] wallsAndGates(int[][] rooms) {
      // Write your solution here
      Queue<Point> queue = new LinkedList<>();
      if(rooms.length == 0 || rooms[0].length == 0) return rooms;
      int m = rooms.length;
      int n = rooms[0].length;
  
      for(int row = 0; row < rooms.length; row++){
        for(int col = 0; col < rooms[row].length; col++){
          if(rooms[row][col] == 0){
            queue.offer(new Point(row, col, 0));
          }
        }
      }
      while(!queue.isEmpty()){
        Point point = queue.poll();
        int r = point.row;
        int c = point.col;
        int d = point.distance;
        if(r < 0 || r >= m || c < 0 || c >= n || (rooms[r][c] != Integer.MAX_VALUE && d != 0)) continue;
        // 超越边界 或者 在扩展过程中间(非 入口) 遇到不是空位的格子
  
        rooms[r][c] = Math.min(rooms[r][c], d);
  
        queue.add(new Point(r + 1, c, d + 1));
        queue.add(new Point(r, c + 1, d + 1));
        queue.add(new Point(r - 1, c, d + 1));
        queue.add(new Point(r, c - 1, d + 1));
      }
      return rooms;
    }
  }
  
  class Point{
    int row;
    int col;
    int distance;
  
    public Point(int row, int col, int distance){
      this.row = row;
      this.col = col;
      this.distance = distance;
    }
  }
```
