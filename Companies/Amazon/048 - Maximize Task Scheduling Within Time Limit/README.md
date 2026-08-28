# Maximize Task Scheduling Within Time Limit

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | GREEDY, HEAP |
| Interview stage | ONSITE |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/677357f932f9cd104fc349d3/practice?questionId=67735a0732f9cd104fc349d4 |

## Problem

You are given `n` machines, each identified by a unique ID ranging from `0` to `n-1`. Each machine can handle up to `m` tasks simultaneously. Additionally, you have a list of tasks where each task requires a certain amount of time to complete, represented as an array of integers (e.g., `[10, 5, 20, 15, 30, 25, …]`). Your goal is to maximize the number of tasks completed within the next **60** minutes.

Return a list of integer pairs `[start_time_of_task, machine_Id]`, indicating the start time and the machine ID on which each task should be scheduled. If multiple machines are available at the same time, prefer assigning the task to the machine with the smaller ID.

**Constraints:**
- 1 <= `n` <= 100
- 1 <= `m` <= 100
- 1 <= `tasks.length` <= `$$10^4$$`
- 1 <= `tasks[i]` <= 60

**Example 1:**
> **Input:** n = 2, m = 1, tasks = [10, 20, 30, 50]
> **Output:** [[0, 0], [0, 1], [10, 0]]
> **Explanation:**
> - `tasks[0]` starts at time 0 on `machine-0`.
> - `tasks[1]` starts at time 0 on `machine-1`.
> - `tasks[2]` starts at time 10 on `machine-0`, after the first task completes.
> - `tasks[3]` cannot be completed in 60 minutes if it starts at time 20.

**Example 2:**
> **Input:** n = 2, m = 2, tasks = [20, 40, 10, 15, 30, 50, 25, 10]
> **Output:** [[0, 0], [0, 0], [0, 1], [0, 1], [10, 0], [10, 0], [15, 1]]
> **Explanation:**
> - `tasks[2]` starts at time 0 on `machine-0`.
> - `tasks[7]` starts at time 0 on `machine-0` (second slot).
> - `tasks[3]` starts at time 0 on `machine-1`.
> - `tasks[0]` starts at time 0 on `machine-1` (second slot).
> - `tasks[6]` starts at time 10 on `machine-0`, after the first task completes
> - `tasks[4]` starts at time 10 on `machine-0` (second slot).
> - `tasks[1]` starts at time 15 on `machine-1`, after the second task completes.
> - `tasks[5]` cannot be completed in 60 minutes if it starts at time 20.

**Example 3:**
> **Input:** n = 1, m = 3, tasks = [10, 1, 5, 3, 20, 40, 30]
**Output:** [[0, 0], [0, 0], [0, 0], [1, 0], [3, 0], [5, 0], [11, 0]]

## Signature

```java
public int[][] scheduleTasks(int n, int m, int[] tasks)
```

## Test cases

**Case 1**

```
Input:    n = 2
Input:    m = 1
Input:    tasks = [10, 20, 30, 50]
Expected: [[0, 0], [0, 1], [10, 0]]
```

**Case 2**

```
Input:    n = 2
Input:    m = 2
Input:    tasks = [20, 40, 10, 15, 30, 50, 25, 10]
Expected: [[0, 0], [0, 0], [0, 1], [0, 1], [10, 0], [10, 0], [15, 1]]
```

**Case 3**

```
Input:    n = 1
Input:    m = 3
Input:    tasks = [10, 1, 5, 3, 20, 40, 30]
Expected: [[0, 0], [0, 0], [0, 0], [1, 0], [3, 0], [5, 0], [11, 0]]
```

**Case 4**

```
Input:    n = 3
Input:    m = 2
Input:    tasks = [5, 5, 10, 10, 10, 15, 15, 20, 20, 30, 40, 50, 50]
Expected: [[0, 0], [0, 0], [0, 1], [0, 1], [0, 2], [0, 2], [5, 0], [5, 0], [10, 1], [10, 1], [10, 2]]
```
