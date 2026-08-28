# Factory Network Cost Minimization

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH, MEMOIZATION |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/6a1a10d2c81f779dc6a23793/practice?questionId=6a1a10e2c81f779dc6a23794 |

## Problem

A manufacturing company is building `N` factories. Each factory must choose exactly one of its available build options, and each option has an associated build cost. Different factories may have different numbers of options. 

Given `costs`, a 2D list where `costs[i][j]` is the build cost for factory `i`'s `$$j^{\text{th}}$$` option, return the **minimum** total build cost. The total build cost is the sum of the chosen build costs across all factories.

**Constraints:**
- 1 ≤ `N` ≤ 100
- 1 ≤ `cost[i].length` ≤ 100
- 1 ≤ `costs[i][j]` ≤ `$$10^6$$`

**Example 1:**
> **Input:** costs = [[10, 20, 35], [35, 50, 25], [30, 5, 40]]
> **Output:** 40
> **Explanation:** Factory 0 picks the option with cost 10, factory 1 picks cost 25, and factory 2 picks cost 5. The total is 10 + 25 + 5 = 40.

**Example 2:**
> **Input:** costs = [[100, 50, 30, 8], [200, 150, 75, 12], [90, 60, 25, 3], [400, 300, 100, 20]]
> **Output:** 43

**Example 3:**
> **Input:** costs = [[5, 3, 8, 1, 9], [10, 7], [100, 50, 25, 12, 6, 3], [4]]
> **Output:** 15

## Signature

```java
public int minBuildCost(List<List<Integer>> costs)
```

## Test cases

**Case 1**

```
Input:    costs = [[10, 20, 35], [35, 50, 25], [30, 5, 40]]
Expected: 40
```

**Case 2**

```
Input:    costs = [[100, 50, 30, 8], [200, 150, 75, 12], [90, 60, 25, 3], [400, 300, 100, 20]]
Expected: 43
```

**Case 3**

```
Input:    costs = [[5, 3, 8, 1, 9], [10, 7], [100, 50, 25, 12, 6, 3], [4]]
Expected: 15
```

**Case 4**

```
Input:    costs = [[4, 2, 6], [3, 8, 1]]
Expected: 3
```

**Case 5**

```
Input:    costs = [[7]]
Expected: 7
```
