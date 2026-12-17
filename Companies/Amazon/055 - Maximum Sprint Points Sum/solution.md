# Maximum Sprint Points Sum

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/676f73cd366afdc1233e4ff0/practice?questionId=676f7445366afdc1233e4ff1 |

## Problem

An employee participates in a series of sprints, each spanning a certain number of days. On each day of a sprint, completing the required tasks yields a number of points equal to the day index within that sprint (e.g., 1 point on day 1, 2 points on day 2, etc.). The schedule is cyclic, meaning that after the last sprint finishes, it loops back to the first sprint.

Given a total of `k` consecutive days the employee can train, determine the maximum points that can be earned within any such `k-day` window (which can wrap around the cycle).

**Constraints:**
- 1 ≤ n ≤ `$$10^5$$` (where n is the number of sprints)
- k < sum of all sprint days
- Each sprint length ≥ 1
- Points at day *i*  collected in a sprint equals to *i*

**Example 1:**
> **Input:** sprintDays = [2, 3, 2], k = 4
**Output:** 8
**Explanation:** The total days are 7 when combining three sprints (2, 3, and 2). One optimal 4-day window yields points = 2 + 1 + 2 + 3 = 8.
> - On day 1 employee collects 2 points from sprint 1
> - On day 2 employee collects 1 point from sprint 2
> - On day 3 employee collects 2 points from sprint 2
> - On day 4 employee collects 3 points from sprint 2

![image](https://res.cloudinary.com/algro/image/upload/v1735359326/preprod/post/676f73cd366afdc1233e4ff0/t4jbrl1effy5f4y8tofx.jpg)

**Example 2:**
> **Input:** sprintDays = [5, 2, 4, 3], k = 6
**Output:** 18

**Example 3:**
> **Input:** sprintDays = [1, 1, 1, 1, 1], k = 3
**Output:** 3

## 推荐算法

**把窗口右端放在冲刺末日，按整段滑动**

总能让最优窗口结束在某段的末日。若末日尚未到且窗口首分不大于尾分，右移到段末不会变差，因为新分每天加 1，移出的分每天至多加 1。若首分较大，向左移到前一段末日也不会变差。整段 d 天的分数可直接用 d(d+1)/2 计算。

冲刺段数为 n，两个指针各走至多两轮，时间 O(n)，辅助空间 O(1)。按 long 算分，最大值超出 int 时抛出 ArithmeticException。

## 伪代码

```text
把各段看成首尾相接，用取模下标依次扫描两轮
每到一段末日，把这一段的天数和总分加入窗口
    只要去掉最左整段后仍有至少 k 天
        扣除该段的天数和总分，把左端移到下一段
    若窗口已有 k 天，令多余天数 x = 窗口天数 − k
        从窗口总分中减去最左段开头的 x(x+1)/2 分，用余分更新最大值
返回所有候选窗口中的最高分
```

## Solution

```java
class Solution {
    public int getMaximumPoints(int[] sprintDays, int k) {
        int n = sprintDays.length;
        int left = 0;
        long days = 0, points = 0, best = 0;
        for (int right = 0; right < 2 * n; right++) {
            int duration = sprintDays[right % n];
            days += duration;
            points += total(duration);
            while (left <= right && days - sprintDays[left % n] >= k) {
                int removed = sprintDays[left++ % n];
                days -= removed;
                points -= total(removed);
            }
            if (days >= k) best = Math.max(best, points - total(days - k));
        }
        return Math.toIntExact(best);
    }

    private long total(long days) {
        return days * (days + 1) / 2;
    }
}
```

## Signature

```java
public int getMaximumPoints(int[] sprintDays, int k)
```

## Test cases

**Case 1**

```
Input:    sprintDays = [2, 3, 2]
Input:    k = 4
Expected: 8
```

**Case 2**

```
Input:    sprintDays = [5, 2, 4, 3]
Input:    k = 6
Expected: 18
```

**Case 3**

```
Input:    sprintDays = [1, 1, 1, 1, 1]
Input:    k = 3
Expected: 3
```

**Case 4**

```
Input:    sprintDays = [3, 2, 1]
Input:    k = 2
Expected: 5
```

**Case 5**

```
Input:    sprintDays = [7, 3, 2]
Input:    k = 5
Expected: 25
```

**Case 6**

```
Input:    sprintDays = [3, 1, 1, 5]
Input:    k = 6
Expected: 18
```
