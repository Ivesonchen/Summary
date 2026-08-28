# Minimal Video Score Reduction

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH, GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/686836890ed1b6fe83428ac6/practice?questionId=686839500ed1b6fe83428ac8 |

## Problem

In a social-media platform's video recommendation engine, each video has a relevance score in the integer array `scores` of length `n`, where a higher score means a better match to the user's interests. You want to "demote" every video so that none remain recommended, that is, drive all scores to 0 or below. You are allowed at most `k` operations; in each operation, you choose one video with a positive score and subtract a fixed integer `x` from it.  

Return the **minimum** positive integer `x` such that, after at most `k` operations, all entries in `scores` are smaller than or equal to 0. If the array already contains no positive scores, return `1`, which is the smallest valid decrement. If the calculation is impossible, return `-1`.

**Constraints:**
- `$$1$$` ≤ `n` ≤ `$$10^5$$`  
- `$$-10^9$$` ≤ `scores[i]` ≤ `$$10^9$$`  
- `$$1$$` ≤ `k` ≤ `$$10^9$$`  

**Example 1:**

> **Input:** scores = \[1, 2, 3], k = 4
> **Output:** 2
> **Explanation:** Choosing x = 2 lets you bring every score to zero or below using exactly 4 adjustments, which meets the limit.  

**Example 2:**

> **Input:** scores = \[-1, 0, -5], k = 10
> **Output:** 1

**Example 3:**

> **Input:** scores = [150, -10, 200, 75, 0, 300], k = 12
> **Output:** 75

## Signature

```java
public int getMinAdjustments(int[] scores, int k)
```

## Test cases

**Case 1**

```
Input:    scores = [1, 2, 3]
Input:    k = 4
Expected: 2
```

**Case 2**

```
Input:    scores = [-1, 0, -5]
Input:    k = 10
Expected: 1
```

**Case 3**

```
Input:    scores = [150, -10, 200, 75, 0, 300]
Input:    k = 12
Expected: 75
```

**Case 4**

```
Input:    scores = [97, 101, 103, 107, 109, 113]
Input:    k = 15
Expected: 52
```

**Case 5**

```
Input:    scores = [50, 60, 70, 80, 90]
Input:    k = 3
Expected: -1
```
