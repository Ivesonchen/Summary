# Best Meeting Point

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |
| Group | 1 - Basic |
| Source | <https://leetcode.com/problems/best-meeting-point/solution/> |

## Problem

A group of two or more people wants to meet and minimize the total travel distance.
 You are given a 2D grid of values 0 or 1, where each 1 marks the home of someone in the group.
 The distance is calculated using Manhattan Distance, where distance(p1, p2) = |p2.x - p1.x| + |p2.y - p1.y|.

For example, given three people living at (0,0), (0,4), and (2,2):

1 - 0 - 0 - 0 - 1
|   |   |   |   |
0 - 0 - 0 - 0 - 0
|   |   |   |   |
0 - 0 - 1 - 0 - 0
The point (0,2) is an ideal meeting point, as the total travel distance of 2+2+2=6 is minimal. So return 6.
https://leetcode.com/problems/best-meeting-point/solution/

## 推荐算法

**分开统计行、列上的人数，分别找中位数**

曼哈顿距离等于行差和列差的绝对值之和。只看一个方向，把最左和最右的人配成一对，两人之间的任一点都能让这对人的距离和最小。向内继续配对，中位数落在每一对的区间内。这里会面地点可以是住宅，所以行、列各自的中位数能直接组合。

m 行 n 列，时间 O(mn+m+n)，额外空间 O(m+n)，不需要给所有人的坐标排序。

## 伪代码

```text
若没有行，返回 0
扫描网格，每遇到一个 1，就给对应行和列的人数各加 1
计算一条轴的最小距离和(各坐标人数)：
    统计总人数，从小到大累计人数
    累计人数首次达到总人数的一半时，选该坐标作中位数
    返回各坐标的 人数 × 到中位数的距离 之和
把行方向和列方向算出的距离相加并返回
```

## Solution

```java
class Solution {
    public int minTotalDistance(int[][] grid) {
        if (grid.length == 0) return 0;
        long[] rows = new long[grid.length], cols = new long[grid[0].length];
        for (int r = 0; r < rows.length; r++) {
            for (int c = 0; c < cols.length; c++) {
                if (grid[r][c] == 1) {
                    rows[r]++;
                    cols[c]++;
                }
            }
        }
        return Math.toIntExact(distance(rows) + distance(cols));
    }

    private long distance(long[] counts) {
        long total = 0;
        for (long count : counts) total += count;
        long prefix = 0;
        int median = 0;
        for (int i = 0; i < counts.length; i++) {
            prefix += counts[i];
            if (prefix >= (total + 1) / 2) {
                median = i;
                break;
            }
        }
        long sum = 0;
        for (int i = 0; i < counts.length; i++) {
            sum += counts[i] * Math.abs(i - median);
        }
        return sum;
    }
}
```

## 原有笔记与解法

### 原始笔记

Breadth First Search

对于每一个点 进行四个方向的BFS扩展

```text
     这个BFS 没有必要进行 ‘层’ size() 的BFS
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int minTotalDistance(int[][] grid) {
      // Write your solution here
      if(grid.length == 0 || grid[0].length == 0) return 0;
      int minDistance = Integer.MAX_VALUE;
      for(int row = 0; row < grid.length; row++){
        for(int col = 0; col < grid[0].length; col++){
          int distance = search(grid, row, col);
          minDistance = Math.min(distance, minDistance);
        }
      }
      return minDistance;
    }
  
    private int search(int[][] grid, int row, int col){
      Queue<Point> q = new LinkedList<>();
      int m = grid.length;
      int n = grid[0].length;
      boolean[][] visited = new boolean[m][n];
      q.add(new Point(row, col, 0));
      int totalDistance = 0;
  
      while(!q.isEmpty()){
        Point point = q.poll();
        int r = point.row;
        int c = point.col;
        int d = point.distance;
        if(r < 0 || c < 0 || r >= m || c >= n || visited[r][c]) continue;
  
        if(grid[r][c] == 1){
          totalDistance += d;
        }
        visited[r][c] = true;
        q.add(new Point(r + 1, c, d + 1));
        q.add(new Point(r, c + 1, d + 1));
        q.add(new Point(r - 1, c, d + 1));
        q.add(new Point(r, c - 1, d + 1));
      }
      return totalDistance;
    }
  }
  
  class Point {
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
