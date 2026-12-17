# Minimum Path Sum

| Field | Value |
| --- | --- |
| Category | DP1 |

## Problem

Given an m x n grid filled with non-negative numbers, find a path from the top left to the bottom right which minimises the sum of all numbers along the path. You can only move either down or right at any point in time.

```text
Example: grid = [[1,3,1],[1,5,1],[4,2,1]] -> 7  (1 -> 3 -> 1 -> 1 -> 1)
```

## 推荐算法

**用一行数组保存到各列的最小路径和**

起点本身也要计入路径和。首行只能从左边走来，首列只能从上面走来。其他格子比较上方和左方的最小路径和，取较小者再加本格的数。因为两条路线接下来都处于同一格，就没有必要保留较贵的路线。按行从左向右更新，能同时读到上一行和本行所需的值。

网格有 m 行、n 列。时间 O(mn)，额外空间 O(n)，不修改输入。

## 伪代码

```text
如果网格没有行或列，返回 0
从起点向右累加首行的数，得到首行各列的最小路径和
依次处理剩下的每一行 i：
    首列路径和加上当前行首格的数
    从第二列向右处理每个位置 j：
        上方 ← 原路径和[j]，左方 ← 已更新的路径和[j−1]
        路径和[j] ← 较小值(上方, 左方) + grid[i][j]
返回右下角的路径和
```

## Solution

```java
class Solution {
	public int minPathSum(int[][] grid) {
		if (grid.length == 0 || grid[0].length == 0) return 0;
		int n = grid[0].length;
		long[] cost = new long[n];
		cost[0] = grid[0][0];
		for (int j = 1; j < n; j++) {
			cost[j] = cost[j - 1] + grid[0][j];
		}
		for (int i = 1; i < grid.length; i++) {
			cost[0] += grid[i][0];
			for (int j = 1; j < n; j++) {
				cost[j] = Math.min(cost[j], cost[j - 1]) + grid[i][j];
			}
		}
		return Math.toIntExact(cost[n - 1]);
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：二维网格 DP。

```text
状态：minSum[row][col] = 从起点走到 (row, col) 的最小路径和。
转移：minSum[row][col] = grid[row][col] + min(上面, 左边)。
```

因为只能向下或向右，任何一格只可能从上方或左方到达，所以转移是完备的。 第一行只能从左边来，第一列只能从上面来，作为边界单独处理。 由于每一行只依赖上一行，用一维滚动数组把空间压到 O(cols)。

Time  O(rows * cols) Space O(cols)

### 原始代码（仅供对照）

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
