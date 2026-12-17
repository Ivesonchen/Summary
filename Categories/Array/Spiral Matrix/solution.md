# Spiral Matrix

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an `m x n` matrix, return all of its elements in spiral order: left to right along the top row, top to bottom down the right column, right to left along the bottom row, then bottom to top up the left column, repeating inward.

**Assumptions**

- The matrix may be `null` or empty, in which case an empty list is returned.
- The matrix does not have to be square.

**Examples**

```text
matrix = [[1,2,3],[4,5,6],[7,8,9]] -> [1,2,3,6,9,8,7,4,5]
matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]] -> [1,2,3,4,8,12,11,10,9,5,6,7]
```

## 推荐算法

**用四条边界圈出未访问的矩形**

顺时针访问一条边后，立即把对应边界向内推一格。走完上边和右边后，可能已经没有剩余的行或列。因此在走下边、左边前分别检查边界，避免把单行或单列读两次。

对 m 行 n 列的矩阵，时间 O(mn)，额外空间 O(1)，输出列表占 O(mn) 空间。

## 伪代码

```text
创建空列表，若矩阵为 null、无行或无列，返回空列表
上、下、左、右边界先围住整个矩阵
当上下、左右边界均未交错时：
    从左到右记录上边一行，上边界下移
    从上到下记录右边一列，右边界左移
    若仍有行，从右到左记录下边一行，下边界上移
    若仍有列，从下到上记录左边一列，左边界右移
返回记录列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> order = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return order;
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) order.add(matrix[top][c]);
            top++;
            for (int r = top; r <= bottom; r++) order.add(matrix[r][right]);
            right--;
            if (top <= bottom) {
                for (int c = right; c >= left; c--) order.add(matrix[bottom][c]);
                bottom--;
            }
            if (left <= right) {
                for (int r = bottom; r >= top; r--) order.add(matrix[r][left]);
                left++;
            }
        }
        return order;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
  public List<Integer> spiralOrder(int[][] matrix) {
    List<Integer> res = new LinkedList<>(); 
    if (matrix == null || matrix.length == 0) return res;
    int n = matrix.length, m = matrix[0].length;
    int up = 0,  down = n - 1;
    int left = 0, right = m - 1;
    while (res.size() < n * m) {
    for (int j = left; j <= right && res.size() < n * m; j++)
        res.add(matrix[up][j]);
    
    for (int i = up + 1; i <= down - 1 && res.size() < n * m; i++)
        res.add(matrix[i][right]);
             
    for (int j = right; j >= left && res.size() < n * m; j--)
        res.add(matrix[down][j]);
                
    for (int i = down - 1; i >= up + 1 && res.size() < n * m; i--) 
        res.add(matrix[i][left]);

        left++; right--; up++; down--; 
    }
    return res;
}
}
```
