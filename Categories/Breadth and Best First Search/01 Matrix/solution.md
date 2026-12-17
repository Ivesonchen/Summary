# 01 Matrix

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |

## Problem

01 Matrix (Distance to Nearest Zero)

Given an m x n binary matrix mat, return the distance of the nearest 0 for each cell. The distance between two adjacent cells is 1.

```text
Example: mat = [[0,0,0],[0,1,0],[1,1,1]] -> [[0,0,0],[0,1,0],[1,2,1]]
```

## 推荐算法

**用一张距离表记录从所有 0 出发的 BFS 层数**

每条相邻边的长度都是 1。先把所有 0 放进队列，第一次从距离 d 的格子走到某格时，它离最近的 0 就是 d+1 步。用 −1 表示未到达，既能防止重复入队，又不用修改原矩阵。若没有 0，整张距离表保留 −1。

时间 O(mn)，队列的额外空间 O(mn)，返回的距离表也占 O(mn) 空间。

## 伪代码

```text
按输入形状新建距离表，若没有行则返回空表
扫描每个格子：
    若值是 0，距离置 0 并入队，否则距离置 −1
只要还有位置待扩展：
    从队首取出 p，遍历它在界内的上下左右邻格 q
        如果距离[q] 为 −1：
            距离[q] ← 距离[p] + 1，把 q 加入队尾
返回距离表
```

## Solution

```java
import java.util.*;

class Solution {
    private record Cell(int row, int col) {}

    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length, n = m == 0 ? 0 : mat[0].length;
        int[][] dist = new int[m][n];
        Queue<Cell> queue = new ArrayDeque<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (mat[r][c] == 0) {
                    queue.add(new Cell(r, c));
                } else {
                    dist[r][c] = -1;
                }
            }
        }
        int[] dir = {1, 0, -1, 0, 1};
        while (!queue.isEmpty()) {
            Cell p = queue.remove();
            for (int d = 0; d < 4; d++) {
                int r = p.row + dir[d], c = p.col + dir[d + 1];
                if (r < 0 || r >= m || c < 0 || c >= n || dist[r][c] != -1) continue;
                dist[r][c] = dist[p.row][p.col] + 1;
                queue.add(new Cell(r, c));
            }
        }
        return dist;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：多源 BFS。把所有 0 一次性全部塞进队列作为第 0 层， 然后整体向外扩散一圈就是距离 +1。这等价于同时从每个 0 出发做 BFS， 每个格子第一次被访问到时拿到的就是它到最近 0 的距离。 比"对每个 1 单独跑一次 BFS"（O((mn)^2)）快得多。 用 -1 标记"尚未访问"，省掉额外的 visited 数组。

Time  O(m * n) - every cell enters the queue once. Space O(m * n)

### 原始代码（仅供对照）

```java
public class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[][] distances = new int[rows][cols];
        Queue<int[]> queue = new LinkedList<>();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (mat[row][col] == 0) {
                    distances[row][col] = 0;
                    queue.offer(new int[] { row, col });
                } else {
                    distances[row][col] = -1;
                }
            }
        }

        int[][] directions = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] direction : directions) {
                int nextRow = cell[0] + direction[0];
                int nextCol = cell[1] + direction[1];

                boolean insideGrid = nextRow >= 0 && nextRow < rows && nextCol >= 0 && nextCol < cols;
                if (insideGrid && distances[nextRow][nextCol] == -1) {
                    distances[nextRow][nextCol] = distances[cell[0]][cell[1]] + 1;
                    queue.offer(new int[] { nextRow, nextCol });
                }
            }
        }

        return distances;
    }
}
```
