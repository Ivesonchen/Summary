# Camera Motion Detection

| Field | Value |
| --- | --- |
| Company | Verkada |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/verkada/coding-questions/6a08df5bbd4165b6d480ff96/practice?questionId=6a08df61bd4165b6d480ff97 |

## Problem

*(This question is a variation of the LeetCode question [986. Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A surveillance camera produces a chronologically ordered time series of readings, where each reading captures a timestamp and a motion intensity value. Given the readings and a sensitivity `threshold`, find all contiguous time periods during which the camera's motion intensity is **at or above** the threshold.

A motion period starts at the first reading that meets or exceeds `threshold` and ends at the last one in the unbroken run, regardless of gaps between adjacent timestamps. Both endpoints are inclusive, so a single qualifying reading produces a valid period `[t, t]`.

Given two parallel arrays `times` and `intensities` and a `threshold`, return all motion periods as `[start, end]` pairs sorted by start time. Return an empty array if no reading meets the threshold.

**Constraints:**
- 1 ≤ `times.length` ≤ 10<sup>5</sup>
- 1 ≤ `times[i]` ≤ 10<sup>9</sup>
- `times` is strictly increasing
- 0.0 ≤ `intensities[i]` ≤ 1.0
- 0.0 ≤ `threshold` ≤ 1.0

**Example 1:**
> **Input:** times = [2, 7, 10, 11, 16], intensities = [0.5, 0.8, 0.9, 0.9, 0.4], threshold = 0.8
> **Output:** [[7, 11]]
> **Explanation:**
> <img src="https://assets.hack2hire.com/post/6a08df5bbd4165b6d480ff96/2bf4bed8-c2e0-44a0-8865-f2a143e194fc_20260604.png" alt="" height="280"/>
> The readings at times 7 (0.8), 10 (0.9), and 11 (0.9) are all at or above 0.8, forming one contiguous active run. The readings at times 2 and 16 fall below the threshold, so the only motion period is [7, 11].

**Example 2:**
> **Input:** times = [1, 5, 11, 15, 17, 25, 27, 36], intensities = [0.4, 0.2, 0.9, 0.9, 0.8, 0.5, 0.8, 0.9], threshold = 0.8
> **Output:** [[11, 17], [27, 36]]

**Example 3:**
> **Input:** times = [1, 5, 10, 15], intensities = [0.9, 0.4, 0.9, 0.4], threshold = 0.6
> **Output:** [[1, 1], [10, 10]]

## 推荐算法

**单趟扫描，把连续达标的采样合成闭区间**

连续性由采样顺序决定，不要求时间戳相差一秒。只要中间没有低于阈值的读数，就一直更新区间终点。只有一条达标读数时，起点和终点相同，也要输出。

有 n 条读数、p 个达标区间。时间 O(n)，扫描状态占空间 O(1)，含返回区间的空间 O(p + 1)。

## 伪代码

```text
按时间顺序逐条读取时刻与强度，初始没有进行中的区间
    若强度大于或等于阈值
        若尚未进入区间，就把本时刻记为起点
        把终点更新为本时刻
    若强度低于阈值且已有区间，输出已有起止时刻并关闭区间
读完后若仍有未关闭区间，补入结果
按发现顺序返回所有闭区间，没有达标读数则返回空数组
```

## Solution

```java
import java.util.*;

class Solution {
    public int[][] getMotionPeriods(int[] times, double[] intensities, double threshold) {
        List<int[]> periods = new ArrayList<>();

        int n = times.length;
        boolean inPeriod = false;
        int periodStart = 0;
        int periodEnd = 0;

        for (int i = 0; i < n; i++) {
            double value = intensities[i];
            int time = times[i];

            if (value >= threshold) {
                if (!inPeriod) {
                    periodStart = time;
                    inPeriod = true;
                }
                periodEnd = time;
            } else {
                if (inPeriod) {
                    periods.add(new int[] {periodStart, periodEnd});
                    inPeriod = false;
                }
            }
        }

        if (inPeriod) {
            periods.add(new int[] {periodStart, periodEnd});
        }

        return periods.toArray(new int[0][]);
    }
}
```

## Signature

```java
public int[][] getMotionPeriods(int[] times, double[] intensities, double threshold)
```

## Test cases

**Case 1**

```
Input:    times = [2, 7, 10, 11, 16]
Input:    intensities = [0.5, 0.8, 0.9, 0.9, 0.4]
Input:    threshold = 0.8
Expected: [[7, 11]]
```

**Case 2**

```
Input:    times = [1, 5, 11, 15, 17, 25, 27, 36]
Input:    intensities = [0.4, 0.2, 0.9, 0.9, 0.8, 0.5, 0.8, 0.9]
Input:    threshold = 0.8
Expected: [[11, 17], [27, 36]]
```

**Case 3**

```
Input:    times = [1, 5, 10, 15]
Input:    intensities = [0.9, 0.4, 0.9, 0.4]
Input:    threshold = 0.6
Expected: [[1, 1], [10, 10]]
```

**Case 4**

```
Input:    times = [1, 2, 3, 4, 5]
Input:    intensities = [0.9, 0.95, 0.85, 1, 0.8]
Input:    threshold = 0.5
Expected: [[1, 5]]
```

**Case 5**

```
Input:    times = [1, 2, 3, 4, 5, 6, 7]
Input:    intensities = [0.4, 0.41, 0.39, 0.4, 0.4, 0.2, 0.4]
Input:    threshold = 0.4
Expected: [[1, 2], [4, 5], [7, 7]]
```

**Case 6**

```
Input:    times = [5]
Input:    intensities = [0.3]
Input:    threshold = 0.3
Expected: [[5, 5]]
```

**Case 7**

```
Input:    times = [1, 3, 5]
Input:    intensities = [0.1, 0.2, 0.3]
Input:    threshold = 0.5
Expected: []
```

**Case 8**

```
Input:    times = [1, 10, 20, 100]
Input:    intensities = [0.1, 0.8, 0.9, 0.2]
Input:    threshold = 0.5
Expected: [[10, 20]]
```
