# Target Stock Portfolio Operations

| Field | Value |
| --- | --- |
| Company | Optiver |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/optiver/coding-questions/6961f1ea8742114304441d26/practice?questionId=6961f1ef8742114304441d28 |

## Problem

You are given three integers: `initial`, `target`, and `m`. You currently hold `initial` shares of a stock. In one operation, you can either **buy** one share (increase your holdings by `1`) or **sell** one share (decrease your holdings by `1`).

You may perform **at most** `m` operations in total. At no point can your holdings become negative. In other words, you cannot sell if you have `0` shares.

Return the number of **distinct** operation sequences that end with exactly `target` shares after **at most** `m` operations.

**Constraints:**
- 0 ≤ `initial`, `target` ≤ 1000
- 0 ≤ `m` ≤ 100

**Example 1:**
> **Input:** initial = 1, target = 2, m = 3
> **Output:** 4
> **Explanation:** The valid operation sequences are:
>
> 1. Buy: 1 → 2
> 2. Buy, Buy, Sell: 1 → 2 → 3 → 2
> 3. Buy, Sell, Buy: 1 → 2 → 1 → 2
> 4. Sell, Buy, Buy: 1 → 0 → 1 → 2
>
> In each sequence, the number of shares never drops below 0, and each sequence uses at most 3 operations. All sequences end at 2 shares.

**Example 2:**
> **Input:** initial = 0, target = 1, m = 1
> **Output:** 1

**Example 3:**
> **Input:** initial = 2, target = 4, m = 6
> **Output:** 20

## Signature

```java
public int countTargetSequences(int initial, int target, int m)
```

## Test cases

**Case 1**

```
Input:    initial = 1
Input:    target = 2
Input:    m = 3
Expected: 4
```

**Case 2**

```
Input:    initial = 0
Input:    target = 1
Input:    m = 1
Expected: 1
```

**Case 3**

```
Input:    initial = 2
Input:    target = 4
Input:    m = 6
Expected: 20
```

**Case 4**

```
Input:    initial = 3
Input:    target = 0
Input:    m = 7
Expected: 19
```

**Case 5**

```
Input:    initial = 10
Input:    target = 15
Input:    m = 20
Expected: 66691
```

**Case 6**

```
Input:    initial = 5
Input:    target = 5
Input:    m = 0
Expected: 1
```

**Case 7**

```
Input:    initial = 2
Input:    target = 5
Input:    m = 2
Expected: 0
```
