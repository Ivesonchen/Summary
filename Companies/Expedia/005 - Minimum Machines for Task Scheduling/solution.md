# Minimum Machines for Task Scheduling

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | EASY |
| Topics | GREEDY, SORTING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/6a04d73e3141bbc31efdd5be/practice?questionId=6a04d7ad3141bbc31efdd5c2 |

## Problem

*(This question is a variation of the LeetCode question [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A resource estimation service needs to determine how many machines are required to run a set of tasks. Each task occupies **exactly one** machine for the duration of its time interval, and a machine can run **at most one** task at any given time.

Given `n` tasks where the `$$i^{\text{th}}$$` task runs during the **inclusive** interval `[start[i], end[i]]`, find the **minimum** number of machines required to run all tasks without conflict.

Two tasks conflict if they share any time unit. Because intervals are inclusive on both ends, a task ending at time `t` and a task starting at time `t` are considered to overlap and **cannot** share a machine.

**Constraints:**
- 1 ≤ `n` ≤ 10<sup>5</sup>
- `start.length` == `end.length` == `n`
- 0 ≤ `start[i]` ≤ `end[i]` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** start = [1, 8, 3, 9, 6], end = [7, 9, 6, 14, 7]
> **Output:** 3
> **Explanation:** At time unit 6, three tasks are simultaneously active: [1, 7], [3, 6], and [6, 7]. Because the intervals are inclusive, all three occupy time 6 at once. No schedule can avoid this three-way conflict, so 3 machines are required.

**Example 2:**
> **Input:** start = [1, 2, 2], end = [2, 2, 3]
> **Output:** 3

**Example 3:**
> **Input:** start = [1, 5, 10], end = [3, 7, 12]
> **Output:** 1

## 推荐算法

**分别排序开始和结束时间，双指针统计最大并发数**

同一时刻同时运行多少个任务，就至少需要多少台机器。一个任务结束后机器可用于下一个任务，所以峰值也足够。这里两端都包含在任务内，同一时刻必须先处理开始事件，不能提前释放机器。

设任务数为 n。排序时间 O(n log(n + 1))，双指针扫描时间 O(n)，复制的两个时间数组共占 O(n) 空间。

## 伪代码

```text
复制开始时间和结束时间，各自升序排序
两个指针分别指向最早开始和最早结束事件，占用数和峰值都设为零
只要还有未处理的开始事件就比较两个时间
    若下次开始不晚于下次结束，占用数加一，更新峰值，移动开始指针
    否则先释放一台机器，占用数减一，移动结束指针
所有任务都已开始后峰值不再增加，返回峰值
```

## Solution

```java
import java.util.*;

class Solution {
    public int getMinMachines(int[] start, int[] end) {
        int n = start.length;

        int[] sortedStart = start.clone();
        int[] sortedEnd = end.clone();
        Arrays.sort(sortedStart);
        Arrays.sort(sortedEnd);

        int i = 0;
        int j = 0;
        int current = 0;
        int max = 0;

        while (i < n) {
            // Inclusive intervals: a task starting at time t conflicts with a task ending at time t.
            if (sortedStart[i] <= sortedEnd[j]) {
                current = current + 1;
                if (current > max) {
                    max = current;
                }
                i = i + 1;
            } else {
                current = current - 1;
                j = j + 1;
            }
        }

        return max;
    }
}
```

## Signature

```java
public int getMinMachines(int[] start, int[] end)
```

## Test cases

**Case 1**

```
Input:    start = [1, 8, 3, 9, 6]
Input:    end = [7, 9, 6, 14, 7]
Expected: 3
```

**Case 2**

```
Input:    start = [1, 2, 2]
Input:    end = [2, 2, 3]
Expected: 3
```

**Case 3**

```
Input:    start = [1, 5, 10]
Input:    end = [3, 7, 12]
Expected: 1
```

**Case 4**

```
Input:    start = [1, 2, 3, 4, 5]
Input:    end = [10, 10, 10, 10, 10]
Expected: 5
```

**Case 5**

```
Input:    start = [1, 5, 10]
Input:    end = [5, 10, 15]
Expected: 2
```

**Case 6**

```
Input:    start = [1, 2, 7, 12]
Input:    end = [20, 5, 10, 15]
Expected: 2
```

**Case 7**

```
Input:    start = [0]
Input:    end = [1000000000]
Expected: 1
```

**Case 8**

```
Input:    start = [1, 2, 3, 8, 9, 10]
Input:    end = [5, 4, 6, 12, 13, 14]
Expected: 3
```
