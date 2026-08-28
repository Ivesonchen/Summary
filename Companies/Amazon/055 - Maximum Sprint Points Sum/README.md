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
