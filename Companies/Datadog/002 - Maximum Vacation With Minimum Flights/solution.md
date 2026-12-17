# Maximum Vacation With Minimum Flights

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/69952fd9312381f4e70fdb57/practice?questionId=69953e87312381f4e70fdb95 |

## Problem

*(This question is a variation of the LeetCode question [568. Maximum Vacation Days](https://leetcode.com/problems/maximum-vacation-days/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A travel enthusiast is planning a long vacation that spans `n` consecutive weeks across `m` different cities, numbered from `0` to `m - 1`. The traveller starts in city `0` at the beginning of the trip (before the first week begins).

The region has an exceptionally well-connected air transit network: there is a direct flight between every pair of cities. As a result, at the start of each week, the traveller can choose to either stay in the current city or fly to any other city. Each flight to a different city counts as exactly one flight. Staying in the same city does not count as a flight.

Each city offers a different number of available vacation days depending on the time of year. You are given a 2D integer array `days` of size `n x m`, where `days[i][j]` represents the number of vacation days the traveller can enjoy in city `j` during week `i`. During each week, the traveller stays in exactly one city and earns the vacation days that city offers for that week.

The traveller has two goals, in order of priority:

1. **Maximize** the total vacation days earned over all `n` weeks.
2. Among all plans that achieve the **maximum** total vacation days, **minimize** the total number of flights taken.

Return the result as an integer array of length two: `[maxVacationDays, minFlights]`, where `maxVacationDays` is the **maximum** total vacation days achievable, and `minFlights` is the **fewest** flights needed among all plans that achieve that maximum.

**Constraints:**

- 1 ≤ `n` ≤ 50
- 1 ≤ `m` ≤ 50
- 0 ≤ `days[i][j]` ≤ 7

**Example 1:**
> **Input:** days = [[1, 5, 3], [2, 1, 4], [3, 6, 1]]
> **Output:** [15, 3]
> **Explanation:** There are 3 cities and 3 weeks. The traveller starts in city 0:
> * During week 0, the traveller flies from city 0 to city 1, where 5 vacation days are available, earning 5 days.
> * At the start of week 1, the traveller flies from city 1 to city 2, where 4 vacation days are available, earning 4 days.
> * At the start of week 2, the traveller flies from city 2 back to city 1, where 6 vacation days are available, earning 6 days.
>
> In total, the traveler earns 5 + 4 + 6 = 15 vacation days and takes 3 flights. No other itinerary yields more than 15 total vacation days, so the result is [15, 3].

**Example 2:**
> **Input:** days = [[3, 3], [3, 3]]
> **Output:** [6, 0]

**Example 3:**
> **Input:** days = [[7, 0], [0, 7]]
> **Output:** [14, 1]

## 推荐算法

**按周做动态规划，先最大化假期，再最大化航班数的相反数**

到同一周末、同一城市的两种方案，后续选择完全相同。只保留假期更多的方案，假期相同就保留航班更少的方案。把每次飞行记作负一，比较两个分量时就都取较大值。

设有 n 周、m 座城市。每周枚举出发和到达城市，时间 O(nm²)，仅保存相邻两周的状态，空间 O(m)。

## 伪代码

```text
第一周枚举所在城市，记录该周假期和航班分，城市 0 得 0 分，其他城市得 -1 分
从第二周起，每周新建一张按目的城市分列的表
    对每个目的城市，枚举上周末可能所在的城市
        候选假期 ← 上周累计假期加本周目的城市的假期
        候选航班分 ← 上周航班分，换城市时再减一
        先比假期再比航班分，把较大的二元组留在新表里
    用新表替换旧表
从最后一周各城市中按同一规则选最优项，返回累计假期和航班分的相反数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int[] maxVacationDays(int[][] days) {
        int n = days.length;
        int m = days[0].length;

        // dp[city] = [totalDays, -totalFlights] — maximize via custom comparison
        int[][] dp = new int[m][2];
        for (int j = 0; j < m; j++) {
            dp[j][0] = days[0][j];
            dp[j][1] = (j == 0) ? 0 : -1;
        }

        for (int week = 1; week < n; week++) {
            int[][] newDp = new int[m][2];
            for (int dst = 0; dst < m; dst++) {
                newDp[dst][0] = -1;
                newDp[dst][1] = 0;
            }

            for (int dst = 0; dst < m; dst++) {
                for (int src = 0; src < m; src++) {
                    int flightCost = (src == dst) ? 0 : -1;
                    int[] candidate = {dp[src][0] + days[week][dst], dp[src][1] + flightCost};

                    // Compare tuples: first by totalDays, then by -totalFlights
                    if (candidate[0] > newDp[dst][0] ||
                        (candidate[0] == newDp[dst][0] && candidate[1] > newDp[dst][1])) {
                        newDp[dst][0] = candidate[0];
                        newDp[dst][1] = candidate[1];
                    }
                }
            }
            dp = newDp;
        }

        // Find the best result
        int[] best = dp[0];
        for (int i = 1; i < m; i++) {
            if (dp[i][0] > best[0] || (dp[i][0] == best[0] && dp[i][1] > best[1])) {
                best = dp[i];
            }
        }

        return new int[]{best[0], -best[1]};
    }
}
```

## Signature

```java
public int[] maxVacationDays(int[][] days)
```

## Test cases

**Case 1**

```
Input:    days = [[1, 5, 3], [2, 1, 4], [3, 6, 1]]
Expected: [15, 3]
```

**Case 2**

```
Input:    days = [[7, 0], [0, 7]]
Expected: [14, 1]
```

**Case 3**

```
Input:    days = [[3, 3], [3, 3]]
Expected: [6, 0]
```

**Case 4**

```
Input:    days = [[5, 5], [3, 3]]
Expected: [8, 0]
```

**Case 5**

```
Input:    days = [[1, 2, 3, 4], [4, 3, 2, 1], [1, 1, 5, 1], [2, 6, 1, 1]]
Expected: [19, 4]
```

**Case 6**

```
Input:    days = [[5], [3], [7]]
Expected: [15, 0]
```

**Case 7**

```
Input:    days = [[2, 8, 5]]
Expected: [8, 1]
```

**Case 8**

```
Input:    days = [[4]]
Expected: [4, 0]
```
