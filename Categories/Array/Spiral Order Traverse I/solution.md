# Spiral Order Traverse I

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 2 - Medium |

## Problem

Traverse an N * N 2D array in spiral order clock-wise starting from the top left corner. Return the list of traversal sequence.

**Assumptions**

- The 2D array is not null and has size of N * N where N >= 0

**Examples**

```text
{ {1,  2,  3},

  {4,  5,  6},

  {7,  8,  9} }

the traversal sequence is [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

## 推荐算法

**按方阵的同心圈遍历，每条边留出最后一个角**

方阵一圈的四条边一样长。每条边都从自己的起点开始，在下一个角之前停下，让下一条边负责那个角。这样每个角恰好读一次。奇数阶方阵最后会单独剩下中心格。

时间 O(n²)，只保留圈的起止下标，额外空间 O(1)，返回列表占 O(n²) 空间。

## 伪代码

```text
答案 ← 空列表，起点 ← 0，终点 ← n − 1
当起点小于终点时：
    从左上角向右读上边，停在右上角之前
    从右上角向下读右边，停在右下角之前
    从右下角向左读下边，停在左下角之前
    从左下角向上读左边，停在左上角之前
    起点加一，终点减一，进入内圈
如果起点等于终点，追加中心格
返回答案
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> spiral(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int first = 0, last = matrix.length - 1;
        while (first < last) {
            for (int c = first; c < last; c++) result.add(matrix[first][c]);
            for (int r = first; r < last; r++) result.add(matrix[r][last]);
            for (int c = last; c > first; c--) result.add(matrix[last][c]);
            for (int r = last; r > first; r--) result.add(matrix[r][first]);
            first++;
            last--;
        }
        if (first == last) result.add(matrix[first][first]);
        return result;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
recursion     because of it's N * N    we can control it by using offSet to write the recursion rule (Cycle by cycle)
```

### 原始代码（仅供对照）

```java
public class Solution {
  public List<Integer> spiral(int[][] matrix) {
    // Write your solution here
    List<Integer> res = new ArrayList<>();

    helper(matrix, res, 0, matrix.length);
    return res;
  }

  public void helper(int[][] matrix, List<Integer> res, int offSet, int size){
    if(size < 1) {
      return;
    } else if (size == 1) {
      res.add(matrix[0 + offSet][0 + offSet]);
      return;
    }

    for(int i = 0; i < size - 1; i++){
      res.add(matrix[offSet][i + offSet]);
    }; // top row from left to right - 1
    for(int i = 0; i < size - 1; i++){
      res.add(matrix[i + offSet][offSet + size - 1]);
    };// right column from top to bottom - 1

    for(int i = 0; i < size - 1; i++){
      res.add(matrix[offSet + size - 1][offSet + size - 1 - i]);
    };//bottom row from right to left - 1
    for(int i = 0; i < size - 1; i++){
      res.add(matrix[offSet + size - 1 - i][offSet]);
    };//left column from bottom to top - 1

    helper(matrix, res, offSet + 1, size - 2);
  }
}
```
