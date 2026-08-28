# Fill Layover With Experiences

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/6a0226da2608e589a944a228/practice?questionId=6a0226e62608e589a944a229 |

## Problem

*(This question is a variation of the LeetCode question [322. Coin Change](https://leetcode.com/problems/coin-change/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You have an X-hour layover and want to fill the time entirely with rental experiences. Each experience has a fixed duration in hours, and you may book the same experience more than once. Your goal is to use the **minimum** number of bookings so that they sum to exactly `totalHours` hours.

Given an array `experiences` of experience durations and a target layover length `totalHours`, return the **minimum** number of bookings needed to fill exactly `totalHours` hours. If no combination of bookings sums to exactly `totalHours`, return `0`.

**Constraints:**
- 1 ≤ `experiences.length` ≤ 100
- 0.1 ≤ `experiences[i]` ≤ 24.0
- 0.1 ≤ `totalHours` ≤ 24.0
- All values have **at most one decimal place** (e.g., `2.0`, `3.6`).
- The same experience may be booked any number of times.

**Example 1:**
> **Input:** experiences = [3.0, 2.0], totalHours = 7.0
> **Output:** 3
> **Explanation:** The minimal number of bookings is achieved by combining 2.0 + 2.0 + 3.0 = 7.0, which uses 3 bookings.

**Example 2:**
> **Input:** experiences = [1.0, 3.0, 4.0], totalHours = 6.0
> **Output:** 2

**Example 3:**
> **Input:** experiences = [1.5, 2.0, 2.5, 4.0], totalHours = 13.0
> **Output:** 4

## Signature

```java
public int fillLayover(double[] experiences, double totalHours)
```

## Test cases

**Case 1**

```
Input:    experiences = [3, 2]
Input:    totalHours = 7
Expected: 3
```

**Case 2**

```
Input:    experiences = [1, 3, 4]
Input:    totalHours = 6
Expected: 2
```

**Case 3**

```
Input:    experiences = [1.5, 2, 2.5, 4]
Input:    totalHours = 13
Expected: 4
```

**Case 4**

```
Input:    experiences = [2, 3]
Input:    totalHours = 5.5
Expected: 0
```

**Case 5**

```
Input:    experiences = [2.5]
Input:    totalHours = 10
Expected: 4
```

**Case 6**

```
Input:    experiences = [2, 2, 3]
Input:    totalHours = 4
Expected: 2
```

**Case 7**

```
Input:    experiences = [5, 1]
Input:    totalHours = 1
Expected: 1
```

**Case 8**

```
Input:    experiences = [0.5, 1.5, 3.5, 5.5]
Input:    totalHours = 20
Expected: 4
```
