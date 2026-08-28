# Count Maximum Borrowing Days

| Field | Value |
| --- | --- |
| Company | Point72 |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/point72/coding-questions/6a4fe695665efda9311f5752/practice?questionId=6a4fe73a665efda9311f575d |

## Problem

Imagine a borrower who relies on a different lender each day to keep repaying existing debt and continue borrowing. There are `n` lenders. Lender `i` will lend `lend[i]` money and expects `payback[i]` returned the following day. Each lender can be used **at most once**.

The borrower starts with no money. Each day, the borrower chooses one unused lender and receives `lend[i]`. If there is an outstanding debt from the previous day, it must be repaid now, so `lend[i]` must be at least the previous day's payback amount. The borrower spends any remaining money and ends the day with zero. On day 1, there is no prior debt.

A day is counted as survived if the borrower successfully completes that day's repayment, if any. Debt created on a survived day is only checked if the borrower attempts to survive the next day. If no unused lender can cover the current debt, the borrower defaults. 

Return the **maximum** number of days the borrower can survive by choosing lenders in the optimal order.

**Constraints:**
- 1 ≤ `n` ≤ 10<sup>5</sup>
- `lend.length == payback.length == n`
- 1 ≤ `lend[i]` ≤ `payback[i]` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** lend = [4, 6, 1, 8], payback = [7, 10, 3, 9]
> **Output:** 3
> **Explanation:** An optimal ordering is:
> - Day 1: Borrow from lender index `2` (`lend[2] = 1`, `payback[2] = 3`). No prior debt. Spend 1. Owe 3 tomorrow.
> - Day 2: Borrow from lender index `0` (`lend[0] = 4`, `payback[0] = 7`). Repay 3 and spend 1. Owe 7 tomorrow.
> - Day 3: Borrow from lender index `3` (`lend[3] = 8`, `payback[3] = 9`). Repay 7 and spend 1. Owe 9 tomorrow.
> - Day 4: Only lender index `1` remains (`lend[1] = 6`, `payback[1] = 10`). Since 6 < 9, the borrower defaults.
> Return 3. No other ordering yields more than 3 days.

**Example 2:**
> **Input:** lend = [2, 1, 5], payback = [2, 2, 5]
> **Output:** 3

**Example 3:**
> **Input:** lend = [3, 5, 7], payback = [4, 6, 8]
> **Output:** 3

## Signature

```java
public int countMaximumDays(int[] lend, int[] payback)
```

## Test cases

**Case 1**

```
Input:    lend = [4, 6, 1, 8]
Input:    payback = [7, 10, 3, 9]
Expected: 3
```

**Case 2**

```
Input:    lend = [20, 1, 8, 2, 15, 4, 9, 18]
Input:    payback = [25, 2, 9, 4, 18, 8, 15, 20]
Expected: 8
```

**Case 3**

```
Input:    lend = [3, 9, 1, 6, 2, 5, 4]
Input:    payback = [6, 10, 4, 7, 3, 8, 5]
Expected: 4
```

**Case 4**

```
Input:    lend = [6, 7, 1, 2, 6, 4]
Input:    payback = [6, 8, 4, 6, 7, 6]
Expected: 5
```

**Case 5**

```
Input:    lend = [699999999, 1, 700000000, 399999999, 400000000]
Input:    payback = [900000000, 400000000, 1000000000, 600000000, 700000000]
Expected: 3
```

**Case 6**

```
Input:    lend = [4, 2, 6, 2, 4, 2, 4]
Input:    payback = [4, 4, 6, 4, 6, 4, 4]
Expected: 5
```

**Case 7**

```
Input:    lend = [79, 2, 49, 80, 1, 20, 50]
Input:    payback = [90, 50, 60, 100, 2, 70, 80]
Expected: 4
```

**Case 8**

```
Input:    lend = [99, 1, 80, 50, 98, 70]
Input:    payback = [101, 100, 105, 103, 102, 104]
Expected: 1
```
