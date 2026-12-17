# Max Non-overlapping Tasks

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | EASY |
| Topics | GREEDY, SORTING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6827f586f13ac663af91d7a4/practice?questionId=6827f7c3f13ac663af91d7a5 |

## Problem

*(This question is a variation of the LeetCode question [435. Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an array `tasks` where each element is a pair `[start, end]` representing a task's start and end times. Two tasks overlap if one starts before the other ends.  Your goal is to select as many non‑overlapping tasks as possible. Return the **maximum** number of tasks you can schedule without any overlaps.

**Constraints:**

* `$$0$$` ≤ `tasks.length` ≤ `$$10^5$$`
* `$$0$$` ≤ `start` < `end` ≤ `$$10^9$$`

**Example 1:**

> **Input:** tasks = \[\[1, 3], \[1, 5], \[4, 6]]
> **Output:** 2
**Explanation:** A maximum of two tasks can be scheduled without overlapping: [1, 3] and [4, 6].

**Example 2:**

> **Input:** tasks = \[\[1,10], \[2,8], \[3,7], \[4,6]]
> **Output:** 1

**Example 3:**

> **Input:** tasks = \[\[1,2], \[3,4], \[5,6], \[7,8]]
> **Output:** 4

## 推荐算法

**按结束时间升序选择能接上的最早结束任务**

把任何最优安排的首项换成更早结束的可选任务，都不会挤掉后面的任务。对空余时间重复这个选择，就能保留最多任务。一个任务结束的时刻允许另一个任务开始。

设任务数为 n。排序和扫描时间 O(1+n log(n+1))，Java 对对象数组排序最坏需要 O(n) 辅助空间，扫描本身空间 O(1)。

## 伪代码

```text
任务列表为空就返回 0
按结束时间升序排列任务，选第一项，记下其结束时刻，计数设为 1
依次查看其余任务
    若开始时间早于上个已选任务的结束时间，就跳过
    否则选中它，计数加 1，并将结束时刻更新为本项终点
返回选中任务数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int maxTasks(int[][] tasks) {
        if (tasks == null || tasks.length == 0) {
            return 0;
        }

        // Sort tasks based on end time
        Arrays.sort(tasks, (a, b) -> Integer.compare(a[1], b[1]));

        int count = 1;
        int endTime = tasks[0][1];

        // Iterate through sorted tasks and include non-overlapping ones
        for (int i = 1; i < tasks.length; i++) {
            if (tasks[i][0] >= endTime) {
                count++;
                endTime = tasks[i][1];
            }
        }

        return count;

     }
}
```

## Signature

```java
public int maxTasks(int[][] tasks)
```

## Test cases

**Case 1**

```
Input:    tasks = [[1, 3], [1, 5], [4, 6]]
Expected: 2
```

**Case 2**

```
Input:    tasks = [[1, 10], [2, 8], [3, 7], [4, 6]]
Expected: 1
```

**Case 3**

```
Input:    tasks = [[1, 2], [3, 4], [5, 6], [7, 8]]
Expected: 4
```

**Case 4**

```
Input:    tasks = []
Expected: 0
```

**Case 5**

```
Input:    tasks = [[1, 5], [2, 5], [3, 5], [6, 8]]
Expected: 2
```

**Case 6**

```
Input:    tasks = [[1, 10], [1, 3], [1, 5], [2, 3], [4, 5], [6, 8]]
Expected: 3
```

**Case 7**

```
Input:    tasks = [[1, 4], [2, 5], [3, 6], [4, 7], [5, 8], [6, 9], [7, 10]]
Expected: 3
```
