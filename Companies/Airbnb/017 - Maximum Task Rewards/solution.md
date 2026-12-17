# Maximum Task Rewards

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68c2e21a1f64f4312b0a3df7/practice?questionId=68c2e2221f64f4312b0a3df8 |

## Problem

*(This question is a variation of the LeetCode question [1235. Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a 2D array `tasks`, where each `tasks[i]` contains three string values: `taskName`, `deadline`, and `profit`. Each task requires **exactly 1 second** to complete, and **at most one** task can be executed in any given time slot. A task can only be completed if it finishes **on or before** its deadline.

Your goal is to select a subset of tasks and determine the execution order such that:

* No two tasks are scheduled at the same time.
* Every chosen task is finished **no later than** its deadline.
* The **total profit** of the selected tasks is **maximized**.

Return a list of the `taskName` for the selected tasks, in the order they should be executed (from earliest to latest).
If there are multiple valid schedules with the same maximum profit, you may return any one of them.

**Constraints:**

* 1 ≤ `tasks.length` ≤ 10⁴
* Each `tasks[i]` is a list of three strings: `[taskName, deadline, profit]`
* 1 ≤ `deadline` ≤ 10⁴
* 0 ≤ `profit` ≤ 10⁶

**Example 1:**
> **Input:** tasks = \[\["a", "2", "8"], \["b", "1", "3"], \["c", "2", "5"], \["d", "3", "3"]]
> **Output:** \["c", "a", "d"]
> **Explanation:** You can schedule up to 3 tasks at time slots 1, 2, and 3. One optimal way is:
> - Time slot 1: "c" (deadline 2, profit 5).
> - Time slot 2: "a" (deadline 2, profit 8).
> - Time slot 3: "d" (deadline 3, profit 3).
>
> Total profit = 5 + 8 + 3 = 16. Besides, ["a", "c", "d"] is also a valid answer.

**Example 2:**
> **Input:** tasks = \[\["t1", "1", "10"], \["t2", "2", "20"], \["t3", "2", "5"]]
> **Output:** \["t1", "t2"]

**Example 3:**
> **Input:** tasks = \[\["job1", "1", "1"], \["job2", "1", "2"], \["job3", "1", "3"]]
> **Output:** \["job3"]

## 推荐算法

**收益高的任务先选，尽量放到截止前的最后一个空位**

每个任务只需要一个时段。高收益任务先占位能保住收益，而选最晚可用时段又把早期空位留给截止日期更紧的任务。这也是为什么最后要按时段而非按收益输出。

有 n 个任务，最大截止时段为 D。排序和向前找空位的最坏时间 O(n log n + nD + D)，空间 O(n + D)。

## 伪代码

```text
空任务列表直接返回，其他任务按收益从大到小排序
准备从第 1 个时段到最大截止时段的空日程
依次处理每个任务，从它的截止时段开始往前找
    发现第一个空位就放入任务并停止查找
    截止前没有空位就放弃此任务
从早到晚读出日程中非空位置的任务名
```

## Solution

```java
import java.util.*;
import java.math.*;

class Task {
    String name;
    int deadline;
    int profit;

    public Task(String name, int deadline, int profit) {
        this.name = name;
        this.deadline = deadline;
        this.profit = profit;
    }
}


class Solution {
    public List<String> maximumRewards(String[][] tasks) {
        int n = tasks.length;
        if (n == 0)
            return new ArrayList<>();

        List<Task> taskList = new ArrayList<>();
        int maxDeadline = 0;

        for (String[] task : tasks) {
            String name = task[0];
            int deadline = Integer.parseInt(task[1]);
            int profit = Integer.parseInt(task[2]);
            taskList.add(new Task(name, deadline, profit));
            maxDeadline = Math.max(maxDeadline, deadline);
        }

        Collections.sort(taskList, (a, b) -> b.profit - a.profit);

        // Track which time slots are occupied and what task is scheduled
        String[] schedule = new String[maxDeadline + 1]; // 1-indexed
        boolean[] occupied = new boolean[maxDeadline + 1]; // 1-indexed

        // For each task, schedule as late as possible within its deadline
        for (Task task : taskList) {
            for (int time = task.deadline; time >= 1; time--) {
                if (!occupied[time]) {
                    occupied[time] = true;
                    schedule[time] = task.name;
                    break;
                }
            }
        }

        List<String> result = new ArrayList<>();
        for (int time = 1; time <= maxDeadline; time++) {
            if (schedule[time] != null) {
                result.add(schedule[time]);
            }
        }

        return result;
    }
}
```

## Signature

```java
public List<String> maximumRewards(String[][] tasks)
```

## Test cases

**Case 1**

```
Input:    tasks = [["a", "2", "8"], ["b", "1", "3"], ["c", "2", "5"], ["d", "3", "3"]]
Expected: [["c", "a", "d"], ["a", "c", "d"]]
```

**Case 2**

```
Input:    tasks = [["t1", "1", "10"], ["t2", "2", "20"], ["t3", "2", "5"]]
Expected: [["t1", "t2"]]
```

**Case 3**

```
Input:    tasks = [["job1", "1", "1"], ["job2", "1", "2"], ["job3", "1", "3"]]
Expected: [["job3"]]
```

**Case 4**

```
Input:    tasks = [["x1", "4", "20"], ["x2", "1", "10"], ["x3", "1", "40"], ["x4", "1", "30"], ["x5", "2", "15"], ["x6", "3", "25"], ["x7", "2", "35"]]
Expected: [["x3", "x7", "x6", "x1"]]
```

**Case 5**

```
Input:    tasks = [["single", "5", "100"]]
Expected: [["single"]]
```

**Case 6**

```
Input:    tasks = [["a", "1", "5"], ["b", "1", "3"], ["c", "1", "8"], ["d", "1", "2"]]
Expected: [["c"]]
```

**Case 7**

```
Input:    tasks = [["p1", "1", "10"], ["p2", "2", "10"], ["p3", "3", "10"], ["p4", "2", "10"]]
Expected: [["p1", "p2", "p3"], ["p1", "p4", "p3"], ["p2", "p4", "p3"]]
```

**Case 8**

```
Input:    tasks = [["gap1", "1", "100"], ["gap2", "5", "50"], ["gap3", "10", "200"], ["gap4", "15", "75"]]
Expected: [["gap1", "gap2", "gap3", "gap4"], ["gap1", "gap2", "gap4", "gap3"], ["gap1", "gap3", "gap2", "gap4"], ["gap1", "gap3", "gap4", "gap2"], ["gap1", "gap4", "gap2", "gap3"], ["gap1", "gap4", "gap3", "gap2"]]
```
