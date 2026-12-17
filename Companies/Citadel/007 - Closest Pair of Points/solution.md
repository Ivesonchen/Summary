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

## 推荐算法

**按横坐标分治，按纵坐标归并并搜索分界带**

左右两半各自的最近距离取较小值 d。想得到更近的跨界点对，两个点都必须离分界线不到 d，纵向差也必须小于 d。每半边内的点彼此至少相距 d，所以条带里每个点只需与常数个邻点比较。

点数 n。初次排序和分治的时间共 O(n log n)，归并和条带复用长度 n 的缓冲区，连同递归栈共占空间 O(n)。

## 伪代码

```text
先按横坐标排序，横坐标相同时按纵坐标排序
处理一段点时，若不超过 3 个，就枚举点对算最小距离，按纵坐标排好再返回
    否则按下标平分，记住分界横坐标
    分别求两半的最近距离，取较小值 d
    把已按纵坐标排好的两半归并成一段
    按纵坐标递增取距离分界线小于 d 的点
        向前比较条带中纵向差小于 d 的点，用实际欧氏距离缩小 d
        把当前点加入条带，计算坐标差时先转为浮点数以免整数溢出
返回整段的最小距离，若有重合点则为 0
```

## Solution

```java
import java.util.*;

class Solution {
    private record Point(int x, int y) {}

    public double closestPair(List<List<Integer>> points) {
        Point[] sorted = new Point[points.size()];
        int index = 0;
        for (List<Integer> p : points) sorted[index++] = new Point(p.get(0), p.get(1));
        Arrays.sort(sorted, Comparator.comparingInt(Point::x).thenComparingInt(Point::y));
        return solve(sorted, new Point[sorted.length], 0, sorted.length);
    }

    private double distance(Point a, Point b) {
        return Math.hypot((double) a.x() - b.x(), (double) a.y() - b.y());
    }

    private double solve(Point[] p, Point[] buffer, int lo, int hi) {
        if (hi - lo <= 3) {
            double best = Double.POSITIVE_INFINITY;
            for (int i = lo; i < hi; i++) {
                for (int j = i + 1; j < hi; j++) best = Math.min(best, distance(p[i], p[j]));
            }
            Arrays.sort(p, lo, hi, Comparator.comparingInt(Point::y));
            return best;
        }
        int mid = lo + (hi - lo) / 2;
        int splitX = p[mid].x();
        double best = Math.min(solve(p, buffer, lo, mid), solve(p, buffer, mid, hi));
        int left = lo, right = mid;
        for (int i = lo; i < hi; i++) {
            if (right == hi || (left < mid && p[left].y() <= p[right].y())) {
                buffer[i] = p[left++];
            } else {
                buffer[i] = p[right++];
            }
        }
        System.arraycopy(buffer, lo, p, lo, hi - lo);

        int size = 0;
        for (int i = lo; i < hi; i++) {
            if (Math.abs((double) p[i].x() - splitX) >= best) continue;
            for (int j = size - 1; j >= 0 && (double) p[i].y() - buffer[j].y() < best; j--) {
                best = Math.min(best, distance(p[i], buffer[j]));
            }
            buffer[size++] = p[i];
        }
        return best;
    }
}
```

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
