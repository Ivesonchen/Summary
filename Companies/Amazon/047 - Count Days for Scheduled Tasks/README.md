# Count Days for Scheduled Tasks

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | HEAP, GREEDY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6775b2e50d31dc201f712038/practice?questionId=6775b4fd0d31dc201f712039 |

## Problem

You have an array of intervals, where each element `intervals[i]` represents how often a particular task repeats, starting on **day 1**. You are also given a `goal` indicating how many total tasks you need to finish. Note that there's no restriction on how many tasks can be completed in one day. Find the number of days required to reach the goal.

**Constraints:**
- 1 <= intervals.length <= `$$10^5$$`
- 1 <= intervals[i] <= `$$10^5$$`
- 1 <= goal <= `$$10^9$$`

**Example 1:**
> **Input:** intervals = [2, 2, 3], goal = 10
> **Output:** 7
> **Explanation:**
> | Task/Day | 1   | 2   | 3   | 4   | 5   | 6   | 7   |
> |----------|------|------|------|------|------|------|------|
> | Task 0   | ✅   |      | ✅   |      | ✅   |      | ✅   |
> | Task 1   | ✅   |      | ✅   |      | ✅   |      | ✅   |
> | Task 2   | ✅   |      |      | ✅   |      |      | ✅   |
>
> - **Day 1**: All tasks (`Task 0`, `Task 1`, and `Task 2`) are completed.  
> - **Day 2**: No task is completed because none of the intervals align with this day.  
> - **Day 3**: `Task 0` and `Task 1` are completed again.  
> - **Day 4**: `Task 2` is completed.  
> - **Day 5**: `Task 0` and `Task 1` are completed again.  
> - **Day 6**: No task is completed because none of the intervals align with this day.  
> - **Day 7**: All tasks are completed again to reach the `goal`.

**Example 2:**
> **Input:** intervals = [1, 1, 1], goal = 10
**Output:** 4

**Example 3:**
> **Input:** intervals = [5, 3, 1, 2], goal = 20
**Output:** 10

## Signature

```java
public int daysToCompleteTasks(int[] intervals, int goal)
```

## Test cases

**Case 1**

```
Input:    intervals = [2, 2, 3]
Input:    goal = 10
Expected: 7
```

**Case 2**

```
Input:    intervals = [1, 1, 1]
Input:    goal = 10
Expected: 4
```

**Case 3**

```
Input:    intervals = [5, 3, 1, 2]
Input:    goal = 20
Expected: 10
```

**Case 4**

```
Input:    intervals = [5]
Input:    goal = 3
Expected: 11
```

**Case 5**

```
Input:    intervals = [10, 15, 20]
Input:    goal = 5
Expected: 16
```
