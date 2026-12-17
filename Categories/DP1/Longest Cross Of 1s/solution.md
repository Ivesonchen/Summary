# Longest Cross Of 1s

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 3 - Hard |

## Problem

Given a matrix that contains only 1s and 0s, find the largest cross which contains only 1s, with the same arm lengths and the four arms joining at the central point.

Return the arm length of the largest cross.

**Assumptions**

- The given matrix is not null, has size of N * M, N >= 0 and M >= 0.

**Examples**

```text
{ {0, 0, 0, 0},

  {1, 1, 1, 1},

  {0, 1, 1, 1},

  {1, 0, 1, 1} }
```

- the largest cross of 1s has arm length 2.

## 推荐算法

**正反两遍扫描，取十字四个方向的最短连续长度**

把每个 1 当作中心，臂长包括中心本身。四条臂要等长，因此最短的一条决定这个中心能形成的最大十字。按行正向扫描可先得到向左、向上的连续长度，反向扫描再补齐向右、向下的长度。每个方向遇到 0 或边界都从零重新计数。

矩阵有 m 行、n 列。时间 O(mn)，额外空间 O(mn)，每格只保存向左和向上两者中的较小值。

## 伪代码

```text
若矩阵为空，返回 0；各列的纵向计数和最长臂长初值为 0
从上到下逐行处理，每行从左到右且横向计数从 0 开始：
    遇 1 就把横向和本列纵向计数各加一，遇 0 就把两者清零
    在当前格记下两项计数的较小值
把所有纵向计数清零
从下到上逐行处理，每行从右到左且横向计数从 0 开始：
    同样更新横向和本列纵向计数
    当前臂长 ← 两项新计数和本格原记录中的最小值
    用当前臂长更新最长臂长
返回最长臂长
```

## Solution

```java
import java.util.Arrays;

class Solution {
	public int largest(int[][] matrix) {
		if (matrix.length == 0 || matrix[0].length == 0) return 0;
		int m = matrix.length, n = matrix[0].length;
		int[][] limit = new int[m][n];
		int[] vertical = new int[n];
		for (int i = 0; i < m; i++) {
			int left = 0;
			for (int j = 0; j < n; j++) {
				if (matrix[i][j] == 1) {
					left++;
					vertical[j]++;
				} else {
					left = vertical[j] = 0;
				}
				limit[i][j] = Math.min(left, vertical[j]);
			}
		}
		Arrays.fill(vertical, 0);
		int best = 0;
		for (int i = m - 1; i >= 0; i--) {
			int right = 0;
			for (int j = n - 1; j >= 0; j--) {
				if (matrix[i][j] == 1) {
					right++;
					vertical[j]++;
				} else {
					right = vertical[j] = 0;
				}
				int arm = Math.min(limit[i][j], Math.min(right, vertical[j]));
				best = Math.max(best, arm);
			}
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
为了获得最大的十字形，我们可以预处理matrix，生成四个dp table，dp[r][c] 分别表示到点 [r, c] 为止，来自左右上下四个方向的连续 1 的长度。
```

如此一来，为了获得最大十字，我们只需要检查每个点的左右上下四个方向连续 1 的长度，取四个长度的最小值作为当前位置十字的arm length; 时间复杂度: O(5n^2);

### 原始代码（仅供对照）

```java
public class Solution {
    public int largest(int[][] matrix) {
      // Write your solution here
      int R = matrix.length, C = matrix[0].length;
  
      int[][] leftRight = new int[R][C];
      int[][] rightLeft = new int[R][C];
      int[][] topDown = new int[R][C];
      int[][] downTop = new int[R][C];
  
      for(int i = 0; i < R; i++){
        for(int j = 0; j < C; j++){
          if(j == 0){
            leftRight[i][j] = matrix[i][j];
          } else {
            leftRight[i][j] = matrix[i][j] == 1 ? leftRight[i][j - 1] + 1 : 0;
          }
        }
      }
  
      for(int i = 0; i < R; i++){
        for(int j = C - 1; j >= 0; j--){
          if(j == C - 1){
            rightLeft[i][j] = matrix[i][j];
          } else {
            rightLeft[i][j] = matrix[i][j] == 1 ? rightLeft[i][j + 1] + 1 : 0;
          }
        }
      }
  
      for(int i = 0; i < R; i++){
        for(int j = 0; j < C; j++){
          if(i == 0){
            topDown[i][j] = matrix[i][j];
          } else {
            topDown[i][j] = matrix[i][j] == 1 ? topDown[i - 1][j] + 1 : 0;
          }
        }
      }
      
      for(int i = R - 1; i >= 0; i--){
        for(int j = 0; j < C; j++){
          if(i == R - 1){
            downTop[i][j] = matrix[i][j];
          } else {
            downTop[i][j] = matrix[i][j] == 1 ? downTop[i + 1][j] + 1 : 0;
          }
        }
      }
  
      int res = 0;
      for(int i = 0; i < R; i++){
        for(int j = 0; j < C; j++){
          int armLength = Math.min(Math.min(leftRight[i][j], rightLeft[i][j]), Math.min(topDown[i][j], downTop[i][j]));
          res = Math.max(res, armLength);
        }
      }
      return res;
    }
  }
```
