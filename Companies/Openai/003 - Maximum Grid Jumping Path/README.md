# Maximum Grid Jumping Path

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING, DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/6a57ce6c665efda9311f94c3/practice?questionId=6a57ce72665efda9311f94c4 |

## Problem

You are given an `N x M` integer grid `board`, where each cell contains a score. Rows and columns are zero-indexed. A player starts from the top-row cell `(0, p)` and must reach any cell in the bottom row.

From a cell `(i, j)`, the player may move to any valid destination among: 
- `(i + 1, j - 1)` diagonally down-left.
- `(i + 1, j)` straight down.
- `(i + 1, j + 1)` diagonally down-right.
- `(i + 2, j)` special straight down jump.

The move `(i + 2, j)` is a special jump and may be used **at most** `K` times. When a special jump is used, the skipped cell `(i + 1, j)` is not visited and does not contribute to the score.

The score of a path is the sum of the values of all visited cells, including the starting cell and the ending cell. Return the **maximum** score obtainable by any valid path from `(0, p)` to the bottom row.

**Constraints:**
- 1 ≤ `N`, `M` ≤ 200
- `board` is rectangular, and every row has exactly `M` columns.
- 0 ≤ `p` < `M`
- 0 ≤ `K` ≤ `N`
- -10<sup>4</sup> ≤ `board[i][j]` ≤ 10<sup>4</sup>

**Example 1:**
> **Input:** board = [[1, 2, 3, 4], [5, 6, 1, 2], [7, 8, 9, 1], [3, 2, 5, 6]], p = 1, K = 1
> **Output:** 23
> **Explanation:** One optimal path is (0, 1) -> (1, 1) -> (2, 2) -> (3, 3). The score is 2 + 6 + 9 + 6 = 23.
> <img src="https://assets.hack2hire.com/post/6a57ce6c665efda9311f94c3/335b779c-c081-42bc-982c-c7175732032f_20260716.webp" alt="" height="300" />

**Example 2:**
> **Input:** board = [[1, 5, 1], [-100, -100, -100], [1, 50, 1], [1, 1, 200]], p = 1, K = 1
> **Output:** 255

**Example 3:**
> **Input:** board = [[2, 1, 3], [-5, 10, -1], [4, -2, 6]], p = 1, K = 0
> **Output:** 17

## Signature

```java
public int maxScore(int[][] board, int p, int K)
```

## Test cases

**Case 1**

```
Input:    board = [[1, 2, 3, 4], [5, 6, 1, 2], [7, 8, 9, 1], [3, 2, 5, 6]]
Input:    p = 1
Input:    K = 1
Expected: 23
```

**Case 2**

```
Input:    board = [[1, 5, 1], [-100, -100, -100], [1, 50, 1], [1, 1, 200]]
Input:    p = 1
Input:    K = 1
Expected: 255
```

**Case 3**

```
Input:    board = [[2, 1, 3], [-5, 10, -1], [4, -2, 6]]
Input:    p = 1
Input:    K = 0
Expected: 17
```

**Case 4**

```
Input:    board = [[5, 1, 5], [-100, -100, -100], [50, 50, 50], [-100, -100, -100], [200, 200, 200]]
Input:    p = 1
Input:    K = 2
Expected: 251
```

**Case 5**

```
Input:    board = [[-5, -2], [-10, -20], [-3, -4]]
Input:    p = 1
Input:    K = 0
Expected: -15
```

**Case 6**

```
Input:    board = [[-7, 3, 9]]
Input:    p = 2
Input:    K = 10
Expected: 9
```

**Case 7**

```
Input:    board = [[5], [-100], [20], [-100], [30]]
Input:    p = 0
Input:    K = 2
Expected: 55
```
