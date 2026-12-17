# Largest X Of 1s

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 3 - Hard |

## Problem

Given a matrix that contains only 1s and 0s, find the largest X shape which contains only 1s, with the same arm lengths and the four arms joining at the central point.

Return the arm length of the largest X shape.

**Assumptions**

- The given matrix is not null, has size of N * M, N >= 0 and M >= 0.

**Examples**

```text
{ {0, 0, 0, 0},

  {1, 1, 1, 1},

  {0, 1, 1, 1},

  {1, 0, 1, 1} }
```

- the largest X of 1s has arm length 2.

## 推荐算法

**沿四个对角方向累计连续的 1**

每个方向的长度都从中心算起。若当前格为 1，向左上的长度就是左上邻格在同方向的长度加一，另外三向同理。遇到 0 或越界时长度为 0。上方的两张表从上往下填，下方的两张表从下往上填，保证依赖的相邻行已算好。四个长度中的最小值才是等长 X 的臂长。

对 m 行 n 列的矩阵，时间 O(mn)，额外空间 O(mn)。

## 伪代码

```text
空矩阵返回 0；四张方向表初值为 0，外圈补 0
从上往下逐行访问所有值为 1 的格子：
    左上长度 ← 左上邻格的左上长度 + 1
    右上长度 ← 右上邻格的右上长度 + 1
最长臂长 ← 0
从下往上逐行访问所有值为 1 的格子：
    左下长度 ← 左下邻格的左下长度 + 1
    右下长度 ← 右下邻格的右下长度 + 1
    取本格四个方向长度的最小值，尝试更新最长臂长
返回最长臂长
```

## Solution

```java
class Solution {
	public int largest(int[][] matrix) {
		if (matrix.length == 0 || matrix[0].length == 0) return 0;
		int m = matrix.length, n = matrix[0].length;
		int[][] nw = new int[m + 2][n + 2];
		int[][] ne = new int[m + 2][n + 2];
		int[][] sw = new int[m + 2][n + 2];
		int[][] se = new int[m + 2][n + 2];
		for (int i = 1; i <= m; i++) {
			for (int j = 1; j <= n; j++) {
				if (matrix[i - 1][j - 1] == 0) continue;
				nw[i][j] = nw[i - 1][j - 1] + 1;
				ne[i][j] = ne[i - 1][j + 1] + 1;
			}
		}
		int best = 0;
		for (int i = m; i >= 1; i--) {
			for (int j = 1; j <= n; j++) {
				if (matrix[i - 1][j - 1] == 0) continue;
				sw[i][j] = sw[i + 1][j - 1] + 1;
				se[i][j] = se[i + 1][j + 1] + 1;
				int upper = Math.min(nw[i][j], ne[i][j]);
				int lower = Math.min(sw[i][j], se[i][j]);
				best = Math.max(best, Math.min(upper, lower));
			}
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始笔记

similar to Longest Cross Of 1s

### 原始代码（仅供对照）

```java
public class Solution {
    public int largest(int[][] matrix) {
      // Write your solution here	
      if(matrix==null || matrix.length==0) return 0;
  
      int rows=matrix.length, cols=matrix[0].length;
      int[][] leftdown2rightup = new int[rows][cols];
      int[][] rightup2leftdown = new int[rows][cols];
      int[][] leftup2rightdown = new int[rows][cols];
      int[][] rightdown2leftup = new int[rows][cols];
  
      int result=0;
      for(int i=0; i<rows; i++) {
        Arrays.fill(leftdown2rightup[i], 0);
        Arrays.fill(rightup2leftdown[i], 0);
        Arrays.fill(leftup2rightdown[i], 0);
        Arrays.fill(rightdown2leftup[i], 0);
      }
      for(int i=rows-1; i>=0; i--) {
        for(int j=cols-1; j>=0; j--) {
          if(j==0 || i==rows-1) {
            leftdown2rightup[i][j] = matrix[i][j];
          }
          else if(matrix[i][j]==1){
            leftdown2rightup[i][j] = leftdown2rightup[i+1][j-1]+1;
          }
        }
      }
      for(int i=0; i<rows; i++) {
        for(int j=cols-1; j>=0; j--) {
          if(i==0 || j==cols-1) {
            rightup2leftdown[i][j] = matrix[i][j];
          }
          else if(matrix[i][j]==1) {
            rightup2leftdown[i][j] = rightup2leftdown[i-1][j+1]+1;
          }
        }
      }
      for(int i=0; i<rows; i++) {
        for(int j=0; j<cols; j++) {
          if(i==0 || j==0) {
            leftup2rightdown[i][j] = matrix[i][j];
          }
          else if(matrix[i][j]==1) {
            leftup2rightdown[i][j] = leftup2rightdown[i-1][j-1]+1;
          }
        }
      }
      for(int i=rows-1; i>=0; i--) {
        for(int j=cols-1; j>=0; j--) {
          if(j==cols-1 || i==rows-1) {
            rightdown2leftup[i][j]=matrix[i][j];
          }
          else if(matrix[i][j]==1) {
            rightdown2leftup[i][j]=rightdown2leftup[i+1][j+1]+1;
          }
        }
      }
      for(int i=0; i<rows; i++) {
        for(int j=0; j<cols; j++) {
          result=Math.max(result, Math.min(Math.min(leftdown2rightup[i][j], rightup2leftdown[i][j]), Math.min(leftup2rightdown[i][j], rightdown2leftup[i][j])));
        }
      }
      return result;
    }
  }
```
