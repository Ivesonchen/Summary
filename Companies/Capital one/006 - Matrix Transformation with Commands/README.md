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
