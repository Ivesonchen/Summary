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

## 推荐算法

**按固定横向间隔补点，用两端纵坐标的加权平均插值**

横坐标从左端走了全段的几分之几，纵坐标就应完成同样比例的变化。先用整数算完整分子，最后只除一次，避免浮点误差把本应是 15 的结果截成 14。整数接口遇到非整数纵坐标时沿用向零截断的约定。

设原有 n 个点，新增 k 个点。时间 O(n + k)，结果空间 O(n + k)，额外空间 O(1)。

## 伪代码

```text
先把第一个原始点放入结果
依次取相邻两点 (x1,y1) 和 (x2,y2)
    从 x1 加一个间隔开始，每次再加一个间隔，只处理小于 x2 的横坐标 x
        用 64 位整数计算分子 (x2 − x) × y1 + (x − x1) × y2
        分子除以 (x2 − x1)，向零取整为 y，追加点 (x,y)
    追加原始右端点，下段不再重复加入这个点
返回从左到右排好的所有点
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> interpolatePoints(List<List<Integer>> points, int interval) {
        List<List<Integer>> result = new ArrayList<>();
        Iterator<List<Integer>> it = points.iterator();
        List<Integer> left = it.next();
        result.add(left);
        while (it.hasNext()) {
            List<Integer> right = it.next();
            int x1 = left.get(0), y1 = left.get(1);
            int x2 = right.get(0), y2 = right.get(1);
            for (int x = x1 + interval; x < x2; x += interval) {
                long numerator = (long) (x2 - x) * y1 + (long) (x - x1) * y2;
                int y = (int) (numerator / (x2 - x1));
                result.add(List.of(x, y));
            }
            result.add(right);
            left = right;
        }
        return result;
    }
}
```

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
