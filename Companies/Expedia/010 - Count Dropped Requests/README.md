# Count Dropped Requests

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | EASY |
| Topics | ARRAY, SLIDING_WINDOW |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/69fa8fa8661bab75bbca3e0b/practice?questionId=69fa8ff5661bab75bbca3e10 |

## Problem

Non-critical requests for a transaction system are routed through a throttling gateway to prevent network congestion. The gateway enforces three rate limits based on each request's arrival time. A request that violates **any** of the limits is dropped. Dropped requests still count toward future window calculations, and if a request violates multiple limits simultaneously, it is counted as dropped only once.

Given an array `requestsTime` where `requestsTime[i]` is the arrival timestamp (in seconds) of the `$$i^{\text{th}}$$` request, return the total number of dropped requests. Requests are processed in the order they appear in `requestsTime`.

The gateway applies the following limits:
- **Per-second:** At most `3` requests per second.
- **10-second:** At most `20` requests in any trailing window `[max(1, T - 9), T]` (inclusive).
- **Per-minute:** At most `60` requests in any trailing window `[max(1, T - 59), T]` (inclusive).

**Constraints:**
- 1 ≤ `requestsTime.length` ≤ 10<sup>5</sup>
- 1 ≤ `requestsTime[i]` ≤ 10<sup>5</sup>
- `requestsTime` is sorted in non-decreasing order.

**Example 1:**
> **Input:** requestsTime = [1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7, 7, 11, 11, 11, 11]
> **Output:** 7
> **Explanation:** Index 3 is the 4th request at timestamp 1, so it violates the per-second limit.
> - Indices 20, 21, and 22 exceed the 10-second limit in window [1, 7]. Index 22 is also the 4th request at timestamp 7, but it is counted only once.
> - Indices 24, 25, and 26 exceed the 10-second limit in window [2, 11]. Index 26 is also the 4th request at timestamp 11, but it is counted only once.
> - The per-minute limit is not violated. Therefore, the total number of dropped requests is 7.

**Example 2:**
> **Input:** requestsTime = [5]
> **Output:** 0

**Example 3:**
> **Input:** requestsTime = [1, 1, 1]
> **Output:** 0

## Signature

```java
public int countDropped(int[] requestsTime)
```

## Test cases

**Case 1**

```
Input:    requestsTime = [1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7, 7, 11, 11, 11, 11]
Expected: 7
```

**Case 2**

```
Input:    requestsTime = [5]
Expected: 0
```

**Case 3**

```
Input:    requestsTime = [1, 1, 1]
Expected: 0
```

**Case 4**

```
Input:    requestsTime = [1, 1, 1, 1, 1, 2, 2, 2, 2, 2]
Expected: 4
```

**Case 5**

```
Input:    requestsTime = [1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7]
Expected: 1
```

**Case 6**

```
Input:    requestsTime = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 60]
Expected: 1
```

**Case 7**

```
Input:    requestsTime = [1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 7, 7, 7, 7]
Expected: 1
```

**Case 8**

```
Input:    requestsTime = [1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11]
Expected: 0
```
