# Max Water Trapped II

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/trapping-rain-water-ii/> |

## Problem

Given a non-negative integer 2D array representing the heights of bars in a matrix. Suppose each bar has length and width of 1. Find the largest amount of water that can be trapped in the matrix. The water can flow into a neighboring bar if the neighboring bar's height is smaller than the water's height. Each bar has 4 neighboring bars to the left, right, up and down side.

**Assumptions**

- The given matrix is not null and has size of M * N, where M > 0 and N > 0, all the values are non-negative integers in the matrix.

**Examples**

```text
{ { 2, 3, 4, 2 },

  { 3, 1, 2, 3 },

  { 4, 3, 5, 4 } }
```

- the amount of water can be trapped is 3,

- at position (1, 1) there is 2 units of water trapped,

- at position (1, 2) there is 1 unit of water trapped.

- https://leetcode.com/problems/trapping-rain-water-ii/

## 推荐算法

**从外边界开始，用最小堆按最低泄水高度向内扩展**

沿任一路径向外排水，水位至少要达到沿途的最高地面。把所有通向边界的路径作比较，最低的这个门槛决定了蓄水量。先取堆中水位最低的边界 p，未访问邻格的水位就是 p 的水位与自身地面高度的较大值。后来出堆的边界不会更低，所以第一次入堆就能结算水量。

m 行 n 列，每格只入堆一次，时间 O(mn log(mn+1))，堆和标记表占 O(mn) 额外空间。

## 伪代码

```text
把所有边界格各标记一次，以地面高度作水位放入最小堆，水量 ← 0
当堆不空：
    取出水位最低的格子 p
    对 p 的每个界内且未访问的四邻格 q：
        标记 q，水位 ← max(p 的水位, q 的地面高度)
        水量加上 水位 − q 的地面高度
        把 q 和它的水位放入堆
返回累计水量
```

## Solution

```java
import java.util.*;

class Solution {
    private record Cell(int row, int col, int level) {}

    public int maxTrapped(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        PriorityQueue<Cell> heap = new PriorityQueue<>(Comparator.comparingInt(Cell::level));
        boolean[][] seen = new boolean[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (r == 0 || r == m - 1 || c == 0 || c == n - 1) {
                    seen[r][c] = true;
                    heap.add(new Cell(r, c, matrix[r][c]));
                }
            }
        }
        long water = 0;
        int[] dir = {-1, 0, 1, 0, -1};
        while (!heap.isEmpty()) {
            Cell p = heap.remove();
            for (int d = 0; d < 4; d++) {
                int r = p.row + dir[d], c = p.col + dir[d + 1];
                if (r < 0 || r >= m || c < 0 || c >= n || seen[r][c]) continue;
                seen[r][c] = true;
                int level = Math.max(p.level, matrix[r][c]);
                water += level - matrix[r][c];
                heap.add(new Cell(r, c, level));
            }
        }
        return Math.toIntExact(water);
    }
}
```

## 原有笔记与解法

### 原始笔记

从周围一圈 然后找最低的地方 往里面 延伸 遇到更低点的时候 记录trapped water

### 原始代码（仅供对照）

```java
public class Solution {
    public int maxTrapped(int[][] matrix) {
      // Write your solution here
      if(matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
  
      PriorityQueue<Point> queue = new PriorityQueue<>(new Comparator<Point>(){
        public int compare(Point a, Point b){
          return a.height - b.height;
        }
      }); // 按照每个点的height排序
  
      int m = matrix.length;
      int n = matrix[0].length;
      boolean[][] visited = new boolean[m][n];

      // Initially, add all the Cells which are on borders to the queue.    左右墙
      for(int i = 0; i < m; i++){
        visited[i][0] = true;
        visited[i][n - 1] = true;
        queue.offer(new Point(i, 0, matrix[i][0]));
        queue.offer(new Point(i, n - 1, matrix[i][n - 1]));
      }
      for(int i = 0; i < n; i++){                                           // 上下墙
        visited[0][i] = true;
        visited[m - 1][i] = true;
        queue.offer(new Point(0, i, matrix[0][i]));
        queue.offer(new Point(m - 1, i, matrix[m - 1][i]));
      }
  
      // from the borders, pick the shortest cell visited and check its neighbors:
      // if the neighbor is shorter, collect the water it can trap and update its height as its height plus the water trapped
      // add all its neighbors to the queue.
      int[][] dirs = new int[][]{{-1, 0}, {1,0}, {0,-1}, {0,1}};
      int res = 0;
      while(!queue.isEmpty()){
        Point point = queue.poll();
        for(int[] dir : dirs){
          int row = point.row + dir[0];
          int col = point.col + dir[1];
          if(row >= 0 && row < m && col >= 0 && col < n && !visited[row][col]){
            visited[row][col] = true;
            res += Math.max(0, point.height - matrix[row][col]);       // 以墙的高度 减 新的一步的高度
            queue.offer(new Point(row, col, Math.max(matrix[row][col], point.height)));     // 将新的一步的高度 设置为墙的高度
          }
        }
      }
      return res;
    }
  }
  
  class Point{
    int row;
    int col;
    int height;
  
    public Point(int row, int col, int height){
      this.row = row;
      this.col = col;
      this.height = height;
    }
  }
```
