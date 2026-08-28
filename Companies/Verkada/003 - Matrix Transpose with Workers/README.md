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
