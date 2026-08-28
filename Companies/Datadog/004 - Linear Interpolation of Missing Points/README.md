# Linear Interpolation of Missing Points

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | EASY |
| Topics | MATH |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/696c35676b040fa4d120bc61/practice?questionId=696c36906b040fa4d120bc68 |

## Problem

You are given a positive integer `interval` and a 2D integer array `points`, where each element is `[x, y]` representing a point on the Cartesian plane. The array is sorted in strictly **increasing order** by `x`.

For every consecutive pair of points `[x1, y1]` and `[x2, y2]`, if `x2 - x1 > interval`, there are missing points between them. Insert new points so that the x-coordinates increase by exactly `interval` each time, starting from `x1` and ending at `x2`. You may assume that for every such pair, `x2 - x1` is divisible by ithe nterval, so the insertion is always possible.

The y-value of each inserted point must be computed using [linear interpolation](https://en.wikipedia.org/wiki/Linear_interpolation) on the line segment connecting the two original points.

Return the complete list of points, including all original and interpolated points, sorted in strictly increasing order by `x`. Both endpoints of every segment must be included.

**Constraints:**

* 2 ≤ `points.length` ≤ 10<sup>4
* 1 ≤ `interval` ≤ 10<sup>4
* 0 ≤ `$$x_i$$`≤ 10<sup>4
* 0 ≤ `$$y_i$$` ≤ 10<sup>4

**Example 1:**
> **Input:** points = [[0, 10], [10, 10]], interval = 5
> **Output:** [[0, 10], [5, 10], [10, 10]]
> **Explanation:** The two input points form a horizontal segment with a gap of 10 between x-coordinates. The required interval is 5, so one point at x = 5 must be added. The y-value for the interpolated point remains 10, as the original points are at the same y level.

**Example 2:**

> **Input:** points = [[0, 0], [15, 30]], interval = 5
> **Output:** [[0, 0], [5, 10], [10, 20], [15, 30]]

**Example 3:**

> **Input:** points = [[0, 10], [10, 10], [20, -10]], interval = 5
> **Output:** [[0, 10], [5, 10], [10, 10], [15, 0], [20, -10]]

## Signature

```java
public List<List<Integer>> interpolatePoints(List<List<Integer>> points, int interval)
```

## Test cases

**Case 1**

```
Input:    points = [[0, 10], [10, 10]]
Input:    interval = 5
Expected: [[0, 10], [5, 10], [10, 10]]
```

**Case 2**

```
Input:    points = [[0, 0], [15, 30]]
Input:    interval = 5
Expected: [[0, 0], [5, 10], [10, 20], [15, 30]]
```

**Case 3**

```
Input:    points = [[0, 10], [10, 10], [20, -10]]
Input:    interval = 5
Expected: [[0, 10], [5, 10], [10, 10], [15, 0], [20, -10]]
```

**Case 4**

```
Input:    points = [[0, 5], [5, 10]]
Input:    interval = 5
Expected: [[0, 5], [5, 10]]
```

**Case 5**

```
Input:    points = [[0, 20], [20, 0]]
Input:    interval = 4
Expected: [[0, 20], [4, 16], [8, 12], [12, 8], [16, 4], [20, 0]]
```

**Case 6**

```
Input:    points = [[0, 0], [10, 20], [25, 5]]
Input:    interval = 5
Expected: [[0, 0], [5, 10], [10, 20], [15, 15], [20, 10], [25, 5]]
```

**Case 7**

```
Input:    points = [[0, -10], [1000000, 10]]
Input:    interval = 1000000
Expected: [[0, -10], [1000000, 10]]
```
