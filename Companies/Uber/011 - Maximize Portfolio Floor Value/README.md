# Maximize Portfolio Floor Value

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e933affbaf3da641828693/practice?questionId=69e933bdfbaf3da641828694 |

## Problem

You are managing a portfolio of assets where each asset has an initial value and can be upgraded multiple times to increase its value. Your goal is to maximize the minimum value among all assets within a given budget.

You are given:
- `values`: an array where `values[i]` represents the initial value of asset `i`
- `costs`: an array where `costs[i]` represents the cost to upgrade asset `i` once
- `totalCost`: your total budget for upgrades

For each asset `i`, you can choose how many times to upgrade it (at least `0` times). Each upgrade multiplies the asset's value:
- After `k` upgrades, asset `i` has value `values[i] × (k + 1)`
- The total cost for `k` upgrades is `costs[i] × k`

Your total spending across all assets must not exceed `totalCost`. Return the **maximum** possible minimum value you can achieve among all assets.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 1 ≤ `values[i]`, `costs[i]` ≤ `$$10^5$$`
- 0 ≤ `totalCost` ≤ `$$10^5$$`
- `times[i]` must be a positive integer (≥ 1) for each `i`

**Example 1:**
> **Input:** values = [3, 5, 2], costs = [1, 2, 1], totalCost = 4
> **Output:** 5
> **Explanation:** To reach a minimum of 5, set times = [2, 1, 3]: the incremented values become [6, 5, 6] and the total spend is 1×(2−1) + 2×(1−1) + 1×(3−1) = 3 ≤ 4. Attempting a minimum of 6 requires times = [2, 2, 3], spending 1 + 2 + 2 = 5 > 4, which exceeds the budget. 

**Example 2:**
> **Input:** values = [3, 5, 2], costs = [1, 2, 1], totalCost = 0
> **Output:** 2

**Example 3:**
> **Input:** values = [4], costs = [2], totalCost = 6
> **Output:** 16

## Signature

```java
public int maxMinValue(int[] values, int[] costs, int totalCost)
```

## Test cases

**Case 1**

```
Input:    values = [3, 5, 2]
Input:    costs = [1, 2, 1]
Input:    totalCost = 4
Expected: 5
```

**Case 2**

```
Input:    values = [2, 3]
Input:    costs = [1, 1]
Input:    totalCost = 1
Expected: 3
```

**Case 3**

```
Input:    values = [2, 4, 8]
Input:    costs = [3, 1, 1]
Input:    totalCost = 3
Expected: 4
```

**Case 4**

```
Input:    values = [5, 5, 5]
Input:    costs = [2, 4, 6]
Input:    totalCost = 8
Expected: 5
```

**Case 5**

```
Input:    values = [7, 9, 11]
Input:    costs = [5, 2, 3]
Input:    totalCost = 0
Expected: 7
```

**Case 6**

```
Input:    values = [4]
Input:    costs = [2]
Input:    totalCost = 6
Expected: 16
```

**Case 7**

```
Input:    values = [1, 100000]
Input:    costs = [1, 100000]
Input:    totalCost = 9999
Expected: 10000
```

**Case 8**

```
Input:    values = [1, 100]
Input:    costs = [1, 1]
Input:    totalCost = 10
Expected: 11
```
