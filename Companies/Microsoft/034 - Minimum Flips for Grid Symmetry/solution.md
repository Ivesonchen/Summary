# Minimum Flips for Grid Symmetry

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY, GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67a92f3eea201244f8fae262/practice?questionId=67a93084ea201244f8fae263 |

## Problem

You are given a grid with *N* rows and *M* columns, where each cell is painted either black (**"B"**) or white (**"W"**). A row or column is *symmetric* if it reads the same from left to right and right to left. Your goal is to flip the color of certain cells (with each flip changing one cell from **"B"** to **"W"** or vice versa) so that all rows and all columns become symmetric.

Find the **minimum** number of flips required to make the grid symmetric.

**Constraints:**
- 1 ≤ *N*, *M* ≤ 1000
- Each entry of `grid` is either "B" or "W".
- The size of the `grid` array is *N*, and each string has length *M*.

**Example 1:**
> **Input:** grid = ["BBWWB", "WWWBW", "BWWWW"]
> **Output:** 3
> **Explanation:**
>  After flipping 3 mismatched cells, each row and each column will read the same forward and backward: ["B**W**WWB", "W**B**WBW", "BWWW**B**"]

**Example 2:**
> **Input:** grid = ["BWB", "WBW", "BWB"]
> **Output:** 0

**Example 3:**
> **Input:** grid = ["BBW", "WBW", "BWB", "WBB"]
> **Output:** 5

## 推荐算法

**将水平和垂直镜像格分组，每组只翻转较少的颜色**

要求每行、每列都对称，就要求一个格子与它的左右、上下和对角镜像同色。这些组互不重叠，分别选择改动少的颜色即可。中行或中列只形成两格一组，正中心不需要翻转。

设网格有 N 行 M 列。扫描时间 O(NM)，实现把字符串复制为字符矩阵，额外空间 O(NM)。

## 伪代码

```text
把每行转成字符数组，令总次数为 0
遍历严格位于左上半区的格子，不含中行和中列
    连同左右、上下及对角镜像，统计四格中的黑格数 b
    把 b 和 4−b 中较小的数加到总次数
若行数为奇数，检查中行的左右镜像对，每对不同就加 1
若列数为奇数，检查中列的上下镜像对，每对不同就加 1
返回总次数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int minimumNumberOfMoves(String[] grid) {
        int N = grid.length;
        int M = grid[0].length();

        // Convert input strings to a character matrix
        char[][] matrix = new char[N][M];
        for (int i = 0; i < N; i++) {
            matrix[i] = grid[i].toCharArray();
        }

        int moves = 0;

        // 1) Handle most of the grid where we have 4 positions forming a group
        for (int r = 0; r < N / 2; r++) {
            for (int c = 0; c < M / 2; c++) {
                char a = matrix[r][c];
                char b = matrix[r][M - 1 - c];
                char d = matrix[N - 1 - r][c];
                char e = matrix[N - 1 - r][M - 1 - c];

                // Count how many of these four are 'B'
                int blackCount = 0;
                if (a == 'B') blackCount++;
                if (b == 'B') blackCount++;
                if (d == 'B') blackCount++;
                if (e == 'B') blackCount++;

                // costB: flips needed if we unify the group to 'B'
                // costW: flips needed if we unify the group to 'W'
                int costB = 4 - blackCount;
                int costW = blackCount;
                moves += Math.min(costB, costW);
            }
        }

        // 2) If N is odd, handle the middle row (only needs row symmetry)
        if (N % 2 == 1) {
            int r = N / 2; // The middle row
            for (int c = 0; c < M / 2; c++) {
                if (matrix[r][c] != matrix[r][M - 1 - c]) {
                    moves++;
                }
            }
        }

        // 3) If M is odd, handle the middle column (only needs column symmetry)
        if (M % 2 == 1) {
            int c = M / 2; // The middle column
            for (int r = 0; r < N / 2; r++) {
                if (matrix[r][c] != matrix[N - 1 - r][c]) {
                    moves++;
                }
            }
        }

        // If both N and M are odd, the center cell (N/2, M/2) does not need any flip
        return moves;
     }
}
```

## Signature

```java
public int minimumNumberOfMoves(String[] grid)
```

## Test cases

**Case 1**

```
Input:    grid = ["BBWWB", "WWWBW", "BWWWW"]
Expected: 3
```

**Case 2**

```
Input:    grid = ["BWB", "WBW", "BWB"]
Expected: 0
```

**Case 3**

```
Input:    grid = ["BBW", "WBW", "BWB", "WBB"]
Expected: 5
```

**Case 4**

```
Input:    grid = ["BBW", "WWW", "BWB"]
Expected: 2
```

**Case 5**

```
Input:    grid = ["BBBB", "BBBB"]
Expected: 0
```
