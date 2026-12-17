# Matrix Transpose with Workers

| Field | Value |
| --- | --- |
| Company | Verkada |
| Difficulty | MEDIUM |
| Topics | ARRAY, MATRIX |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/verkada/coding-questions/6a2265c0981072682a6f2163/practice?questionId=6a226625981072682a6f216b |

## Problem

*(This question is a variation of the LeetCode question [867. Transpose Matrix](https://leetcode.com/problems/transpose-matrix/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a 2D integer array `matrix`, return the transpose of `matrix`. The transpose of a matrix is the matrix flipped over its main diagonal, switching the matrix's row and column indices.

You are given a square integer matrix of size `n × n` and a positive integer `numThreads`. You must using up to `numThreads` worker threads **in parallel**, return the transpose of `matrix`.

If `numThreads` exceeds the number of upper-triangle rows, the implementation may use fewer active workers.

**Constraints:**
- 1 ≤ `n` ≤ 10<sup>3</sup>
- `matrix.length == n`
- `matrix[i].length == n`
- -10<sup>9</sup> ≤ `matrix[i][j]` ≤ 10<sup>9</sup>
- 1 ≤ `numThreads` ≤ 10<sup>3</sup>

**Example 1:**
> **Input:** matrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]], numThreads = 2
> **Output:** [[1, 4, 7], [2, 5, 8], [3, 6, 9]]
> **Explanation:** The matrix is flipped over its main diagonal: each element at position (i, j) moves to position (j, i). The result is [[1, 4, 7], [2, 5, 8], [3, 6, 9]].
<img src="https://assets.hack2hire.com/post/6a2265c0981072682a6f2163/0e752867-3a7d-4f65-8926-457d0ca64914_20260605.webp" alt="" height="300" />

**Example 2:**
> **Input:** matrix = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15, 16]], numThreads = 3
> **Output:** [[1, 5, 9, 13], [2, 6, 10, 14], [3, 7, 11, 15], [4, 8, 12, 16]]

**Example 3:**
> **Input:** matrix = [[1, 2, 3, 4, 5], [6, 7, 8, 9, 10], [11, 12, 13, 14, 15], [16, 17, 18, 19, 20], [21, 22, 23, 24, 25]], numThreads = 2
> **Output:** [[1, 6, 11, 16, 21], [2, 7, 12, 17, 22], [3, 8, 13, 18, 23], [4, 9, 14, 19, 24], [5, 10, 15, 20, 25]]

## 推荐算法

**按行轮转分配上三角元素，原地交换对称位置**

转置只需交换主对角线两侧的对应元素。将每一对的所有权交给较小行号所在的工作线程，并让它只处理严格上三角。这样同一格不会被两个线程改写，也不需要给单元格加锁。

方阵边长 n，实际线程数 w = min(numThreads, n − 1)。总工作时间 O(n²)，理想并行时间 O(n²/w + w)（w > 0），线程管理空间 O(w + 1)。单格时间 O(1)。

## 伪代码

```text
令工作线程数为请求数与 n − 1 的较小值，单格矩阵无需启动线程
为每个线程分配从 0 起的序号 t 并启动
    从第 t 行开始，每隔 w 行处理一行 i，直到倒数第二行
        只遍历 j > i 的列，交换 (i,j) 和 (j,i)
主线程逐个等待所有工作线程完成
    若等待被中断，恢复中断标记并抛出运行时异常
返回已原地转置的矩阵
```

## Solution

```java
import java.util.*;

class Solution {
    public int[][] transpose(int[][] matrix, int numThreads) {
          int n = matrix.length;
          int workers = Math.min(numThreads, n - 1);
          Thread[] threads = new Thread[workers];

          for (int t = 0; t < workers; t++) {
              final int tid = t;
              threads[t] = new Thread(() -> {
                  for (int i = tid; i < n - 1; i += workers) {
                      for (int j = i + 1; j < n; j++) {
                          int temp = matrix[i][j];
                          matrix[i][j] = matrix[j][i];
                          matrix[j][i] = temp;
                      }
                  }
              });
              threads[t].start();
          }

          for (Thread thread : threads) {
              try {
                  thread.join();
              } catch (InterruptedException e) {
                  Thread.currentThread().interrupt();
                  throw new RuntimeException(e);
              }
          }

          return matrix;
      }
}
```

## Signature

```java
public int[][] transpose(int[][] matrix, int numThreads)
```

## Test cases

**Case 1**

```
Input:    matrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Input:    numThreads = 2
Expected: [[1, 4, 7], [2, 5, 8], [3, 6, 9]]
```

**Case 2**

```
Input:    matrix = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15, 16]]
Input:    numThreads = 3
Expected: [[1, 5, 9, 13], [2, 6, 10, 14], [3, 7, 11, 15], [4, 8, 12, 16]]
```

**Case 3**

```
Input:    matrix = [[1, 2, 3, 4, 5], [6, 7, 8, 9, 10], [11, 12, 13, 14, 15], [16, 17, 18, 19, 20], [21, 22, 23, 24, 25]]
Input:    numThreads = 2
Expected: [[1, 6, 11, 16, 21], [2, 7, 12, 17, 22], [3, 8, 13, 18, 23], [4, 9, 14, 19, 24], [5, 10, 15, 20, 25]]
```

**Case 4**

```
Input:    matrix = [[1, 2], [3, 4]]
Input:    numThreads = 1
Expected: [[1, 3], [2, 4]]
```

**Case 5**

```
Input:    matrix = [[3, 1, 4], [1, 5, 9], [2, 6, 5]]
Input:    numThreads = 1
Expected: [[3, 1, 2], [1, 5, 6], [4, 9, 5]]
```

**Case 6**

```
Input:    matrix = [[1, 2, 3], [2, 4, 5], [3, 5, 6]]
Input:    numThreads = 2
Expected: [[1, 2, 3], [2, 4, 5], [3, 5, 6]]
```

**Case 7**

```
Input:    matrix = [[42]]
Input:    numThreads = 5
Expected: [[42]]
```
