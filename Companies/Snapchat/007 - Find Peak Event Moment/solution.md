# Find Peak Event Moment

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/69279c3a9c0536c47b291a7f/practice?questionId=69279ce99c0536c47b291a80 |

## Problem

*(This question is a variation of the LeetCode question [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are organizing an exclusive event where each guest's attendance is tracked by their entry and exit times. For every guest, you are given a pair `[entry, exit)`, indicating that this guest is present at every integer time `t` such that  `entry ≤ t < exit`.

Given a list `times` representing the attendance intervals of all guests, your task is to find the **earliest** time at which the **maximum** number of guests are present **simultaneously**.

Return the **earliest** time when this maximum attendance occurs.

**Constraints:**
- 1 ≤ `times.length` ≤ `$${10^5}$$`
- 0 ≤ `entry` < `exit` ≤ `$$10^9$$` for every `times[i]`

**Example 1:**
> **Input:** times = [[1, 3], [2, 4]]
> **Output:** 2
> **Explanation:**
> - At time 1, guest 0 is present.
> - At time 2, both guests are present (maximum of 2).
> - At time 3, only guest 1 remains.

**Example 2:**
> **Input:** times = [[1, 4], [2, 5], [9, 12], [5, 9]]
> **Output:** 2

**Example 3:**
> **Input:** times = [[5, 10], [10, 15], [10, 20]]
> **Output:** 10

## 推荐算法

**把入场和离场拆成事件，按时间扫描人数峰值**

出席区间包含开始时刻，不包含结束时刻。若有人同一时刻离场和入场，先扣离场人数，才不会把两批人误算为同时在场。只在人数严格刷新最高值时改写时刻，便能保留最早的峰值。

设有 n 位来宾。排序 2n 个事件用时 O(n log n)，扫描时间 O(n)，空间 O(n)。

## 伪代码

```text
为每位来宾记录入场时刻的 +1 和离场时刻的 −1
按时刻升序排列，同一时刻的 −1 放在 +1 之前
在场人数和最高人数都从 0 开始
依次处理事件，把本次变化加到在场人数
    若在场人数严格大于最高人数，同时记下新人数和当前时刻
返回首次达到最高人数的时刻
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findPeakMoment(int[][] times) {
        List<int[]> events = new ArrayList<>();

        for (int[] time : times) {
            events.add(new int[] {time[0], 1}); // entry event
            events.add(new int[] {time[1], -1}); // exit event
        }

        // Sort by time; if same time, exits (-1) before entries (1)
        Collections.sort(events, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        int currentCount = 0;
        int maxCount = 0;
        int result = 0;

        for (int[] event : events) {
            currentCount += event[1];
            // Update result when we find a higher count
            if (currentCount > maxCount) {
                maxCount = currentCount;
                result = event[0];
            }
        }

        return result;
    }
}
```

## Signature

```java
public int findPeakMoment(int[][] times)
```

## Test cases

**Case 1**

```
Input:    times = [[1, 3], [2, 4]]
Expected: 2
```

**Case 2**

```
Input:    times = [[1, 4], [2, 5], [9, 12], [5, 9]]
Expected: 2
```

**Case 3**

```
Input:    times = [[5, 10], [10, 15], [10, 20]]
Expected: 10
```

**Case 4**

```
Input:    times = [[1, 5], [2, 6], [3, 7], [4, 8], [10, 15]]
Expected: 4
```

**Case 5**

```
Input:    times = [[0, 100], [10, 90], [20, 80], [30, 70], [40, 60]]
Expected: 40
```

**Case 6**

```
Input:    times = [[5, 10]]
Expected: 5
```

**Case 7**

```
Input:    times = [[1, 2], [3, 4], [5, 6]]
Expected: 1
```

**Case 8**

```
Input:    times = [[5, 10], [5, 15], [5, 20]]
Expected: 5
```
