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

## 推荐算法

**用周期计数二分最早达标日**

周期为 p 的任务在第 1、1+p、1+2p 天执行。到第 d 天，它已执行 1 + ⌊(d−1)/p⌋ 次。把各任务的次数相加，既能算上同日完成的多项任务，又能利用总数随日期不减的性质查找答案。

任务种类数 n，目标次数 g，最短周期 p，令 U = 1 + (g−1)p。时间 O(n log(U + 1))，辅助空间 O(1)。日期用 long，返回值超出 int 时抛出 ArithmeticException。

## 伪代码

```text
找到最短周期 p，单靠这一项也能在第 U 天达标
把候选日期限制在第 1 到第 U 天
只要左右边界不同，就取中间日 d
    对每个周期 t 累加 1 + ⌊(d−1)/t⌋，一旦达到 g 就停止累加
    已达标就把右边界移到 d，否则把左边界移到 d+1
返回两端重合的日期
```

## Solution

```java
class Solution {
    public int daysToCompleteTasks(int[] intervals, int goal) {
        int fastest = intervals[0];
        for (int period : intervals) fastest = Math.min(fastest, period);
        long lo = 1, hi = 1L + (long) fastest * (goal - 1);
        while (lo < hi) {
            long day = lo + (hi - lo) / 2;
            long completed = 0;
            for (int period : intervals) {
                completed += 1 + (day - 1) / period;
                if (completed >= goal) break;
            }
            if (completed >= goal) hi = day;
            else lo = day + 1;
        }
        return Math.toIntExact(lo);
    }
}
```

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
