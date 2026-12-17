# Route Nearest Checkpoint

| Field | Value |
| --- | --- |
| Company | Tesla |
| Difficulty | MEDIUM |
| Topics | SIMULATION |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tesla/coding-questions/69cae7d8ff3ebde766ceda53/practice?questionId=69cae7e2ff3ebde766ceda54 |

## Problem

You are building a GPS navigation system. Given a route defined as a sequence of 2D waypoints (`coordinates`) and a list of cumulative travel distances (`distances`), your task is to determine how close each position along the route is to any waypoint.

Starting from the first waypoint, you travel along the route by following the straight-line segments between consecutive waypoints. For each cumulative distance in `distances`, determine your exact position on the route.
Then, find the **nearest** waypoint by straight-line Euclidean distance from that position. If that nearest waypoint is within `threshold` miles, return its **0-based index**; otherwise, return `-1`.

Return an array of results (one per cumulative distance). If multiple waypoints tie for nearest and both are within `threshold`, return the one with the **smaller index**.

**Constraints:**
- 2 ≤ `coordinates.length` ≤ 10<sup>4</sup>
- 1 ≤ `distances.length` ≤ 10<sup>4</sup>
- `coordinates[i].length == 2`
- `coordinates[i][0]` and `coordinates[i][1]` are integers, and `distances[i]` is a non-negative integer
- 0 ≤ `coordinates[i][0]`, `coordinates[i][1]` ≤ 10<sup>6</sup>
- 0 ≤ `distances[i]` ≤ total path length
- `distances` is strictly increasing
- 0 < `threshold` ≤ 100.0
- Consecutive waypoints are distinct

**Example 1:**
> **Input:** coordinates = [[0, 0], [3, 0], [7, 0]], distances = [2, 5, 6], threshold = 1.5
> **Output:** [1, -1, 2]
> **Explanation:** The route is (0,0) → (3,0) → (7,0).
> <img src="https://assets.hack2hire.com/post/69cae7d8ff3ebde766ceda53/28879229-d09d-4c8c-a3c8-56e5e9b1d99c_20260413.png" alt="" width="500" />
> - At distance 2, the position is (2.0, 0.0), and waypoint 1 at (3,0) is 1.0 mile away, within threshold 1.5, so the result is 1.
> - At distance 5, the position is (5.0, 0.0), and the two nearest waypoints are both 2.0 miles away, exceeding the threshold, so the result is -1.
> - At distance 6, the position is (6.0, 0.0), and waypoint 2 at (7,0) is 1.0 mile away, within threshold, so the result is 2.

**Example 2:**
> **Input:** coordinates = [[0, 0], [4, 0]], distances = [4], threshold = 0.01
> **Output:** [1]

**Example 3:**
> **Input:** coordinates = [[0, 0], [5, 0], [5, 5]], distances = [3, 5, 8], threshold = 2.0
> **Output:** [1, 1, 2]

## 推荐算法

**用累计路程定位线段，插值后遍历所有路标**

沿路线走过的距离决定当前位置，直线距离才决定最近路标。路线可能折回，因此最近点未必是所在路段的端点。查询里程递增，定位用的线段指针只需前进。

路标数 n，查询数 m。定位总时间 O(n + m)，计入逐点比较的总时间 O(nm)，额外空间 O(n)，结果空间 O(m)。

## 伪代码

```text
从起点的 0 开始，逐段累加两端点的欧氏距离，得到各路标里程
从第一段开始，按给定顺序查看查询里程 d
    若还有下一段且当前段终点里程不大于 d，持续前移到下一段
    用「d 减段首里程」除以段长，按这一比例在两端坐标间插值
    将候选下标设为 -1，最小距离平方设为无穷大
    按下标升序计算当前位置到每个路标的距离平方
        只有不超过阈值平方且严格更近才更新，等距时保留较小下标
    记录本次候选下标
按查询顺序返回下标数组
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int[] findNearestCheckpoints(int[][] coordinates, int[] distances, double threshold) {
        int n = coordinates.length;
        int m = distances.length;

        double[] pathLen = new double[n];
        for (int i = 1; i < n; i++) {
            double dx = coordinates[i][0] - coordinates[i - 1][0];
            double dy = coordinates[i][1] - coordinates[i - 1][1];
            pathLen[i] = pathLen[i - 1] + Math.sqrt(dx * dx + dy * dy);
        }

        double thresholdSq = threshold * threshold;
        int[] result = new int[m];
        int segIdx = 0;

        for (int qi = 0; qi < m; qi++) {
            double dist = distances[qi];

            while (segIdx < n - 2 && pathLen[segIdx + 1] <= dist) {
                segIdx++;
            }

            double segLen = pathLen[segIdx + 1] - pathLen[segIdx];
            double t = (dist - pathLen[segIdx]) / segLen;
            double cx = coordinates[segIdx][0] + t * (coordinates[segIdx + 1][0] - coordinates[segIdx][0]);
            double cy = coordinates[segIdx][1] + t * (coordinates[segIdx + 1][1] - coordinates[segIdx][1]);

            // Find nearest waypoint within threshold; ties resolved by smaller index
            int nearestIdx = -1;
            double nearestDistSq = Double.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                double dx = coordinates[i][0] - cx;
                double dy = coordinates[i][1] - cy;
                double dSq = dx * dx + dy * dy;
                if (dSq <= thresholdSq && dSq < nearestDistSq) {
                    nearestDistSq = dSq;
                    nearestIdx = i;
                }
            }

            result[qi] = nearestIdx;
        }

        return result;
    }
}
```

## Signature

```java
public int[] findNearestCheckpoints(int[][] coordinates, int[] distances, double threshold)
```

## Test cases

**Case 1**

```
Input:    coordinates = [[0, 0], [3, 0], [7, 0]]
Input:    distances = [2, 5, 6]
Input:    threshold = 1.5
Expected: [1, -1, 2]
```

**Case 2**

```
Input:    coordinates = [[0, 0], [4, 0]]
Input:    distances = [4]
Input:    threshold = 0.01
Expected: [1]
```

**Case 3**

```
Input:    coordinates = [[0, 0], [5, 0], [5, 5]]
Input:    distances = [3, 5, 8]
Input:    threshold = 2
Expected: [1, 1, 2]
```

**Case 4**

```
Input:    coordinates = [[0, 0], [3, 4], [6, 0]]
Input:    distances = [4, 8]
Input:    threshold = 1.5
Expected: [1, -1]
```

**Case 5**

```
Input:    coordinates = [[0, 0], [5, 0], [10, 0]]
Input:    distances = [2, 8]
Input:    threshold = 0.5
Expected: [-1, -1]
```

**Case 6**

```
Input:    coordinates = [[0, 0], [5, 0]]
Input:    distances = [3]
Input:    threshold = 2
Expected: [1]
```

**Case 7**

```
Input:    coordinates = [[0, 0], [1, 0]]
Input:    distances = [1]
Input:    threshold = 0.01
Expected: [1]
```

**Case 8**

```
Input:    coordinates = [[0, 0], [2, 0]]
Input:    distances = [1]
Input:    threshold = 5
Expected: [0]
```
