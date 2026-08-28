# Optimize Transition from Elevator to Stairs

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | OA |
| Frequency | 3 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69ebd453068f42e155089129/practice?questionId=69ebd458068f42e15508912a |

## Problem

You are given a building with `n` floors that you need to reach from floor `0`. You may take the elevator for the first `k` floors, then switch to walking the stairs for the remaining `n - k` floors. 

You are also given integers `e1`, `t1`, `e2`, and a stair constant `c`. Taking `k` elevator floors accumulates `k * e1` total energy and costs `k * t1` total time. On each subsequent stair floor, you spend `ceil(c / currEnergy)` time and consume `e2` energy, where `currEnergy` is your energy at the start of that floor, it must remain **strictly positive** before each stair step. 

Note that `k = n` (all elevator, no stair phase) is always valid, and `k = 0` is always infeasible since you would start the stair phase with no energy. It is guaranteed that at least one valid `k` exists.

Return the **minimum absolute difference** between elevator time and stair time.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 1 ≤ `e1` ≤ `$$10^4$$`
- 1 ≤ `t1` ≤ `$$10^4$$`
- 1 ≤ `e2` ≤ `$$10^4$$`
- 1 ≤ `c` ≤ `$$10^4$$`

**Example 1:**
> **Input:** n = 5, e1 = 3, t1 = 4, e2 = 2, c = 6
> **Output:** 2
> **Explanation:** At k = 2, elevator time = 8 and starting stair energy = 2 × 3 = 6. The 3 stair floors take ceil(6/6) + ceil(6/4) + ceil(6/2) = 1 + 2 + 3 = 6 time, giving |8 - 6| = 2. No other valid k yields a smaller difference.

**Example 2:**
> **Input:** n = 1, e1 = 10, t1 = 3, e2 = 1, c = 5
> **Output:** 3

**Example 3:**
> **Input:** n = 4, e1 = 3, t1 = 3, e2 = 1, c = 9
> **Output:** 2

## Signature

```java
public int minTimeDiff(int n, int e1, int t1, int e2, int c)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    e1 = 3
Input:    t1 = 4
Input:    e2 = 2
Input:    c = 6
Expected: 2
```

**Case 2**

```
Input:    n = 1
Input:    e1 = 10
Input:    t1 = 3
Input:    e2 = 1
Input:    c = 5
Expected: 3
```

**Case 3**

```
Input:    n = 4
Input:    e1 = 3
Input:    t1 = 3
Input:    e2 = 1
Input:    c = 9
Expected: 2
```

**Case 4**

```
Input:    n = 5
Input:    e1 = 1000
Input:    t1 = 1
Input:    e2 = 1
Input:    c = 1
Expected: 1
```

**Case 5**

```
Input:    n = 4
Input:    e1 = 10
Input:    t1 = 100
Input:    e2 = 1
Input:    c = 1
Expected: 97
```

**Case 6**

```
Input:    n = 3
Input:    e1 = 4
Input:    t1 = 2
Input:    e2 = 1
Input:    c = 4
Expected: 1
```

**Case 7**

```
Input:    n = 2
Input:    e1 = 5
Input:    t1 = 1
Input:    e2 = 3
Input:    c = 100
Expected: 2
```

**Case 8**

```
Input:    n = 6
Input:    e1 = 2
Input:    t1 = 3
Input:    e2 = 1
Input:    c = 6
Expected: 4
```
