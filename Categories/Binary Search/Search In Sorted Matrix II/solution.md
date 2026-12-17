# Search In Sorted Matrix II

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 2 - Medium |

## Problem

Given a 2D matrix that contains integers only, which each row is sorted in ascending order and each column is also sorted in ascending order.

Given a target number, returning the position that the target locates within the matrix.

```text
If the target number does not exist in the matrix, return {-1, -1}.
```

**Assumptions**

- The given matrix is not null.

**Examples**

```text
matrix = { {1, 2, 3}, {2, 4, 5}, {6, 8, 10} }

target = 5, return {1, 2}

target = 7, return {-1, -1}
```

## 推荐算法

**从右上角出发，每次排除一行或一列**

行和列各自有序，换行后数值却可能变小，不能直接展开二分。在剩余矩形中，右上角是本行最大值，也是本列最小值。它偏小时整行都太小，偏大时整列都太大。

m 行、n 列，时间 O(m + n)，额外空间 O(1)。

## 伪代码

```text
矩阵没有行或没有列时，返回 [-1, -1]
从第一行的最后一列开始
只要还在矩阵内：
	若当前值等于目标，返回当前行号和列号
	若当前值小于目标，下移一行
	否则左移一列
走出矩阵，返回 [-1, -1]
```

## Solution

```java
class Solution {
	public int[] search(int[][] matrix, int target) {
		if (matrix.length == 0 || matrix[0].length == 0) return new int[]{-1, -1};
		int row = 0, col = matrix[0].length - 1;
		while (row < matrix.length && col >= 0) {
			int value = matrix[row][col];
			if (value == target) return new int[]{row, col};
			if (value < target) row++;
			else col--;
		}
		return new int[]{-1, -1};
	}
}
```

## 原有笔记与解法

### 原始笔记

We start search the matrix from top right corner, initialize the current position to top right corner, if the target is greater than the value in current position, then the target can not be in entire row of current position because the row is sorted, if the target is less than the value in current position, then the target can not in the entire column because the column is sorted too. We can rule out one row or one column each time, so the time complexity is O(m+n).

Time O(m + n) Space O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] search(int[][] matrix, int target) {
      // Write your solution here
      if(matrix.length == 0 && matrix[0].length == 0) return new int[]{-1, -1};
  
      int x = 0;
      int y = matrix[0].length - 1;
  
      while(x < matrix.length && y >= 0){
        if(matrix[x][y] == target){
          return new int[]{x, y};
        } else if(matrix[x][y] > target){
          y --;
        } else {
          x ++;
        }
      }
      return new int[]{-1, -1};
    }
  }
```
