# Design Request Rate limiter

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ac40c41bf7d2097f647eef/practice?questionId=68ac41b61bf7d2097f647ef1 |

## Problem

You are building a rate limiter for a backend system. Incoming requests arrive at times specified by the array `timestamps`. Your task is to determine, for each request, whether it should be **allowed** or **rejected** based on the following rule:

* Each request at time `t` is allowed **if and only if**, after including it, there are **at most** `maxRequests` requests in the time window `[t - windowSize + 1, t]` (inclusive). 
* Only requests that are **allowed** count toward the limit for future windows. Rejected requests do **not** contribute to capacity.

Return an array `result` where `result[i]` is set to `true` if the `$$i^{\text{th}}$$` request is allowed, and `false` if it is rejected.

**Constraints:**

* 1 ≤ `timestamps.length` ≤ `$$10^5$$`
* 1 ≤ `timestamps[i]` ≤ `$$10^9$$`
* 1 ≤ `maxRequests` ≤ `$$10^5$$`
* 1 ≤ `windowSize` ≤ `$$10^9$$`
* `timestamps` is strictly increasing.

**Example 1:**
> **Input:** timestamps = \[1, 100, 200, 250, 350], maxRequests = 2, windowSize = 200
> **Output:** \[true, true, false, true, true]
> **Explanation:**
>
> * At time 1, only 1 request so far in window \[1, 1] => allow.
> * At time 100, two requests in \[1, 100], both allowed so far => allow.
> * At time 200, three requests in \[1, 200], but limit is 2 => reject.
> * At time 250, the window is \[51, 250], two allowed requests in this window (100, 250) => allow.
> * At time 350, window is \[151, 350], two allowed requests (250, 350) => allow.

**Example 2:**
> **Input:** timestamps = \[10, 20, 30, 40], maxRequests = 3, windowSize = 50
> **Output:** \[true, true, true, false]

**Example 3:**
> **Input:** timestamps = \[1, 2, 3, 10, 11, 12, 20, 21, 22, 23], maxRequests = 2, windowSize = 5
> **Output:** \[true, true, false, true, true, false, true, true, false, false]

## Signature

```java
public boolean[] rateLimit(int[] timestamps, int maxRequests, int windowSize)
```

## Test cases

**Case 1**

```
Input:    timestamps = [1, 100, 200, 250, 350]
Input:    maxRequests = 2
Input:    windowSize = 200
Expected: [true, true, false, true, true]
```

**Case 2**

```
Input:    timestamps = [10, 20, 30, 40]
Input:    maxRequests = 3
Input:    windowSize = 50
Expected: [true, true, true, false]
```

**Case 3**

```
Input:    timestamps = [1, 2, 3, 10, 11, 12, 20, 21, 22, 23]
Input:    maxRequests = 2
Input:    windowSize = 5
Expected: [true, true, false, true, true, false, true, true, false, false]
```

**Case 4**

```
Input:    timestamps = [1, 2, 3, 4, 5]
Input:    maxRequests = 2
Input:    windowSize = 10
Expected: [true, true, false, false, false]
```

**Case 5**

```
Input:    timestamps = [100]
Input:    maxRequests = 1
Input:    windowSize = 50
Expected: [true]
```
