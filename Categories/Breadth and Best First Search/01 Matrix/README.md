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

思路：多源 BFS。把所有 0 一次性全部塞进队列作为第 0 层， 然后整体向外扩散一圈就是距离 +1。这等价于同时从每个 0 出发做 BFS， 每个格子第一次被访问到时拿到的就是它到最近 0 的距离。 比"对每个 1 单独跑一次 BFS"（O((mn)^2)）快得多。 用 -1 标记"尚未访问"，省掉额外的 visited 数组。

Time  O(m * n) - every cell enters the queue once. Space O(m * n)

## Solution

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
