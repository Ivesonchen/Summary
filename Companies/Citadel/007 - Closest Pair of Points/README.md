# Closest Pair of Points

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | HARD |
| Topics | DIVIDE_AND_CONQUER |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68fe48a67e1bd8f9501bf145/practice?questionId=690425df4845d25b8e994896 |

## Problem

*(This question is a variation of the LeetCode question [973. K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an array of `points` where `points[i]` = [`$$x_i$$`, `$$y_i$$`] represents a point on a 2D plane. Your task is to find the **minimum** *Euclidean Distance* between any two **distinct** points in the array.

> The Euclidean distance between two points [`$$x_1$$`, `$$y_1$$`] and [`$$x_2$$`, `$$y_2$$`] is calculated as `$$\sqrt{((x₁ - x₂)² + (y₁ - y₂)²)}$$`.

You need to find a solution with the time complexity not worse than *O(N log N)*. 

**Constraints:**
- 2 ≤ `points.length` ≤ 10<sup>4</sup>
- `points[i].length` = 2

**Example 1:**
> **Input:** points = [[0, 0], [1, 1], [2, 2]]
> **Output:** 1.414214
> **Explanation:** The distances between the pairs are: distance([0, 0], [1, 1]) = `$$\sqrt{2}$$` ≈ 1.414214, distance([0, 0], [2, 2]) = `$$\sqrt{8}$$` ≈ 2.828427, and distance([1, 1], [2, 2]) = `$$\sqrt{2}$$`≈ 1.414214. The minimum distance is 1.414214.

**Example 2:**
> **Input:** points = [[0, 0], [3, 4]]
> **Output:** 5.000000

**Example 3:**
> **Input:** points = [[1, 1], [1, 2], [2, 1], [2, 2], [3, 3], [4, 4]]
> **Output:** 1.000000

## Signature

```java
public double closestPair(List<List<Integer>> points)
```

## Test cases

**Case 1**

```
Input:    points = [[0, 0], [1, 1], [2, 2]]
Expected: 1.414214
```

**Case 2**

```
Input:    points = [[0, 0], [3, 4]]
Expected: 5
```

**Case 3**

```
Input:    points = [[1, 1], [1, 2], [2, 1], [2, 2], [3, 3], [4, 4]]
Expected: 1
```

**Case 4**

```
Input:    points = [[0, 0], [1, 0], [0, 1], [1, 1], [2, 2], [3, 3], [4, 4], [5, 5]]
Expected: 1
```

**Case 5**

```
Input:    points = [[-1000, -1000], [1000, 1000], [0, 0], [1, 1]]
Expected: 1.414214
```

**Case 6**

```
Input:    points = [[1, 1], [2, 2], [3, 3], [4, 4], [5, 5], [6, 6], [7, 7], [8, 8]]
Expected: 1.414214
```

**Case 7**

```
Input:    points = [[0, 0], [0, 1], [0, 2], [1, 0], [1, 1], [1, 2]]
Expected: 1
```

**Case 8**

```
Input:    points = [[1, 1], [4, 4], [2, 2], [3, 3], [5, 5], [6, 6]]
Expected: 1.414214
```
