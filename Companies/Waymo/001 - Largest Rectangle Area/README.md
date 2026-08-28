# Largest Rectangle Area

| Field | Value |
| --- | --- |
| Company | Waymo |
| Difficulty | HARD |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/waymo/coding-questions/69a4fb493d95612a1782bbd1/practice?questionId=69a4fb4e3d95612a1782bbd2 |

## Problem

*(This question is a variation of the LeetCode question [939. Minimum Area Rectangle](https://leetcode.com/problems/minimum-area-rectangle). If you haven't completed that question yet, it is recommended to solve it first.)*  

Imagine you are given a scatter-plot containing **distinct** lattice points in the two-dimensional Cartesian plane. Every point is represented by an ordered pair `[x, y]`, where both coordinates are integers. Your task is to discover the **largest possible area** of an **axis-aligned** rectangle that can be drawn using exactly four of the provided points as its vertices.

An **axis-aligned** rectangle means each side must be parallel to either the horizontal or vertical axis. Formally, you must find four distinct indices `j`, `k`, `m`, `n` such that:
- `points[j]` and `points[k]` share the same `x`-coordinate but different `y`-coordinates.
- `points[m]` and `points[n]` share the same `x`-coordinate but different `y`-coordinates.
- `points[j]` and `points[m]` share the same `y`-coordinate.
- `points[k]` and `points[n]` share the same `y`-coordinate.

If such four points exist, the area is calculated as `$${|x_2 - x_1| \times |y_2 - y_1|}$$`. If no such rectangle can be formed, return `0`.

**Constraints:**
- 1 ≤ `points.length` ≤ 500
- `points[i].length` == 2
- -10<sup>4</sup> ≤ `points[i][0]`, `points[i][1]` ≤ 10<sup>4</sup>
- All points are distinct.

**Example 1:**
> **Input:** points = [[0, 0], [1, 1], [1, 0], [0, 1], [0, 2], [1, 2]]
> **Output:** 2
> **Explanation:** 
> <img src="https://assets.hack2hire.com/post/69a4fb493d95612a1782bbd1/79ad61bd-e2a7-4201-8be8-2cc13561dbda_20260423.png" alt="" height="300" width="280" />
> - Using [0, 0], [1, 0], [0, 1], [1, 1] yields an area of 1.
> - Using [0, 0], [1, 0], [0, 2], [1, 2] yields an area of 2.
> - Using [0, 1], [1, 1], [0, 2], [1, 2] yields an area of 1.
> The maximum area is 2.

**Example 2:**
> **Input:** points = [[0, 0], [2, 0], [0, 3], [2, 3], [0, 1], [2, 1]]
> **Output:** 6

**Example 3:**
> **Input:** points = [[0, 0], [1, 2], [2, 1], [3, 3]]
> **Output:** 0

## Signature

```java
public int maxRectangleArea(int[][] points)
```

## Test cases

**Case 1**

```
Input:    points = [[0, 0], [1, 1], [1, 0], [0, 1], [0, 2], [1, 2]]
Expected: 2
```

**Case 2**

```
Input:    points = [[0, 0], [2, 0], [0, 3], [2, 3], [0, 1], [2, 1]]
Expected: 6
```

**Case 3**

```
Input:    points = [[0, 0], [1, 2], [2, 1], [3, 3]]
Expected: 0
```

**Case 4**

```
Input:    points = [[2, 1], [8, 1], [2, 4], [8, 4], [-8, 1], [2, -2], [-8, -2], [-2, 8], [3, 3], [-7, 3], [-2, -2], [2, 6], [-6, 0]]
Expected: 30
```

**Case 5**

```
Input:    points = [[1, 1], [1, 4], [4, 1], [4, 4], [1, 6], [4, 6], [1, 7], [7, 1], [7, 7]]
Expected: 36
```

**Case 6**

```
Input:    points = [[-3, -2], [-3, 5], [4, -2], [4, 5]]
Expected: 49
```

**Case 7**

```
Input:    points = [[0, 0], [1, 0], [0, 1]]
Expected: 0
```

**Case 8**

```
Input:    points = [[-2, 1], [0, 4], [-4, 6], [-6, 3]]
Expected: 0
```
