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
