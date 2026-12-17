# Find Smallest Hub

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | TWO_POINTER, GREEDY |
| Interview stage | ONSITE, SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/687e85af7bd121d1f502da8f/practice?questionId=687e85b47bd121d1f502da90 |

## Problem

A cloud provider needs to schedule a new computing task on one of its available server hubs. Your goal is to design an algorithm that selects the most efficient hub for the job based on capacity and availability.

You are given `n` hubs, indexed from `0` to `n - 1`. You are provided with the following information:
- An integer array `capacities` of length `n`, where `capacities[i]` is the total processing capacity of hub `i`.
- A 2D array of strings `intervals`, where `intervals[i]` contains a list of strings representing time intervals already booked on hub `i`. Each interval is a string in the format `"start:end"`, indicating a booking from `start` to `end` (inclusive).
- An integer `requiredCapacity`, which is the processing capacity needed for the new task.
- A string `taskInterval` in the format `"start:end"`, representing the start and end time for the new task, inclusive.

You need to find the index of a hub that meets all of the following criteria:
1. Its capacity is sufficient for the task (i.e., `capacities[i] >= requiredCapacity`).
2. It has no scheduling conflicts (i.e., the `taskInterval` does not overlap with any of the existing intervals for that hub).
3. Among all hubs that satisfy the first two conditions and have the **smallest** capacity.

If multiple hubs satisfy all three conditions and share the same minimal capacity, you should return the one with the **smallest** index. If no hub meets the requirements, return `-1`.

Notice that two intervals `[a, b]` and `[c, d]` are considered overlapping if `a < d` and `c < b`.

**Constraints**
-  `capacities` and `intervals` have the same length.

**Example 1:**
> **Input:** capacities = [100, 150, 90, 200], intervals = [["10:20"], ["15:25"], ["5:15", "25:35"], ["0:40"]], requiredCapacity = 100, taskInterval = "21:24"
> **Output:** 1
> **Explanation:**
> - Hub 0: Capacity (100) meets the requirement. The task interval [21, 24] does not overlap with the booked interval [10, 20] because 20 < 21. This hub is a valid candidate.
> - Hub 1: Capacity (150) is sufficient, but the task [21, 24] overlaps with its booked interval [15, 25]. This hub is not available.
> - Hub 2: Capacity (90) is less than the required capacity of 100. This hub is not suitable.
> - Hub 3: Capacity (200) is sufficient, but the task [21, 24] overlaps with its booked interval [0, 40]. This hub is not available.
>
>The only valid hub is Hub 0. Therefore, the output is 0.

**Example 2:**
> **Input:** capacities = [150, 100, 200, 100], intervals = [["10:20"], [], ["0:100"], []], requiredCapacity = 100, taskInterval = "30:40"
> **Output:** 1

**Example 3:**
> **Input:** capacities = [100, 200], intervals = [["20:30"], []], requiredCapacity = 100, taskInterval = "10:20"
> **Output:** 0

## 推荐算法

**先筛容量和时间冲突，再保留最小可用容量**

容量充足并不等于可用，还要检查现有安排。把任务时间当作左闭右开区间，恰好首尾相接不算冲突。按下标递增扫描，只在容量严格更小时换答案，同容量自然保留较早的下标。

设有 n 个候选和 m 个预约区间，时间戳位数有界时，时间 O(n + m)，额外空间 O(1)。

## 伪代码

```text
解析任务的起止时间，先把最佳下标设为 −1
从小下标到大下标检查候选，容量不足就跳过
    逐个读取已有预约，若预约结束不晚于任务开始，或反之，则不冲突
    一旦遇到有交集的预约，立即放弃整个候选
    若没有冲突且容量比当前最优更小，就记住该容量和下标
返回保留的下标，没有可用候选则返回 −1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findSmallestHub(List<Integer> capacities, List<List<String>> intervals, int requiredCapacity, String taskInterval) {
        int bestIndex = -1;
        int bestCapacity = Integer.MAX_VALUE;
        String[] taskParts = taskInterval.split(":");
        int ts = Integer.parseInt(taskParts[0]);
        int te = Integer.parseInt(taskParts[1]);
        int n = capacities.size();

        for (int i = 0; i < n; i++) {
            int cap = capacities.get(i);
            if (cap < requiredCapacity) {
                continue;
            }

            boolean conflict = false;
            for (String str : intervals.get(i)) {
                String[] parts = str.split(":");
                int s = Integer.parseInt(parts[0]);
                int e = Integer.parseInt(parts[1]);
                // Overlap occurs unless (e <= ts) or (te <= s)
                if (!(e <= ts || te <= s)) {
                    conflict = true;
                    break;
                }
            }
            if (conflict) {
                continue;
            }

            if (cap < bestCapacity) {
                bestCapacity = cap;
                bestIndex = i;
            }
        }

        return bestIndex;
    }
}
```

## Signature

```java
public int findSmallestHub(List<Integer> capacities, List<List<String>> intervals, int requiredCapacity, String taskInterval)
```

## Test cases

**Case 1**

```
Input:    capacities = [100, 150, 90, 200]
Input:    intervals = [["10:20"], ["15:25"], ["5:15", "25:35"], ["0:40"]]
Input:    requiredCapacity = 100
Input:    taskInterval = "21:24"
Expected: 0
```

**Case 2**

```
Input:    capacities = [150, 100, 200, 100]
Input:    intervals = [["10:20"], [], ["0:100"], []]
Input:    requiredCapacity = 100
Input:    taskInterval = "30:40"
Expected: 1
```

**Case 3**

```
Input:    capacities = [100, 200]
Input:    intervals = [["20:30"], []]
Input:    requiredCapacity = 100
Input:    taskInterval = "10:20"
Expected: 0
```

**Case 4**

```
Input:    capacities = [4, 7, 9]
Input:    intervals = [[], ["2:6", "8:12"], ["0:5"]]
Input:    requiredCapacity = 10
Input:    taskInterval = "5:7"
Expected: -1
```

**Case 5**

```
Input:    capacities = [99, 500]
Input:    intervals = [[], []]
Input:    requiredCapacity = 100
Input:    taskInterval = "10:20"
Expected: 1
```

**Case 6**

```
Input:    capacities = [200, 300]
Input:    intervals = [["10:20", "80:90", "40:50"], []]
Input:    requiredCapacity = 150
Input:    taskInterval = "45:55"
Expected: 1
```

**Case 7**

```
Input:    capacities = [100, 100]
Input:    intervals = [["30:40"], []]
Input:    requiredCapacity = 100
Input:    taskInterval = "30:30"
Expected: 0
```
