# Maximum Value of Valid Expression Path

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a361a36e73e4abccc9bfcf/practice?questionId=69a361ab6e73e4abccc9bfd0 |

## Problem

You are given an `matrix` where each cell contains either a single digit (`'0'` to `'9'`) or an arithmetic operator (`'+'` or `'-'`). Starting from any cell, you may move only **right** or **down** to form a path. The characters along the path are concatenated to form an arithmetic expression.

An expression is **valid** if digits and operators **alternate** along the path, which means no two consecutive digits and no two consecutive operators are allowed. The expression must also start and end with a digit. A single digit by itself is a valid expression.

Each valid expression is evaluated using standard left-to-right arithmetic (addition and subtraction only). Return the **maximum** evaluation result among all valid expression paths.

**Constraints:**
- 1 ≤ `matrix.length`, `matrix[0].length` ≤ 100
- Each cell contains exactly one character: a digit `'0'`-`'9'`, `'+'`, or `'-'`
- A single digit is a valid expression
- Expressions are evaluated left to right

**Example 1:**
> **Input:** matrix = [["1", "+", "3"],
> &nbsp;                ["-", "2", "+"],
> &nbsp;                ["4", "-", "5"]]
> **Output:** 9
> **Explanation:** The path (0,0)→(0,1)→(0,2)→(1,2)→(2,2) forms the expression "1+3+5", which evaluates to 9. This is the maximum among all valid paths.

**Example 2:**
> **Input:** matrix = [["7"]]
> **Output:** 7

**Example 3:**
> **Input:** matrix = [["5", "-", "2", "+", "8"]]
> **Output:** 11

## 推荐算法

**以数字格为终点做记忆化搜索**

合法表达式可以只含一个数字，也可以由更短的表达式接上一个运算符和当前数字。无论加还是减，当前数字都固定，前面的结果越大越好。从终点往上或往左退两步，就能枚举所有可能的末次运算，包括途中转弯的情况。

矩阵有 m 行 n 列，每个数字格至多检查四种两步前驱。时间 O(mn)，缓存与递归栈合计空间 O(mn)。

## 伪代码

```text
为每个数字格求以它结尾的最大值，已求过的直接查表
    先把这个数字本身作为候选
    到上方或左方找相邻的加号或减号
        再从运算符往上或往左找前一个数字，越界或类型不符就跳过
        递归取得前一个数字格的最优值
        按运算符加上或减去当前数字，更新候选
    缓存这个格子的最大值
返回所有数字格中的最大值；若没有数字，Java 保留 int 最小值
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    private int rows;
    private int cols;
    private char[][] grid;

    // dpMax[i][j]: max expression value for valid expressions that END at digit cell (i,j).
    // Only meaningful for digit cells.
    private int[][] dpMax;
    private boolean[][] computed;

    public int maxValidExpressionPath(char[][] matrix) {
        grid = matrix;
        rows = matrix.length;
        cols = matrix[0].length;
        dpMax = new int[rows][cols];
        computed = new boolean[rows][cols];

        int result = Integer.MIN_VALUE;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (Character.isDigit(grid[i][j])) {
                    compute(i, j);
                    result = Math.max(result, dpMax[i][j]);
                }
            }
        }

        return result;
    }

    private void compute(int r, int c) {
        if (computed[r][c]) {
            return;
        }
        computed[r][c] = true;

        int digitVal = grid[r][c] - '0';
        int bestMax = digitVal;

        // look at cells that can reach (r,c) via an operator
        // an operator at (r-1,c) or (r,c-1) could connect to a digit before it
        int[][] opDirs = {{-1, 0}, {0, -1}};
        for (int[] d : opDirs) {
            int opR = r + d[0];
            int opC = c + d[1];

            if (opR < 0 || opC < 0) {
                continue;
            }
            if (Character.isDigit(grid[opR][opC])) {
                continue;
            }

            char op = grid[opR][opC];

            // the operator at (opR,opC) must be reached from a digit cell
            int[][] digitDirs = {{-1, 0}, {0, -1}};
            for (int[] dd : digitDirs) {
                int prevR = opR + dd[0];
                int prevC = opC + dd[1];

                if (prevR < 0 || prevC < 0) {
                    continue;
                }
                if (!Character.isDigit(grid[prevR][prevC])) {
                    continue;
                }

                compute(prevR, prevC);

                if (op == '+') {
                    bestMax = Math.max(bestMax, dpMax[prevR][prevC] + digitVal);
                } else {
                    bestMax = Math.max(bestMax, dpMax[prevR][prevC] - digitVal);
                }
            }
        }

        dpMax[r][c] = bestMax;
    }
}
```

## Signature

```java
public int maxValidExpressionPath(char[][] matrix)
```

## Test cases

**Case 1**

```
Input:    matrix = [["1", "+", "3"], ["-", "2", "+"], ["4", "-", "5"]]
Expected: 9
```

**Case 2**

```
Input:    matrix = [["7"]]
Expected: 7
```

**Case 3**

```
Input:    matrix = [["5", "-", "2", "+", "8"]]
Expected: 11
```

**Case 4**

```
Input:    matrix = [["9", "-", "1"], ["+", "+", "-"], ["3", "-", "0"]]
Expected: 12
```

**Case 5**

```
Input:    matrix = [["3"], ["+"], ["4"], ["-"], ["1"]]
Expected: 7
```

**Case 6**

```
Input:    matrix = [["0", "+", "0"], ["+", "0", "+"], ["0", "+", "9"]]
Expected: 9
```
