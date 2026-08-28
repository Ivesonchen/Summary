# Shortest Hiking Distance

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH, GREEDY |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/681aa0210a6e86cbf10c58f8/practice?questionId=681aa38c0a6e86cbf10c58f9 |

## Problem

You're planning a hike along a straight trail with a series of stops represented by a **non-decreasing** array `t` of length `n`, where `t[i]` indicates the distance from the starting point to the `$$i^{\text{th}}$$` stop.

The hike begins at `t[0] = 0` (the starting point) and ends at `t[n – 1]` (the destination). You may choose up to `k` intermediate stops to rest overnight. Each day, you travel from your previous stop (or the start) to the next chosen stop (or the destination), and the daily distance is calculated as the difference between those two stops.

Your goal is to select at most `k` rest stops so that the longest distance traveled in a single day is **minimized**.
Return the smallest possible value of this longest single-day distance.

**Constraints:**

* 0 ≤ `n` ≤ `$$10⁵$$`
* 0 ≤ `k` ≤ `$$10⁵$$`
* `$$0$$` ≤ `t[i]` ≤ `$$10⁹$$`

**Example 1:**

> **Input:** k = 1, t = [0, 4, 7, 11, 12] 
> **Output:** 7 
> **Explanation:** If you choose to stop at `t[2]`, your daily segments are 0 → 7 (distance 7) and 7 → 12 (distance 5), resulting in a maximum daily distance of 7, which is the smallest possible among other options. In contrast, stopping at `t[1]` yields 0 → 4 (distance 4) and 4 → 12 (distance 8), with a higher maximum of 8.

**Example 2:**

> **Input:** k = 5, t = \[0, 5, 10]
> **Output:** 5

**Example 3:**

> **Input:** k = 4, t = \[0, 2, 8, 10]
> **Output:** 6

## Signature

```java
public int minLongestDailyHike(int k, int[] t)
```

## Test cases

**Case 1**

```
Input:    k = 1
Input:    t = [0, 4, 7, 11, 12]
Expected: 7
```

**Case 2**

```
Input:    k = 5
Input:    t = [0, 5, 10]
Expected: 5
```

**Case 3**

```
Input:    k = 4
Input:    t = [0, 2, 8, 10]
Expected: 6
```

**Case 4**

```
Input:    k = 2
Input:    t = [0, 1, 10, 20, 25, 50]
Expected: 25
```

**Case 5**

```
Input:    k = 3
Input:    t = [0, 100, 200, 201, 202, 300]
Expected: 100
```
