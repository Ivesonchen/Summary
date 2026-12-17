# Set Matrix Zeroes

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 2 - Medium |

## Problem

Given a m x n matrix, if an element is 0, set its entire row and column to 0.

E.g.

```text
Input: Matrix =  [[1, 1, 1, 1, 0],
                  [0, 1, 1, 0, 1],
                  [1, 1, 1, 0, 1],
                  [1, 1, 1, 1, 1]]

Output: Matrix = [[0, 0, 0, 0, 0],
                  [0, 0, 0, 0, 0],
                  [0, 0, 0, 0, 0],
                  [0, 1, 1, 0, 0]]
```

## 推荐算法

**借首行和首列标记待清零的列与行**

发现零就立即清空整行整列，会让新写的零继续触发清空。改为先用每行的首格和每列的首格做标记，再统一处理内部元素。首行和首列共用左上角，必须先分别记住它们原来是否有零。

时间 O(mn)，额外空间 O(1)，只需两个布尔标记和扫描下标。

## 伪代码

```text
如果没有行或列，直接结束
分别记下首行和首列原来是否有零
扫描首行首列以外的每个格子：
    若为零，把本行首格和本列首格都标成零
再次扫描内部格子：
    若本行或本列的首格为零，就把当前格清零
若首行原来有零，清空首行
若首列原来有零，清空首列
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public void setZero(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) return;
        int m = matrix.length, n = matrix[0].length;
        boolean firstRow = false, firstCol = false;
        for (int x : matrix[0]) {
            if (x == 0) firstRow = true;
        }
        for (int[] row : matrix) {
            if (row[0] == 0) firstCol = true;
        }
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                if (matrix[r][c] == 0) {
                    matrix[r][0] = 0;
                    matrix[0][c] = 0;
                }
            }
        }
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n; c++) {
                if (matrix[r][0] == 0 || matrix[0][c] == 0) matrix[r][c] = 0;
            }
        }
        if (firstRow) Arrays.fill(matrix[0], 0);
        if (firstCol) {
            for (int[] row : matrix) row[0] = 0;
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

循环一遍 maintain 两个 flag 数组 但凡遇到一个0 标记 对应的行和列 flag 数组

```text
    然后 横竖循环 把对应 flag位置 为1的 行和列 set 为 0
    time : O(m*n) space : O(m + n)
```

### 原始代码（仅供对照）

```java
public class Solution {
    public void setZero(int[][] matrix) {
      // Write your solution here
      
      if(matrix.length == 0) return;
      
      int[] flagForRow = new int[matrix.length];
      int[] flagForCol = new int[matrix[0].length];
      
      for(int i = 0; i < matrix.length; i ++){
        for(int j = 0; j < matrix[i].length; j++){
          if(matrix[i][j] == 0){
            flagForRow[i] = 1;
            flagForCol[j] = 1;
          }
        }
      }
      for(int i = 0; i < matrix.length; i ++){
        if(flagForRow[i] == 1) {
          for(int j = 0; j < matrix[i].length; j++){
            matrix[i][j] = 0;
          }
        }
      }
      
      for(int j = 0; j < matrix[0].length; j ++){
        if(flagForCol[j] == 1) {
          for(int i = 0; i < matrix.length; i++){
            matrix[i][j] = 0;
          }
        }
      }
    }
  }
  
  /**
   * 我们可以利用 第一行和 第一列 作为我们的 flag 数组 但是问题是 同时会影响 这两个位置的 0 的 处理  
   * 所以要 声明两个 boolean flag        
   * boolean row_has_zero = false; // 第一行是否存在 0
     boolean col_has_zero = false; // 第一列是否存在 0
     最后再处理这 两个位置
   */
  // Set Matrix Zeroes
  // 时间复杂度O(m*n)，空间复杂度O(1)
  public class Solution {
    public void setZeroes(int[][] matrix) {
      final int m = matrix.length;
      final int n = matrix[0].length;
      boolean row_has_zero = false; // 第一行是否存在 0
      boolean col_has_zero = false; // 第一列是否存在 0

      for (int i = 0; i < n; i++)
          if (matrix[0][i] == 0) {
              row_has_zero = true;
              break;
          }

      for (int i = 0; i < m; i++)
          if (matrix[i][0] == 0) {
              col_has_zero = true;
              break;
          }
      
      //在第一行和第一列标记 0
      for (int i = 1; i < m; i++)
          for (int j = 1; j < n; j++)
              if (matrix[i][j] == 0) {
                  matrix[0][j] = 0;
                  matrix[i][0] = 0;
              }
      
      // 开始把对应列和行 横竖赋 0
      for (int i = 1; i < m; i++)
          for (int j = 1; j < n; j++)
              if (matrix[i][0] == 0 || matrix[0][j] == 0)
                  matrix[i][j] = 0;
      
      // 处理 第一行和第一列
      if (row_has_zero)
          for (int i = 0; i < n; i++)
              matrix[0][i] = 0;
      if (col_has_zero)
          for (int i = 0; i < m; i++)
              matrix[i][0] = 0;
  }
};
```
