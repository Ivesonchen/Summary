# Snowy Mountain Path with Melting

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68f29dd2f567e950995157e9/practice?questionId=68f29e6ef567e950995157ea |

## Problem

You are hiking along a straight mountain trail with `n` points, labeled from `0` to `n - 1`. The **base elevation** for each point is given in the array `base`, where `base[i]` is the elevation of point `i`.

Over a sequence of days, snow can accumulate and melt at each point. The amount of new snow on each day is provided in a 2D array `snow`, where `snow[d][i]` represents the amount of snow that falls at point `i` on day `d`.

Snow accumulation and melting follow these rules:

* Snow at each point adds to any previous snow. If `x` units of snow fall at point `i` on a given day, its accumulated snow increases by `x`.
* If a point experiences two consecutive days with zero snowfall, starting from the **third** successive no-snow day, the snow at that point begins to melt, decreasing by exactly `1` unit per day. Accumulated snow never drops below zero.

At any time, the **actual elevation** of point `i` is the sum of its base elevation and its accumulated snow.

Each day, you may attempt to hike from point `0` to point `n - 1`. You can move forward from point `i` to point `i + 1` only if the actual elevation at `i + 1` is **at most** `1` unit higher than at `i`. If the actual elevation at `i + 1` is strictly higher than at `i`, the difference adds to your **climb cost** for that day. Moving downhill or on flat terrain does not increase climb cost. The hike for that day is not possible if any step violates the climb limit.

Your task is to find the **earliest** day (the smallest day index) on which the hike is possible, among those with the **minimum** total climb cost. If there are multiple days with the same minimum climb cost, return the earliest one. If no day allows a valid hike, return `-1`.

**Constraints:**

* `$$1$$` ≤ `n` ≤ `$$10^4$$`
* `$$1$$` ≤ `days` ≤ `$$10^4$$`
* `$$0$$` ≤ `base[i]` ≤ `$$10^4$$`
* `$$0$$` ≤ `snow[d][i]` ≤ `$$10^4$$`

**Example 1:**

> **Input:** base = [0, 3, 4, 3], snow = [[1, 0, 0, 0], [1, 0, 0, 0]]
> **Output:** 1
> **Explanation:**
> * Day 0: Actual evaluation is [1, 3, 4, 3]. From 0 to 1, elevation increases by 2, which is more than allowed, so hike is not possible.
> * Day 1: Actual evaluation is [2, 3, 4, 3]. All climbs are at most 1. The total climb cost is 2.

**Example 2:**

> **Input:** base = [0, 1, 2, 3], snow = [[0, 0, 0, 0], [1, 1, 1, 0], [1, 1, 0, 0]]
> **Output:** 2

**Example 3:**

> **Input:** base = [0, 0, 5], snow = [[1, 0, 0], [1, 1, 0], [0, 1, 0]]
> **Output:** -1

## 推荐算法

**逐点模拟积雪变化，逐日比较可行路线的爬升量**

每个地点何时开始融雪取决于它自己连续没下雪的天数。先更新完当天所有地点，再检查唯一的前进路线。即使当天走不通，雪量也必须留给明天。只在总爬升严格变小时换答案，自然保留最早的一天。

地点数 n，天数 D。时间 O(Dn)，积雪和连续无雪天数两个数组占空间 O(n)。

## 伪代码

```text
把各点积雪和连续无雪天数清零，最佳日设为 −1，最低费用设为无穷
按下标从 0 开始逐日处理
    对每个地点，有降雪就累加积雪并清零无雪天数
        否则无雪天数加 1，从连续第三天起每天融 1，最低到 0
    当天费用从 0 开始，依次用基础高度加积雪比较相邻两点
        若下一点高出超过 1，当天不可行
        否则只累加正的高度差
    若当天可行且费用严格更低，更新最低费用和最佳日
返回最佳日
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findMinCostHikingDay(int[] base, int[][] snow) {
        int n = base.length;
        int days = snow.length;

        int[] accSnow = new int[n];
        int[] noSnowDays = new int[n];

        int bestDay = -1;
        int bestCost = Integer.MAX_VALUE;

        for (int d = 0; d < days; d++) {
            // Update snow accumulation and melting
            for (int i = 0; i < n; i++) {
                if (snow[d][i] > 0) {
                    accSnow[i] += snow[d][i];
                    noSnowDays[i] = 0;
                } else {
                    noSnowDays[i]++;
                    // Melting starts on the 3rd consecutive no-snow day
                    if (noSnowDays[i] >= 3 && accSnow[i] > 0) {
                        accSnow[i]--;
                    }
                }
            }

            // Check hiking feasibility and calculate climb cost
            boolean canHike = true;
            int climbCost = 0;

            for (int i = 0; i < n - 1; i++) {
                int currElev = base[i] + accSnow[i];
                int nextElev = base[i + 1] + accSnow[i + 1];

                // Can only climb at most 1 unit
                if (nextElev > currElev + 1) {
                    canHike = false;
                    break;
                }

                if (nextElev > currElev) {
                    climbCost += nextElev - currElev;
                }
            }

            // Update best day if this day has lower cost
            if (canHike && climbCost < bestCost) {
                bestDay = d;
                bestCost = climbCost;
            }
        }

        return bestDay;
    }
}
```

## Signature

```java
public int findMinCostHikingDay(int[] base, int[][] snow)
```

## Test cases

**Case 1**

```
Input:    base = [0, 3, 4, 3]
Input:    snow = [[1, 0, 0, 0], [1, 0, 0, 0]]
Expected: 1
```

**Case 2**

```
Input:    base = [0, 1, 2, 3]
Input:    snow = [[0, 0, 0, 0], [1, 1, 1, 0], [1, 1, 0, 0]]
Expected: 2
```

**Case 3**

```
Input:    base = [0, 0, 5]
Input:    snow = [[1, 0, 0], [1, 1, 0], [0, 1, 0]]
Expected: -1
```

**Case 4**

```
Input:    base = [0, 0, 0]
Input:    snow = [[0, 3, 0], [0, 0, 0], [0, 0, 0], [0, 0, 0], [0, 0, 0]]
Expected: 4
```

**Case 5**

```
Input:    base = [0, 1, 1, 0]
Input:    snow = [[0, 1, 0, 0], [1, 0, 0, 0], [0, 0, 0, 1]]
Expected: 1
```

**Case 6**

```
Input:    base = [0, 2, 1, 4, 3, 5]
Input:    snow = [[0, 0, 0, 0, 0, 0], [1, 0, 1, 0, 1, 0], [1, 0, 1, 0, 1, 0], [1, 1, 1, 1, 1, 1]]
Expected: 2
```

**Case 7**

```
Input:    base = [5]
Input:    snow = [[0], [1]]
Expected: 0
```

**Case 8**

```
Input:    base = [0, 5]
Input:    snow = [[0, 0], [0, 0], [1, 0]]
Expected: -1
```
