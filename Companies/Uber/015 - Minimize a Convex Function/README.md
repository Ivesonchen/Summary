# Minimize a Convex Function

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH, MATH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/68e9a28b149617c9114ece05/practice?questionId=68e9a2a2149617c9114ece06 |

## Problem

You are given access to a **black-box** function, `F(x)`, which is **convex** over a given closed interval `[a, b]`. You can only interact with this function by calling a provided `evaluate(x)` function, which returns the value of `F(x)`.

Your task is to find a point `x*` within the interval `[a, b]` that is within a specified precision, `eps`, of the true location of the minimum. In other words, if `x_min` is the point where the function's minimum occurs, find an `x*` such that `|x* - x_min| ≤ eps`.

> **Hint:** A key property of a convex function on an interval is that it is unimodal, meaning it has a single minimum. This property allows for efficient search algorithms.

**Constraints:**
- `$$-10^9$$` ≤ `a` < `b` ≤ `$$10^9$$`
- 0 < `eps`  ≤  `$$10^{-6}$$`

**Example 1:**
> **Input:** F(x) = (x - 3)² + 5 (This function is hidden), a = -10, b = 10, eps = 0.01
> **Output:** 3.0
> **Explanation:** The function's global minimum occurs at x = 3. The returned value `x*` is very close to 3, and any value in the interval `[2.99, 3.01]` is an acceptable answer.

**Example 2:**
> **Input:** F(x) = x², a = -100, b = 50, eps = 0.001
> **Output:** 0.0

**Example 3:**
> **Input:** F(x) = |x - 123.456|, a = 0, b = 1000, eps = 0.0001
> **Output:** 123.456
