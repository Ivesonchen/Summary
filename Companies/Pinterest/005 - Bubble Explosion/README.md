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
