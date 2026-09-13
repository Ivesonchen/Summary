# Minimum Path Sum

| Field | Value |
| --- | --- |
| Category | DP1 |

## Problem

Given an m x n grid filled with non-negative numbers, find a path from the top left to the bottom right which minimises the sum of all numbers along the path. You can only move either down or right at any point in time.

```text
Example: grid = [[1,3,1],[1,5,1],[4,2,1]] -> 7  (1 -> 3 -> 1 -> 1 -> 1)
```

思路：二维网格 DP。

```text
状态：minSum[row][col] = 从起点走到 (row, col) 的最小路径和。
转移：minSum[row][col] = grid[row][col] + min(上面, 左边)。
```

因为只能向下或向右，任何一格只可能从上方或左方到达，所以转移是完备的。 第一行只能从左边来，第一列只能从上面来，作为边界单独处理。 由于每一行只依赖上一行，用一维滚动数组把空间压到 O(cols)。

Time  O(rows * cols) Space O(cols)

## Solution

```java
public class Solution {
    public int minPathSum(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[] minSumForRow = new int[cols];

        minSumForRow[0] = grid[0][0];
        for (int col = 1; col < cols; col++) {
            minSumForRow[col] = minSumForRow[col - 1] + grid[0][col];
        }

        for (int row = 1; row < rows; row++) {
            minSumForRow[0] += grid[row][0];
            for (int col = 1; col < cols; col++) {
                // minSumForRow[col] still holds the value from the row above.
                minSumForRow[col] = grid[row][col]
                        + Math.min(minSumForRow[col], minSumForRow[col - 1]);
            }
        }

        return minSumForRow[cols - 1];
    }
}
```
