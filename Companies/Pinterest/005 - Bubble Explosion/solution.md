# Bubble Explosion

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | MATRIX, SIMULATION |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6a7fc716d713d873ca7ade78/practice?questionId=6a7fc7a7d713d873ca7ade7b |

## Problem

*(This question is a variation of the LeetCode question [723. Candy Crush](https://leetcode.com/problems/candy-crush/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an integer matrix `bubbles`, where each positive integer represents a bubble color. Two cells are **orthogonal neighbors** when they share a side. For example, the highlighted cells below are the orthogonal neighbors of cell `A`.

<img src="https://assets.hack2hire.com/post/6a7fc716d713d873ca7ade78/4d5bc361-3788-49d2-abaf-e9382a845dda_20260815.webp" alt="" height="200" />

Perform **one** bubble explosion according to the following rules in order:

- A bubble is eligible to explode if **at least two** of its orthogonal neighbors have the same color.
- Every eligible bubble and each directly adjacent bubble of the same color are marked for removal.
- The complete removal set is determined from the initial board, and all marked bubbles are removed simultaneously.
- After removal, the remaining bubbles in each column fall downward to fill empty cells, and any empty cells above them become `0`.

Return the resulting board, which has the same dimensions as `bubbles`. Do not perform another explosion after gravity is applied.

**Constraints:**

- 1 ≤ `bubbles.length` ≤ 100
- 1 ≤ `bubbles[0].length` ≤ 100
- 1 ≤ `bubbles[i][j]` ≤ 10<sup>4</sup>

**Example 1:**

> **Input:** bubbles = [[3, 1, 2, 1],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[1, 1, 1, 4],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[3, 1, 2, 2],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[3, 3, 3, 4]]
> **Output:** [[0, 0, 0, 1],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 0, 4],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 2, 2],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[3, 0, 2, 4]]
> **Explanation:** The eligible color 1 bubble near the center and the eligible color 3 bubbles near the lower-left mark themselves and their same-colored neighbors for removal. All marked bubbles are removed simultaneously, and the remaining bubbles then fall within their columns.
> <img src="https://assets.hack2hire.com/post/6a7fc716d713d873ca7ade78/37e5424d-e99a-47c6-9a1e-a007d5409b1c_20260815.webp" alt="" height="250"/>

**Example 2:**

> **Input:** bubbles = [[1, 2, 2, 3],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[4, 2, 5, 3],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[4, 4, 5, 6],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[1, 4, 7, 3]]
> **Output:** [[0, 0, 0, 3],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 0, 5, 3],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[1, 0, 5, 6],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[1, 0, 7, 3]]

**Example 3:**

> **Input:** bubbles = [[1, 1, 2],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[1, 3, 2],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[4, 3, 5]]
> **Output:** [[0, 0, 2],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[0, 3, 2],
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;[4, 3, 5]]

## 推荐算法

**按原棋盘统一标记待消除格，再逐列向下压紧**

判断是否有至少两个同色邻居时必须看同一张原图。若边扫描边清空，后面的格子可能少算邻居。用单独的标记表记下中心和它的同色邻居，统一消除后从底部回填就能保持上下顺序。

设棋盘为 m 行 n 列。每格只检查固定个数的邻居，标记、清除和下落的总时间 O(mn)，标记表空间 O(mn)。

## 伪代码

```text
创建全为假的消除标记表
遍历原棋盘，每格只数上下左右与自己同色的邻居
    若至少有两个，标记自己和所有直接相邻的同色格
遍历标记表，把标记过的格子同时置零
对每一列，把写入位置设在最底部
    自底向上读，遇到非零值就写到当前写入位置，再将写入位置上移
    把上方剩余的位置全部补零
返回修改后的棋盘，不再触发下一轮
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int[][] explodeBubbles(int[][] bubbles) {
        int rows = bubbles.length;
        int columns = bubbles[0].length;

        boolean[][] shouldExplode = new boolean[rows][columns];
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        // Mark all bubbles before removing any of them.
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                int color = bubbles[row][column];
                int sameNeighbors = 0;

                for (int[] direction : directions) {
                    int nextRow = row + direction[0];
                    int nextColumn = column + direction[1];

                    if (nextRow >= 0 && nextRow < rows
                            && nextColumn >= 0 && nextColumn < columns
                            && bubbles[nextRow][nextColumn] == color) {
                        sameNeighbors++;
                    }
                }

                if (sameNeighbors >= 2) {
                    shouldExplode[row][column] = true;

                    for (int[] direction : directions) {
                        int nextRow = row + direction[0];
                        int nextColumn = column + direction[1];

                        if (nextRow >= 0 && nextRow < rows
                                && nextColumn >= 0 && nextColumn < columns
                                && bubbles[nextRow][nextColumn] == color) {
                            shouldExplode[nextRow][nextColumn] = true;
                        }
                    }
                }
            }
        }

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (shouldExplode[row][column]) {
                    bubbles[row][column] = 0;
                }
            }
        }

        // Compact each column downward.
        for (int column = 0; column < columns; column++) {
            int writeRow = rows - 1;

            for (int row = rows - 1; row >= 0; row--) {
                if (bubbles[row][column] != 0) {
                    bubbles[writeRow][column] = bubbles[row][column];
                    writeRow--;
                }
            }

            while (writeRow >= 0) {
                bubbles[writeRow][column] = 0;
                writeRow--;
            }
        }

        return bubbles;
    }
}
```

## Signature

```java
public int[][] explodeBubbles(int[][] bubbles)
```

## Test cases

**Case 1**

```
Input:    bubbles = [[3, 1, 2, 1], [1, 1, 1, 4], [3, 1, 2, 2], [3, 3, 3, 4]]
Expected: [[0, 0, 0, 1], [0, 0, 0, 4], [0, 0, 2, 2], [3, 0, 2, 4]]
```

**Case 2**

```
Input:    bubbles = [[1, 2, 2, 3], [4, 2, 5, 3], [4, 4, 5, 6], [1, 4, 7, 3]]
Expected: [[0, 0, 0, 3], [0, 0, 5, 3], [1, 0, 5, 6], [1, 0, 7, 3]]
```

**Case 3**

```
Input:    bubbles = [[1, 1, 2], [1, 3, 2], [4, 3, 5]]
Expected: [[0, 0, 2], [0, 3, 2], [4, 3, 5]]
```

**Case 4**

```
Input:    bubbles = [[1, 1, 2], [3, 4, 5]]
Expected: [[1, 1, 2], [3, 4, 5]]
```

**Case 5**

```
Input:    bubbles = [[9]]
Expected: [[9]]
```
