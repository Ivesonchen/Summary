# Number Of Negative Numbers In Sorted Matrix

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 5 |

## Problem

Given an matrix of integers, each row is sorted in ascending order from left to right, each column is also sorted in ascending order from top to bottom.

Determine how many negative numbers in the matrix.

**Assumptions**

- The given matrix is not null.

**Examples**

```text
{ {-5, -3, 0, 0, 1},

  {-3, -2, 1, 1, 3}

  {-2, 0,  3, 5, 6} }
```

- The number of negative elements in the matrix is 5.

## 推荐算法

**从右上角沿负数分界线向左或向下走**

每行从左到右、每列从上到下都非递减。若当前位置为负数，同一行从开头到这里全部为负，可以一次计完这行。否则本列从这里向下都不可能为负，直接排除这一列。零不计入答案。

时间 O(m + n)，每步排除一行或一列。额外空间 O(1)，累计数用 long 保存，返回时检查 int 范围。

## 伪代码

```text
若矩阵没有行，返回 0
从第 0 行、最后一列出发，负数个数 ← 0
当位置仍在矩阵内时：
    若当前值小于 0：
        负数个数增加 列下标 + 1，然后下移一行
    否则左移一列
返回负数个数
```

## Solution

```java
class Solution {
    public int negNumber(int[][] matrix) {
        if (matrix.length == 0) return 0;
        int r = 0, c = matrix[0].length - 1;
        long count = 0;
        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] < 0) {
                count += c + 1;
                r++;
            } else {
                c--;
            }
        }
        return Math.toIntExact(count);
    }
}
```

## 原有笔记与解法

### 原始笔记

需要一个隔板 index 所有在fence右边的 都不予考虑 而由于又有 纵向也是 sorted 的  所以这个fence 也可以应用于下边的几行

### 原始代码（仅供对照）

```java
public class Solution {
    public int negNumber(int[][] matrix) {
      // Write your solution here
      int counter = 0;
      int fence = matrix[0].length;
  
      for(int i = 0; i < matrix.length; i++){
        for(int j = 0; j < fence; j++){
          if(matrix[i][j] < 0){
            counter++;
          } else {
            fence = j;
          }
        }
      }
  
      return counter;
    }
  }
```
