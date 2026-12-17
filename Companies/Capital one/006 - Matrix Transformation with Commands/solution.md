# Matrix Transformation with Commands

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | EASY |
| Topics | ARRAY, STRING |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a3579d6e73e4abccc9bf9b/practice?questionId=69a357a36e73e4abccc9bf9c |

## Problem

You are developing a matrix processing engine that executes a sequence of transformation commands on a given matrix.

The input consists of a 2D integer array `matrix` of size `n x m`, along with an array of strings `commands`. Each command represents a specific operation that modifies the matrix according to predefined rules:

- `"reverseRow r"` — Reverse the elements in row `r` (0-indexed).
- `"swap r1 r2"` — Swap row `r1` with row `r2` (0-indexed).
- `"rotate"` — Rotate the entire matrix **90 degrees clockwise**. After rotation, the matrix dimensions change from `n x m` to `m x n`.

Apply all commands **sequentially** from left to right and return the resulting matrix. All row indices in commands are guaranteed to be valid for the current matrix dimensions at the time the command is executed.

**Constraints:**
- 1 ≤ `n`, `m` ≤ 100
- 1 ≤ `commands.length` ≤ 1000
- `$$-10^9$$` ≤ `matrix[i][j]` ≤ `$$10^9$$`
- All commands are well-formed, and row indices are valid at execution time

**Example 1:**
> **Input:** matrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]], commands = ["reverseRow 0", "swap 0 2", "rotate"]
> **Output:** [[3, 4, 7], [2, 5, 8], [1, 6, 9]]
> **Explanation:**
> - After "reverseRow 0": Row 0 [1, 2, 3] is reversed to [3, 2, 1], giving [[3, 2, 1], [4, 5, 6], [7, 8, 9]].
> - After "swap 0 2": Row 0 and row 2 are swapped, giving [[7, 8, 9], [4, 5, 6], [3, 2, 1]].
> - After "rotate": The matrix is rotated 90° clockwise, producing [[3, 4, 7], [2, 5, 8], [1, 6, 9]].

**Example 2:**
> **Input:** matrix = [[1, 2, 3], [4, 5, 6]], commands = ["reverseRow 1"]
> **Output:** [[1, 2, 3], [6, 5, 4]]

**Example 3:**
> **Input:** matrix = [[1, 2], [3, 4], [5, 6]], commands = ["swap 0 2"]
> **Output:** [[5, 6], [3, 4], [1, 2]]

## 推荐算法

**按当前矩阵尺寸依次执行行操作和顺时针旋转**

行反转只需交换同行两端的元素，交换两行则可以直接交换行引用。顺时针旋转时，原来的列号变成新行号，原来的行号从右往左数。矩形旋转后行列数互换，后续命令必须使用新尺寸。

当前矩阵为 r 行 c 列。交换时间 O(1)，反转一行 O(c)，旋转 O(rc)。原矩阵为 n × m，q 条命令最坏总时间 O(qnm)，旋转额外空间 O(nm)，两种行操作只用 O(1)。

## 伪代码

```text
从左到右读取每条命令，以当前矩阵为操作对象
    reverseRow：在指定行用左右指针交换两端元素，向中间收拢
    swap：直接互换两个行号下的整行
    rotate：若当前有 r 行 c 列，就新建 c 行 r 列的矩阵
        把原位置 (i, j) 的值放入新位置 (j, r−1−i)
        让新矩阵成为下一条命令的输入
返回最后的矩阵
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int[][] matrixTransformationWithCommands(int[][] matrix, String[] commands) {
        for (String cmd : commands) {
            String[] parts = cmd.split(" ");
            String action = parts[0];

            if (action.equals("reverseRow")) {
                int row = Integer.parseInt(parts[1]);
                reverseRow(matrix, row);
            } else if (action.equals("swap")) {
                int r1 = Integer.parseInt(parts[1]);
                int r2 = Integer.parseInt(parts[2]);
                swapRows(matrix, r1, r2);
            } else if (action.equals("rotate")) {
                matrix = rotateClockwise(matrix);
            }
        }

        return matrix;
    }

    private void reverseRow(int[][] matrix, int row) {
        int left = 0;
        int right = matrix[row].length - 1;

        while (left < right) {
            int temp = matrix[row][left];
            matrix[row][left] = matrix[row][right];
            matrix[row][right] = temp;
            left = left + 1;
            right = right - 1;
        }
    }

    private void swapRows(int[][] matrix, int r1, int r2) {
        int[] temp = matrix[r1];
        matrix[r1] = matrix[r2];
        matrix[r2] = temp;
    }

    private int[][] rotateClockwise(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] rotated = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotated[j][rows - 1 - i] = matrix[i][j];
            }
        }

        return rotated;
    }
}
```

## Signature

```java
public int[][] matrixTransformationWithCommands(int[][] matrix, String[] commands)
```

## Test cases

**Case 1**

```
Input:    matrix = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Input:    commands = ["reverseRow 0", "swap 0 2", "rotate"]
Expected: [[3, 4, 7], [2, 5, 8], [1, 6, 9]]
```

**Case 2**

```
Input:    matrix = [[1, 2, 3], [4, 5, 6]]
Input:    commands = ["reverseRow 1"]
Expected: [[1, 2, 3], [6, 5, 4]]
```

**Case 3**

```
Input:    matrix = [[1, 2], [3, 4], [5, 6]]
Input:    commands = ["swap 0 2"]
Expected: [[5, 6], [3, 4], [1, 2]]
```

**Case 4**

```
Input:    matrix = [[1, 2, 3], [4, 5, 6]]
Input:    commands = ["rotate"]
Expected: [[4, 1], [5, 2], [6, 3]]
```

**Case 5**

```
Input:    matrix = [[1, 2], [3, 4]]
Input:    commands = ["rotate", "rotate", "rotate", "rotate"]
Expected: [[1, 2], [3, 4]]
```

**Case 6**

```
Input:    matrix = [[42]]
Input:    commands = ["reverseRow 0", "rotate", "swap 0 0"]
Expected: [[42]]
```

**Case 7**

```
Input:    matrix = [[1, 2, 3], [4, 5, 6]]
Input:    commands = ["rotate", "reverseRow 0", "swap 0 2"]
Expected: [[6, 3], [5, 2], [1, 4]]
```
