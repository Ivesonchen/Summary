# Max Matrix Border Distinct Sum

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | ARRAY, MATRIX |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a1c7cf98b879849ebc0f85c/practice?questionId=6a1c7cfc8b879849ebc0f85d |

## Problem

You are given an integer matrix `matrix` of size `m × n` and a positive integer `frameSize`.

For every `frameSize × frameSize` square submatrix, look only at its outer border, called its **frame**. The frame includes the top row, bottom row, left column, and right column of the square. Cells strictly inside the square are ignored. When `frameSize = 1`, the single cell is the frame. See the frames for some values of `frameSize` below for better understanding.

<img src="https://assets.hack2hire.com/post/6a1c7cf98b879849ebc0f85c/3353ffc5-5f5c-4029-98a2-bc56b7e581e2_20260604.png" alt="" height="300" />

For each square, compute the sum of the numbers on its frame. Among all squares, find the maximum frame sum. Then look at every square whose frame sum equals this maximum, collect all **distinct** numbers that appear on those frames, and return the sum of those distinct numbers. Each number is counted only once, even if it appears multiple times or in multiple maximum-sum frames.

**Constraints:**
- `1 ≤ m ≤ 100` (`m = matrix.length`)
- `1 ≤ n ≤ 100` (`n = matrix[0].length`)
- -10<sup>4</sup> ≤ `matrix[i][j]` ≤ 10<sup>4</sup>
- `1 ≤ frameSize ≤ min(m, n)`

**Example 1:**
> **Input:** matrix = [[9,7,8,9,2],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[6,9,9,6,1],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[4,10,1,3,10],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[18,2,3,9,3],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[4,6,8,5,21]],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;frameSize = 3
> **Output:** 92
> **Explanation:** With frameSize = 3, there are 9 possible 3 × 3 squares. The maximum frame sum is 54, achieved by the squares rooted (top-left corner) at (0, 0), (2, 0), and (2, 2).
> <img src="https://assets.hack2hire.com/post/6a1c7cf98b879849ebc0f85c/26ffd97d-d2b5-4a3d-8c6d-6dcf967da67d_20260611.webp" alt="" height="150" />
> - The distinct values appearing on at least one of these frames are: {1, 3, 4, 5, 6, 7, 8, 9, 10, 18, 21}
> - Their sum is: 1 + 3 + 4 + 5 + 6 + 7 + 8 + 9 + 10 + 18 + 21 = 92. So the answer is 92.

**Example 2:**
> **Input:** matrix = [[5,5,5,0,9,1,5],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[5,0,5,0,5,0,5],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[5,5,5,0,5,5,5]],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;frameSize = 3
> **Output:** 15

**Example 3:**
> **Input:** matrix = [[10,-5,10],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[-5,0,-5],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[10,-5,10]],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;frameSize = 3
> **Output:** 5

## 推荐算法

**枚举方框先求边框和，再合并所有并列最大边框的不同值**

比较边框时按格子累加，同一个数出现在不同格子要重复计入。选定最大边框后才按数值去重。遇到更大的和就丢弃此前的集合，遇到相等的和就把新边框并入，负数矩阵也适用。

设矩阵 m 行 n 列，边长 s，共 F = (m − s + 1)(n − s + 1) 个方框。平均扫描及插入时间 O(Fs)，集合最多存 U 个不同值，空间 O(U)。若计入 Java 清空哈希桶的开销，每次刷新最大值另需至多 O(U) 时间。

## 伪代码

```text
最大和初始化为最小整数，建立空的不同值集合
枚举每个放得下边长 s 方框的左上角
    s 为 1 时只算当前格；否则先加完整顶行和底行，再加去掉四角的两侧
    若边框和更大，更新最大和并清空集合
    若边框和等于当前最大和，把该框所有边界值放入集合
遍历最终集合，每个数只加一次，返回总和
```

## Solution

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int maxFrameDistinctSum(int[][] matrix, int frameSize) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int maxSum = Integer.MIN_VALUE;
        Set<Integer> distinctVals = new HashSet<>();

        for (int r = 0; r <= rows - frameSize; r = r + 1) {
            for (int c = 0; c <= cols - frameSize; c = c + 1) {
                int frameSum = computeFrameSum(matrix, r, c, frameSize);

                if (frameSum > maxSum) {
                    maxSum = frameSum;
                    distinctVals.clear();
                    collectFrameValues(matrix, r, c, frameSize, distinctVals);
                } else if (frameSum == maxSum) {
                    collectFrameValues(matrix, r, c, frameSize, distinctVals);
                }
            }
        }

        int result = 0;
        for (int val : distinctVals) {
            result = result + val;
        }

        return result;
    }

    // Sums every cell on the outer border of the frameSize x frameSize submatrix at (r, c).
    private int computeFrameSum(int[][] matrix, int r, int c, int frameSize) {
        if (frameSize == 1) {
            return matrix[r][c];
        }

        int sum = 0;
        int lastRow = r + frameSize - 1;
        int lastCol = c + frameSize - 1;

        for (int j = c; j <= lastCol; j = j + 1) {
            sum = sum + matrix[r][j];
            sum = sum + matrix[lastRow][j];
        }

        // Left and right columns, excluding the already-counted corner rows.
        for (int i = r + 1; i <= lastRow - 1; i = i + 1) {
            sum = sum + matrix[i][c];
            sum = sum + matrix[i][lastCol];
        }

        return sum;
    }

    private void collectFrameValues(int[][] matrix, int r, int c, int frameSize, Set<Integer> vals) {
        if (frameSize == 1) {
            vals.add(matrix[r][c]);
            return;
        }

        int lastRow = r + frameSize - 1;
        int lastCol = c + frameSize - 1;

        // Top and bottom rows.
        for (int j = c; j <= lastCol; j = j + 1) {
            vals.add(matrix[r][j]);
            vals.add(matrix[lastRow][j]);
        }

        // Left and right columns, excluding the already-added corner rows.
        for (int i = r + 1; i <= lastRow - 1; i = i + 1) {
            vals.add(matrix[i][c]);
            vals.add(matrix[i][lastCol]);
        }
    }
}
```

## Signature

```java
public int maxFrameDistinctSum(int[][] matrix, int frameSize)
```

## Test cases

**Case 1**

```
Input:    matrix = [[9, 7, 8, 9, 2], [6, 9, 9, 6, 1], [4, 10, 1, 3, 10], [18, 2, 3, 9, 3], [4, 6, 8, 5, 21]]
Input:    frameSize = 3
Expected: 92
```

**Case 2**

```
Input:    matrix = [[5, 5, 5, 0, 9, 1, 5], [5, 0, 5, 0, 5, 0, 5], [5, 5, 5, 0, 5, 5, 5]]
Input:    frameSize = 3
Expected: 15
```

**Case 3**

```
Input:    matrix = [[10, -5, 10], [-5, 0, -5], [10, -5, 10]]
Input:    frameSize = 3
Expected: 5
```

**Case 4**

```
Input:    matrix = [[3, 1, 4], [1, 5, 9], [2, 6, 5]]
Input:    frameSize = 1
Expected: 9
```

**Case 5**

```
Input:    matrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Input:    frameSize = 3
Expected: 40
```

**Case 6**

```
Input:    matrix = [[-1, -2, -1], [-2, -9, -2], [-1, -2, -1]]
Input:    frameSize = 2
Expected: -12
```

**Case 7**

```
Input:    matrix = [[7, 7, 7], [7, 7, 7], [7, 7, 7]]
Input:    frameSize = 2
Expected: 7
```
