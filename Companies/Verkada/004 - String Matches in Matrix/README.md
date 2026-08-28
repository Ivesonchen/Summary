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
