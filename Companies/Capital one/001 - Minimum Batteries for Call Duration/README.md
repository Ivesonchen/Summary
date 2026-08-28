# Minimum Batteries for Call Duration

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | MEDIUM |
| Topics | PREFIX_SUM |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a4d9fc6e73e4abccc9c43e/practice?questionId=69a4da066e73e4abccc9c43f |

## Problem

Your phone starts at `0` battery, and you must keep a call active for a required duration.

You are given two arrays over a circular battery sequence:

- `usageDuration[i]`: minutes battery `i` can power the phone after one full charge.
- `chargeTime[i]`: minutes battery `i` needs to become fully recharged after being drained.

Select a **contiguous** segment from this circular sequence, then use batteries in that segment from left to right repeatedly:

- Only one battery powers the call at any moment.
- Other drained batteries can recharge while one battery is in use.
- A battery can be reused only after it is **fully recharged**.
- If the next battery is not ready when needed, the call drops immediately.

Return the **minimum** number of batteries needed to sustain the call for at least `callDuration` minutes, or return `-1` if impossible.

**Constraints:**

- 1 ≤ `callDuration` ≤ `$$10^6$$`
- 1 ≤ `usageDuration.length` = `chargeTime.length` ≤ 2000
- 1 ≤ `usageDuration[i]` ≤ `$$10^4$$`
- 1 ≤ `chargeTime[i]` ≤ `$$10^4$$`

**Example 1:**

> **Input:** callDuration = 120, usageDuration = [30, 30, 30, 30, 30], chargeTime = [5, 5, 5, 5, 5]
> **Output:** 2
> **Explanation:** The battery usage process is as follows:
>
> - Using any two adjacent batteries is enough.
> - While one battery is used for 30 minutes, the other needs only 5 minutes to recharge, so the alternation can continue and reach 120 minutes.

**Example 2:**

> **Input:** callDuration = 200, usageDuration = [40, 50], chargeTime = [60, 70]
> **Output:** -1

**Example 3:**

> **Input:** callDuration = 60, usageDuration = [20, 25, 15], chargeTime = [30, 30, 30]
> **Output:** 3

## Signature

```java
public int minBatteries(int callDuration, int[] usageDuration, int[] chargeTime)
```

## Test cases

**Case 1**

```
Input:    callDuration = 120
Input:    usageDuration = [30, 30, 30, 30, 30]
Input:    chargeTime = [5, 5, 5, 5, 5]
Expected: 2
```

**Case 2**

```
Input:    callDuration = 200
Input:    usageDuration = [40, 50]
Input:    chargeTime = [60, 70]
Expected: -1
```

**Case 3**

```
Input:    callDuration = 60
Input:    usageDuration = [20, 25, 15]
Input:    chargeTime = [30, 30, 30]
Expected: 3
```

**Case 4**

```
Input:    callDuration = 300
Input:    usageDuration = [40, 50, 60, 70]
Input:    chargeTime = [200, 200, 200, 200]
Expected: -1
```

**Case 5**

```
Input:    callDuration = 260
Input:    usageDuration = [30, 30, 100, 30]
Input:    chargeTime = [90, 90, 90, 90]
Expected: 4
```

**Case 6**

```
Input:    callDuration = 240
Input:    usageDuration = [80, 80, 80]
Input:    chargeTime = [160, 160, 160]
Expected: 3
```

**Case 7**

```
Input:    callDuration = 500
Input:    usageDuration = [5, 200, 5, 200, 5, 200]
Input:    chargeTime = [400, 10, 400, 10, 400, 10]
Expected: 3
```
