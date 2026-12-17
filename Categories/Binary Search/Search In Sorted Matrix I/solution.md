# Search In Sorted Matrix I

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 2 - Medium |

## Problem

Given a 2D matrix that contains integers only, which each row is sorted in an ascending order. The first element of next row is larger than (or equal to) the last element of previous row.

```text
Given a target number, returning the position that the target locates within the matrix. If the target number does not exist in the matrix, return {-1, -1}.
```

**Assumptions**

- The given matrix is not null, and has size of N * M, where N >= 0 and M >= 0.

**Examples**

```text
matrix = { {1, 2, 3}, {4, 5, 7}, {8, 9, 10} }

target = 7, return {1, 2}

target = 6, return {-1, -1} to represent the target number does not exist in the matrix.
```

## 推荐算法

**把按行有序的矩阵看成一维数组做二分**

下一行的首元素不小于上一行的末元素，所以按行读出的序列整体有序。用一维下标除以列数，商是行号，余数是列号。无需复制矩阵，计算总长度时先转成 long。

m 行、n 列，时间 O(log(mn + 1))，额外空间 O(1)。

## 伪代码

```text
若没有行或没有列，返回 [-1, -1]
把一维下标范围设为 [0, 行数 × 列数 − 1]
当范围非空时，取中点 p：
	用 p 除以列数的商和余数定位行、列
	若该格等于目标，返回 [行, 列]
	若该格较小，从 p + 1 继续找，否则查到 p − 1 为止
找不到时返回 [-1, -1]
```

## Solution

```java
class Solution {
	public int[] search(int[][] matrix, int target) {
		if (matrix.length == 0 || matrix[0].length == 0) return new int[]{-1, -1};
		int cols = matrix[0].length;
		long lo = 0, hi = (long) matrix.length * cols - 1;
		while (lo <= hi) {
			long mid = lo + (hi - lo) / 2;
			int row = (int) (mid / cols);
			int col = (int) (mid % cols);
			int value = matrix[row][col];
			if (value == target) return new int[]{row, col};
			if (value < target) lo = mid + 1;
			else hi = mid - 1;
		}
		return new int[]{-1, -1};
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] search(int[][] matrix, int target) {
      // Write your solution here
      int N = matrix.length;
      int M = matrix[0].length;
      if(M == 0 && N == 0) return new int[]{-1, -1};
      int start = 0;
      int end = M * N - 1;
  
      while(start <= end){
        int mid = start + (end - start) / 2;
  
        int x = mid / M;
        int y = mid % M;
  
        if(matrix[x][y] == target){
          return new int[]{x, y};
        } else if(matrix[x][y] < target){
          start = mid + 1;
        } else {
          end = mid - 1;
        }
      }
  
      return new int[]{-1 , -1};
    }
  }
```
