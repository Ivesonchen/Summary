# Rotate Matrix

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 2 - Medium |

## Problem

Rotate an N * N matrix clockwise 90 degrees.

**Assumptions**

- The matrix is not null and N >= 0

**Examples**

```text
{ {1,  2,  3}

  {8,  9,  4},

  {7,  6,  5} }
```

- after rotation is

```text
{ {7,  8,  1}

  {6,  9,  2},

  {5,  4,  3} }
```

## 推荐算法

**先沿主对角线转置，再把每一行左右翻转**

顺时针旋转 90 度会把坐标 (行, 列) 移到 (列, n − 1 − 行)。转置先交换行列，随后翻转每一行就完成了第二步。转置只访问主对角线上方，避免同一对元素被交换两次。

时间 O(n²)，额外空间 O(1)，直接改动原方阵。

## 伪代码

```text
逐行查看方阵：
    遍历当前行中位于主对角线右侧的格子：
        将每格与行列下标互换后的格子交换
对转置后的每一行：
    左右指针从两端出发
    在两指针相遇前，交换两端的数并向内各走一步
旋转结束，结果保留在原方阵中
```

## Solution

```java
class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                int x = matrix[r][c];
                matrix[r][c] = matrix[c][r];
                matrix[c][r] = x;
            }
        }
        for (int[] row : matrix) {
            int left = 0, right = n - 1;
            while (left < right) {
                int x = row[left];
                row[left++] = row[right];
                row[right--] = x;
            }
        }
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public void rotate(int[][] matrix) {
        for(int i = 0; i<matrix.length; i++){
            for(int j = i; j<matrix[0].length; j++){  // 只需要 i,j 走 对角线一半的 matrix  很明显是 左上到右下 对角线 
                                                        //j = i + 1 可以优化（因为不用翻折对角线上的数）
                int temp = 0;
                temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        } //左上到右下 对角线翻

        for(int i =0 ; i<matrix.length; i++){
            for(int j = 0; j<matrix.length/2; j++){ // i 从0到末   j走一半
                int temp = 0;
                temp = matrix[i][j];
                matrix[i][j] = matrix[i][matrix.length-1-j];
                matrix[i][matrix.length-1-j] = temp;
            }
        } // 左右对称 翻
    }
}

// clock wise 是 两种方法        1. 上下翻 -> 对角线翻   2. 对角线翻 -> 左右翻
// anti clock wise 是两种方法    1. 左右翻 -> 对角线翻   2. 对角线翻 -> 上下翻
```
