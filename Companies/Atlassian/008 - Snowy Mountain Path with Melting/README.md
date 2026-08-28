# Snowy Mountain Path with Melting

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68f29dd2f567e950995157e9/practice?questionId=68f29e6ef567e950995157ea |

## Problem

You are hiking along a straight mountain trail with `n` points, labeled from `0` to `n - 1`. The **base elevation** for each point is given in the array `base`, where `base[i]` is the elevation of point `i`.

Over a sequence of days, snow can accumulate and melt at each point. The amount of new snow on each day is provided in a 2D array `snow`, where `snow[d][i]` represents the amount of snow that falls at point `i` on day `d`.

Snow accumulation and melting follow these rules:

* Snow at each point adds to any previous snow. If `x` units of snow fall at point `i` on a given day, its accumulated snow increases by `x`. 
* If a point experiences two consecutive days with zero snowfall, starting from the **third** successive no-snow day, the snow at that point begins to melt, decreasing by exactly `1` unit per day. Accumulated snow never drops below zero.

At any time, the **actual elevation** of point `i` is the sum of its base elevation and its accumulated snow.

Each day, you may attempt to hike from point `0` to point `n - 1`. You can move forward from point `i` to point `i + 1` only if the actual elevation at `i + 1` is **at most** `1` unit higher than at `i`. If the actual elevation at `i + 1` is strictly higher than at `i`, the difference adds to your **climb cost** for that day. Moving downhill or on flat terrain does not increase climb cost. The hike for that day is not possible if any step violates the climb limit. 

Your task is to find the **earliest** day (the smallest day index) on which the hike is possible, among those with the **minimum** total climb cost. If there are multiple days with the same minimum climb cost, return the earliest one. If no day allows a valid hike, return `-1`.

**Constraints:**

* `$$1$$` ≤ `n` ≤ `$$10^4$$`
* `$$1$$` ≤ `days` ≤ `$$10^4$$`
* `$$0$$` ≤ `base[i]` ≤ `$$10^4$$`
* `$$0$$` ≤ `snow[d][i]` ≤ `$$10^4$$`

**Example 1:**

> **Input:** base = [0, 3, 4, 3], snow = [[1, 0, 0, 0], [1, 0, 0, 0]]
> **Output:** 1
> **Explanation:**
> * Day 0: Actual evaluation is [1, 3, 4, 3]. From 0 to 1, elevation increases by 2, which is more than allowed, so hike is not possible.
> * Day 1: Actual evaluation is [2, 3, 4, 3]. All climbs are at most 1. The total climb cost is 2.

**Example 2:**

> **Input:** base = [0, 1, 2, 3], snow = [[0, 0, 0, 0], [1, 1, 1, 0], [1, 1, 0, 0]]
> **Output:** 2

**Example 3:**

> **Input:** base = [0, 0, 5], snow = [[1, 0, 0], [1, 1, 0], [0, 1, 0]]
> **Output:** -1

## Signature

```java
public int findMinCostHikingDay(int[] base, int[][] snow)
```

## Test cases

**Case 1**

```
Input:    base = [0, 3, 4, 3]
Input:    snow = [[1, 0, 0, 0], [1, 0, 0, 0]]
Expected: 1
```

**Case 2**

```
Input:    base = [0, 1, 2, 3]
Input:    snow = [[0, 0, 0, 0], [1, 1, 1, 0], [1, 1, 0, 0]]
Expected: 2
```

**Case 3**

```
Input:    base = [0, 0, 5]
Input:    snow = [[1, 0, 0], [1, 1, 0], [0, 1, 0]]
Expected: -1
```

**Case 4**

```
Input:    base = [0, 0, 0]
Input:    snow = [[0, 3, 0], [0, 0, 0], [0, 0, 0], [0, 0, 0], [0, 0, 0]]
Expected: 4
```

**Case 5**

```
Input:    base = [0, 1, 1, 0]
Input:    snow = [[0, 1, 0, 0], [1, 0, 0, 0], [0, 0, 0, 1]]
Expected: 1
```

**Case 6**

```
Input:    base = [0, 2, 1, 4, 3, 5]
Input:    snow = [[0, 0, 0, 0, 0, 0], [1, 0, 1, 0, 1, 0], [1, 0, 1, 0, 1, 0], [1, 1, 1, 1, 1, 1]]
Expected: 2
```

**Case 7**

```
Input:    base = [5]
Input:    snow = [[0], [1]]
Expected: 0
```

**Case 8**

```
Input:    base = [0, 5]
Input:    snow = [[0, 0], [0, 0], [1, 0]]
Expected: -1
```
