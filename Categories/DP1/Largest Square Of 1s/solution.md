# Largest Square Of 1s

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 3 - Hard |
| Source | <https://leetcode.com/problems/maximal-square/solution/> |

## Problem

Determine the largest square of 1s in a binary matrix (a binary matrix only contains 0 and 1), return the length of the largest square.

**Assumptions**

- The given matrix is not null and guaranteed to be of size N * N, N >= 0

**Examples**

```text
{ {0, 0, 0, 0},

  {1, 1, 1, 1},

  {0, 1, 1, 1},

  {1, 0, 1, 1}}
```

- the largest square of 1s has length of 2 https://leetcode.com/problems/maximal-square/solution/

## 推荐算法

**固定正方形右下角，检查上、左和左上三个邻格**

每格记录以它为右下角的全 1 正方形最大边长。当前格为 0 时边长只能是 0。若它为 1，要得到边长 `k+1`，三个邻格的边长都必须至少是 k。反过来，这三个小正方形加上当前格恰好覆盖大正方形。因此取三个边长的最小值加一。逐行向右更新时，先保存旧的上方值，供下一列作左上角。

对 n 阶方阵，时间 O(n²)，额外空间 O(n)。返回边长，不是面积。

## 伪代码

```text
空矩阵返回 0；用一行全 0 表示上边界，最左边也补一个 0
最长边长 ← 0
从上到下处理每一行，先令左上值为 0：
    从左到右访问列 j：
        上方值 ← 原边长[j]
        若本格是 0，令边长[j] 为 0
        否则边长[j] ← 1 + 最小值(上方值, 边长[j−1], 左上值)
        用边长[j] 更新最长边长，把左上值改为刚保存的上方值
返回最长边长
```

## Solution

```java
class Solution {
	public int largest(int[][] matrix) {
		if (matrix.length == 0) return 0;
		int[] side = new int[matrix[0].length + 1];
		int best = 0;
		for (int[] row : matrix) {
			int diagonal = 0;
			for (int j = 1; j < side.length; j++) {
				int above = side[j];
				if (row[j - 1] == 0) {
					side[j] = 0;
				} else {
					side[j] = 1 + Math.min(above, Math.min(side[j - 1], diagonal));
				}
				best = Math.max(best, side[j]);
				diagonal = above;
			}
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int largest(int[][] matrix) {
      // Write your solution here
  
      int row = matrix.length;
      int col = matrix[0].length;
  
      int[][] dp = new int[row + 1][col + 1];
      int result = 0;
  
      for(int i = 1; i <= row; i++){
        for(int j = 1; j <= col; j++){
          if(matrix[i - 1][j - 1] == 1){
            dp[i][j] = Math.min(dp[i - 1][j - 1], Math.min(dp[i][j - 1], dp[i - 1][j])) + 1;
            result = Math.max(dp[i][j], result);
          }
        }
      }
      return result;
    }
}
```
