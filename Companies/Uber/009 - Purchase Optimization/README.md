# Purchase Optimization

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e93b29fbaf3da6418286ba/practice?questionId=69e93b39fbaf3da6418286bb |

## Problem

Alex is shopping at a mall with `n` cubicles in a row. Each cubicle sells exactly one item, and the prices are given in the non-decreasing array `prices`, where `prices[i]` is the price at cubicle `i + 1` (1-indexed). Alex can buy **at most one item** per cubicle.

You are given `q` queries, represented by two arrays `pos` and `amount` of length `q`. For each query `j`, Alex starts at cubicle `pos[j]` (1-indexed) and visits every cubicle from `pos[j]` to `n` in order. Return the **maximum** number of items Alex can buy for each query without exceeding a budget of `amount[j]`.

**Constraints:**
- 1 ≤ `n`, `q` ≤ `$$10^5$$`
- 1 ≤ `prices[i]` ≤ `$$10^4$$`
- `prices` is non-decreasing
- 1 ≤ `pos[j]` ≤ `n`
- 0 ≤ `amount[j]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** prices = [3, 4, 5, 5, 7], pos = [2, 1, 5], amount = [10, 24, 5]
> **Output:** [2, 5, 0]
> **Explanation:** 
> - For the first query, Alex starts at cubicle 2 and sees prices [4, 5, 5, 7]. Buying the two cheapest items costs 4 + 5 = 9 ≤ 10, but adding a third would cost 4 + 5 + 5 = 14 > 10, so the answer is 2. 
> - For the second query, Alex can afford all 5 items (3 + 4 + 5 + 5 + 7 = 24). 
> - For the third query, the only reachable item costs 7 > 5, so nothing can be bought.

**Example 2:**
> **Input:** prices = [2, 2, 2, 2, 2], pos = [3], amount = [4]
> **Output:** [2]

**Example 3:**
> **Input:** prices = [1, 1, 1, 100], pos = [4], amount = [50]
> **Output:** [0]

## Signature

```java
public List<Integer> findMaximumValue(List<Integer> prices, List<Integer> pos, List<Integer> amount)
```

## Test cases

**Case 1**

```
Input:    prices = [3, 4, 5, 5, 7]
Input:    pos = [2, 1, 5]
Input:    amount = [10, 24, 5]
Expected: [2, 5, 0]
```

**Case 2**

```
Input:    prices = [5]
Input:    pos = [1]
Input:    amount = [5]
Expected: [1]
```

**Case 3**

```
Input:    prices = [5]
Input:    pos = [1]
Input:    amount = [4]
Expected: [0]
```

**Case 4**

```
Input:    prices = [2, 2, 2, 2, 2]
Input:    pos = [3]
Input:    amount = [4]
Expected: [2]
```

**Case 5**

```
Input:    prices = [1, 2, 4, 8]
Input:    pos = [2]
Input:    amount = [6]
Expected: [2]
```

**Case 6**

```
Input:    prices = [1, 3, 3, 10]
Input:    pos = [2]
Input:    amount = [16]
Expected: [3]
```

**Case 7**

```
Input:    prices = [1, 1, 1, 100]
Input:    pos = [4]
Input:    amount = [50]
Expected: [0]
```

**Case 8**

```
Input:    prices = [10, 20, 30, 40, 50]
Input:    pos = [1, 2, 3, 5]
Input:    amount = [60, 90, 120, 100]
Expected: [3, 3, 3, 1]
```
