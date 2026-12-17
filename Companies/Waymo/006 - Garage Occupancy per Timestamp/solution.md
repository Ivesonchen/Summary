# Garage Occupancy per Timestamp

| Field | Value |
| --- | --- |
| Company | Waymo |
| Difficulty | EASY |
| Topics | PREFIX_SUM |
| Interview stage | ONSITE |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/waymo/coding-questions/69b78e3f8a0eeb9897a8d2a4/practice?questionId=69b78e4e8a0eeb9897a8d2a5 |

## Problem

A parking garage tracks car occupancy across `n` discrete timestamps, labeled from `0` to `n - 1`. You are given `tickets`, where each ticket `[entry, exit]` indicates a car enters the garage at timestamp `entry` and exits at timestamp `exit`.

The occupancy count follows these rules:
- A car is counted in the garage starting at its `entry` timestamp.
- A car is still counted at its `exit` timestamp. The total does not decrease at exit time.
- The car is **no longer counted** starting at timestamp `exit + 1`.

Return an array `counts` of length `n` where `counts[t]` is the number of cars in the garage at timestamp `t`.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 0 ≤ `m` ≤ `$$10^5$$`, where `m` is the number of tickets
- 0 ≤ `entry` ≤ `exit` < `n`

**Example 1:**
> **Input:** n = 5, tickets = [[1, 3], [2, 4]]
> **Output:** [0, 1, 2, 2, 1]
> **Explanation:** The steps are as follows:
> - At timestamp 0, no cars are present.
> - At timestamp 1, the first car enters, giving a count of 1.
> - At timestamp 2, the second car also enters, raising the count to 2.
> - At timestamp 3, the first car's exit time has arrived but it is still counted, so the count remains 2.
> - At timestamp 4, the first car has already departed after timestamp 3, and only the second car remains at its exit timestamp, giving a count of 1.

**Example 2:**
> **Input:** n = 1, tickets = [[0, 0]]
> **Output:** [1]

**Example 3:**
> **Input:** n = 4, tickets = []
> **Output:** [0, 0, 0, 0]

## 推荐算法

**用差分数组记录入场与离场后一刻的数量变化**

停车票覆盖闭区间 [entry, exit]，离场时刻仍算在场。只需在入场时加一、离场下一刻减一。差分表多留一个位置，就能统一处理最后一刻才离场的车。

有 n 个时刻、m 张票。时间 O(n + m)，差分表和答案数组占空间 O(n)。

## 伪代码

```text
建立长度 n + 1 的全零变化表
对每张停车票
    在 entry 处加一
    在 exit + 1 处减一，允许写入额外的下标 n
当前车辆数从 0 开始，依次扫描时刻 0 至 n − 1
    加上本时刻的净变化，把更新后的车辆数存入答案
返回恰好 n 个时刻的在场数
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] garageOccupancyCounts(int n, int[][] tickets) {
        int[] diff = new int[n + 1];

        if (tickets != null) {
            for (int i = 0; i < tickets.length; i++) {
                int entry = tickets[i][0];
                int exit = tickets[i][1];

                diff[entry] = diff[entry] + 1;

                int next = exit + 1;
                if (next < diff.length) {
                    diff[next] = diff[next] - 1;
                }
            }
        }

        int[] counts = new int[n];
        int cur = 0;
        for (int t = 0; t < n; t++) {
            cur = cur + diff[t];
            counts[t] = cur;
        }

        return counts;
    }
}
```

## Signature

```java
public int[] garageOccupancyCounts(int n, int[][] tickets)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    tickets = [[1, 3], [2, 4]]
Expected: [0, 1, 2, 2, 1]
```

**Case 2**

```
Input:    n = 1
Input:    tickets = [[0, 0]]
Expected: [1]
```

**Case 3**

```
Input:    n = 4
Input:    tickets = []
Expected: [0, 0, 0, 0]
```

**Case 4**

```
Input:    n = 6
Input:    tickets = [[0, 2], [0, 2], [3, 5]]
Expected: [2, 2, 2, 1, 1, 1]
```

**Case 5**

```
Input:    n = 4
Input:    tickets = [[1, 3]]
Expected: [0, 1, 1, 1]
```

**Case 6**

```
Input:    n = 5
Input:    tickets = [[0, 0], [1, 1], [2, 2]]
Expected: [1, 1, 1, 0, 0]
```

**Case 7**

```
Input:    n = 7
Input:    tickets = [[1, 3], [3, 3], [0, 6]]
Expected: [1, 2, 2, 3, 1, 1, 1]
```
