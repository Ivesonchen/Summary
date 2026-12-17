# String Matches in Matrix

| Field | Value |
| --- | --- |
| Company | Verkada |
| Difficulty | MEDIUM |
| Topics | MATRIX, STRING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/verkada/coding-questions/6a14eb417b0582b352788129/practice?questionId=6a14eb4e7b0582b35278812d |

## Problem

You are given a 2D character matrix `matrix` with `m` rows and `n` columns, and a string `s`. Count the number of `(starting cell, direction)` pairs from which reading consecutive characters along the matrix produces `s`.

A **match** is counted when, for some starting cell `(r, c)` and one of the three allowed directions, every cell along the path stays within the matrix and the characters along the path equal `s` in order. The three allowed directions, given as one step `(row-step, column-step)`, are:

1. **Horizontal (right)**: step `(0, +1)`
2. **Vertical (down)**: step `(+1, 0)`
3. **Diagonal (down-right)**: step `(+1, +1)`

All other directions (left, up, up-left, up-right, down-left) are **not** counted.

Each `(starting cell, direction)` pair is counted **independently**. The same starting cell may contribute up to three matches if `s` happens to appear in all three directions from it. In particular, if `s.length == 1`, the single-character path trivially fits in every direction, so a matching cell contributes exactly three matches.

Return the total number of matches.

**Constraints:**
- 1 ≤ `m`, `n` ≤ 500
- 1 ≤ `s.length` ≤ 500
- Every row of `matrix` has the same length (`matrix` is rectangular).
- `matrix[i][j]` is a lowercase English letter.
- `s` consists of lowercase English letters.

**Example 1:**
> **Input:** matrix = [['a', 'a'], ['a', 'a']], s = "aa"
> **Output:** 5
> **Explanation:**
> <img src="https://assets.hack2hire.com/post/6a14eb417b0582b352788129/3a3d0db7-d645-4d2c-af3f-d2a2f7b68269_20260604.webp" alt="" height="280" />
> There are 12 possible (starting cell, direction) pairs in total: 4 cells × 3 directions. Among them, 5 produce a complete in-bounds match:
>
> * Starting from (0, 0), all three directions match "aa": right, down, and down-right.
> * Starting from (1, 0), the horizontal direction matches "aa".
> * Starting from (0, 1), the vertical direction matches "aa".
>
> The remaining 7 pairs go out of bounds before reading both characters, so they are not counted.

**Example 2:**
> **Input:** matrix = [['a', 'b', 'c', 'd'], ['b', 'a', 'b', 'c'], ['c', 'b', 'a', 'b'], ['d', 'c', 'b', 'a']], s = "ab"
> **Output:** 6

**Example 3:**

> **Input:** matrix = [['a']], s = "a"
> **Output:** 3

## 推荐算法

**枚举起点和三个方向，先检查终点再逐字核对**

统计单位是「起点、方向」组合，同一格可以贡献多次。三个方向的行列坐标都只增不减，终点在界内就代表整段都在界内。单字符的终点等于起点，所以一次命中计三次。

矩阵 m 行 n 列，目标串长 L。最多尝试 3mn 条路径，最坏时间 O(mnL)，额外空间 O(1)。

## 伪代码

```text
匹配次数从 0 开始，扫描每个与首字符相同的起点
    只试向右、向下、向右下三种方向
        将起点沿该方向移动 L − 1 格算出终点，若越界就跳过
        从起点按该方向逐字比较，首次不同时放弃本方向
        若 L 个字符全部一致就加一，继续尝试其他方向
返回所有起点和方向的匹配总次数
```

## Solution

```java
class Solution {
    private static final int[][] DIRS = {{0, 1}, {1, 0}, {1, 1}};

    public int countMatches(char[][] matrix, String s) {
        int m = matrix.length;
        int n = matrix[0].length;
        int patternLen = s.length();

        int count = 0;

        for (int r = 0; r < m; r = r + 1) {
            for (int c = 0; c < n; c = c + 1) {
                if (matrix[r][c] != s.charAt(0)) {
                    continue;
                }

                for (int[] dir : DIRS) {
                    int dr = dir[0];
                    int dc = dir[1];

                    // Skip this direction if the full pattern would go out of bounds.
                    int endR = r + (patternLen - 1) * dr;
                    int endC = c + (patternLen - 1) * dc;
                    if (endR >= m || endC >= n) {
                        continue;
                    }

                    boolean matched = true;
                    for (int i = 0; i < patternLen; i = i + 1) {
                        if (matrix[r + i * dr][c + i * dc] != s.charAt(i)) {
                            matched = false;
                            break;
                        }
                    }
                    if (matched) {
                        count = count + 1;
                    }
                }
            }
        }

        return count;
    }
}
```

## Signature

```java
public int countMatches(char[][] matrix, String s)
```

## Test cases

**Case 1**

```
Input:    matrix = [["a", "b", "c", "d"], ["b", "a", "b", "c"], ["c", "b", "a", "b"], ["d", "c", "b", "a"]]
Input:    s = "ab"
Expected: 6
```

**Case 2**

```
Input:    matrix = [["a", "a"], ["a", "a"]]
Input:    s = "aa"
Expected: 5
```

**Case 3**

```
Input:    matrix = [["a"]]
Input:    s = "a"
Expected: 3
```

**Case 4**

```
Input:    matrix = [["h", "e", "l", "l", "o"]]
Input:    s = "hel"
Expected: 1
```

**Case 5**

```
Input:    matrix = [["a", "x"], ["x", "a"]]
Input:    s = "ab"
Expected: 0
```

**Case 6**

```
Input:    matrix = [["a", "b", "a"], ["a", "c", "a"]]
Input:    s = "a"
Expected: 12
```

**Case 7**

```
Input:    matrix = [["a", "b", "c"], ["b", "b", "y"], ["c", "y", "z"]]
Input:    s = "ab"
Expected: 3
```

**Case 8**

```
Input:    matrix = [["x", "a", "b", "c", "d"], ["y", "z", "z", "z", "z"]]
Input:    s = "abc"
Expected: 1
```

**Case 9**

```
Input:    matrix = [["a", "a"], ["a", "a"]]
Input:    s = "aaa"
Expected: 0
```
