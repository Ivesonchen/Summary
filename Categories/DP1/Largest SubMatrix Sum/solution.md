# Largest SubMatrix Sum

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 3 - Hard |

## Problem

Given a matrix that contains integers, find the submatrix with the largest sum.

Return the sum of the submatrix.

**Assumptions**

- The given matrix is not null and has size of M * N, where M >= 1 and N >= 1

**Examples**

```text
{ {1, -2, -1, 4},

  {1, -1,  1, 1},

  {0, -1, -1, 1},

  {0,  0,  1, 1} }
```

- the largest submatrix sum is (-1) + 4 + 1 + 1 + (-1) + 1 + 1 + 1 = 7.

## 推荐算法

**枚举较短维度的两条边，把矩形压成连续子数组**

固定上、下边界后，把这几行逐列相加。任意连续几列之和就等于对应矩形的和。下边界每扩一行，只需把这一行加进旧列和，再扫描一次求最大非空连续和。以当前列结尾时，可以从本列开始，也可以接上前一列的最优段。列数更少时改为固定左右边界，减少枚举次数。

令 a 为行列数中的较小者，b 为较大者。时间 O(a²b)，额外空间 O(b)。

## 伪代码

```text
把较短维度当作行，较长维度当作列；最大和先取首格
依次选择每个起始行：
    将所有列和清零
    从起始行开始逐步向下扩展到结束行：
        结尾最大和 ← 0
        逐列处理：
            将结束行本列的值加入该列的列和
            结尾最大和 ← 较大值(本列和, 旧的结尾最大和 + 本列和)
            用结尾最大和更新最大和
返回最大和
```

## Solution

```java
class Solution {
	public int largest(int[][] matrix) {
		int m = matrix.length, n = matrix[0].length;
		boolean byRow = m <= n;
		int rows = Math.min(m, n), cols = Math.max(m, n);
		long best = matrix[0][0];
		for (int start = 0; start < rows; start++) {
			long[] sums = new long[cols];
			for (int end = start; end < rows; end++) {
				long ending = 0;
				for (int j = 0; j < cols; j++) {
					sums[j] += byRow ? matrix[end][j] : matrix[j][end];
					ending = Math.max(sums[j], ending + sums[j]);
					best = Math.max(best, ending);
				}
			}
		}
		return Math.toIntExact(best);
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
对于每一行   generate一个 数组 (长度为matrix的宽)  存储这一行以下 相同 index 的和

for i in (0 ~ m){
   for j in(i ~ m){
     这里面的每组操作 实际上 代表了 0 ~ m 的 范围(i, j) 的排列组合
   }
}
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int largest(int[][] matrix) {
      // Write your solution here
      int m = matrix.length, n = matrix[0].length, result = matrix[0][0];
  
      for(int i = 0; i < m; i++){
        int[] cur = new int[n];
        for(int j = i; j < m; j++){
          for(int k = 0; k < n; k++){
            cur[k] += matrix[j][k];
          }

          //largest subarray sum
          int min = 0, max = cur[0], preSum = 0;
          for(int num : cur){
            preSum += num;
            max = Math.max(max, preSum - min);
            min = Math.min(min, preSum);
          }
          result = Math.max(result, max);
        }
      }
      return result;
    }
  }
```
