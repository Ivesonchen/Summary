# Fill Layover With Experiences

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/6a0226da2608e589a944a228/practice?questionId=6a0226e62608e589a944a229 |

## Problem

*(This question is a variation of the LeetCode question [322. Coin Change](https://leetcode.com/problems/coin-change/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You have an X-hour layover and want to fill the time entirely with rental experiences. Each experience has a fixed duration in hours, and you may book the same experience more than once. Your goal is to use the **minimum** number of bookings so that they sum to exactly `totalHours` hours.

Given an array `experiences` of experience durations and a target layover length `totalHours`, return the **minimum** number of bookings needed to fill exactly `totalHours` hours. If no combination of bookings sums to exactly `totalHours`, return `0`.

**Constraints:**
- 1 ≤ `experiences.length` ≤ 100
- 0.1 ≤ `experiences[i]` ≤ 24.0
- 0.1 ≤ `totalHours` ≤ 24.0
- All values have **at most one decimal place** (e.g., `2.0`, `3.6`).
- The same experience may be booked any number of times.

**Example 1:**
> **Input:** experiences = [3.0, 2.0], totalHours = 7.0
> **Output:** 3
> **Explanation:** The minimal number of bookings is achieved by combining 2.0 + 2.0 + 3.0 = 7.0, which uses 3 bookings.

**Example 2:**
> **Input:** experiences = [1.0, 3.0, 4.0], totalHours = 6.0
> **Output:** 2

**Example 3:**
> **Input:** experiences = [1.5, 2.0, 2.5, 4.0], totalHours = 13.0
> **Output:** 4

## 推荐算法

**把时长转成整数，以最后一次预订做完全背包**

题目把时长限制到十分之一小时，先统一单位，避免小数累加影响“恰好填满”的判断。假设最后一个项目长 d，只需知道此前恰好填满 t − d 最少要订几次。按时长递增计算，允许重复选同一项目。

设 T 为总时长换算后的单位数，m 为可选体验数。时间 O(Tm)，空间 O(T)。

## 伪代码

```text
把总时长和各项目时长乘十并四舍五入，得到整数单位
填满 0 个单位不需要预订，其他总时长先标成不可达
从小到大计算每个时长 t：
    尝试把每个时长为 d 的项目放在最后
    若 t ≥ d 且 t − d 可达，用此前最少次数加一来更新 t
若目标仍不可达则返回 0，否则返回目标的最少次数
```

## Solution

```java
import java.util.*;

class Solution {

    public int fillLayover(double[] experiences, double totalHours) {
        int target = (int) Math.round(totalHours * 10);
        int[] dp = new int[target + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int t = 1; t <= target; t++) {
            for (double exp : experiences) {
                int units = (int) Math.round(exp * 10);
                if (t >= units && dp[t - units] != Integer.MAX_VALUE) {
                    dp[t] = Math.min(dp[t], dp[t - units] + 1);
                }
            }
        }

        return dp[target] == Integer.MAX_VALUE ? 0 : dp[target];
    }
}
```

## Signature

```java
public int fillLayover(double[] experiences, double totalHours)
```

## Test cases

**Case 1**

```
Input:    experiences = [3, 2]
Input:    totalHours = 7
Expected: 3
```

**Case 2**

```
Input:    experiences = [1, 3, 4]
Input:    totalHours = 6
Expected: 2
```

**Case 3**

```
Input:    experiences = [1.5, 2, 2.5, 4]
Input:    totalHours = 13
Expected: 4
```

**Case 4**

```
Input:    experiences = [2, 3]
Input:    totalHours = 5.5
Expected: 0
```

**Case 5**

```
Input:    experiences = [2.5]
Input:    totalHours = 10
Expected: 4
```

**Case 6**

```
Input:    experiences = [2, 2, 3]
Input:    totalHours = 4
Expected: 2
```

**Case 7**

```
Input:    experiences = [5, 1]
Input:    totalHours = 1
Expected: 1
```

**Case 8**

```
Input:    experiences = [0.5, 1.5, 3.5, 5.5]
Input:    totalHours = 20
Expected: 4
```
