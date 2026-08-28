# Unequal Elements

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/686add4bf56e0403f35f23d1/practice?questionId=686b0a7af56e0403f35f23ee |

## Problem

You are given an integer array `elements`. You may select any subsequence (i.e., delete zero or more elements without changing the order of the remaining elements).

Return the **maximum** possible length of a subsequence such that there are **at most** `k` adjacent pairs with different values. In other words, for a subsequence `[x₀, x₁, …, xₘ₋₁]`, the number of indices `i` with `0 ≤ i < m - 1` and `xᵢ ≠ xᵢ₊₁` must be at most `k`.

**Constraints:**
* 1 ≤ elements.length ≤ 10³
* 1 ≤ `k` ≤ elements.length
* 1 ≤ elements[i] ≤ 10⁹

**Example 1:**
> **Input:** elements = [1, 1, 2, 3, 2, 1], k = 2
> **Output:** 5
> **Explanation:** The longest valid subsequence is [1, 1, 2, 2, 1] and it has exactly two unequal adjacencies: [1, 2] and [2, 1].

**Example 2:**
> **Input:** elements = [1, 2, 3, 3, 4, 3, 2, 2, 2, 1, 1], k = 2
> **Output:** 8

**Example 3:**
> **Input:** elements = [5, 5, 5, 5, 5], k = 0
> **Output:** 5

## Signature

```java
public int findMaxLength(List<Double> elements, int k)
```

## Test cases

**Case 1**

```
Input:    elements = [1, 1, 2, 3, 2, 1]
Input:    k = 2
Expected: 5
```

**Case 2**

```
Input:    elements = [1, 2, 3, 3, 4, 3, 2, 2, 2, 1, 1]
Input:    k = 2
Expected: 8
```

**Case 3**

```
Input:    elements = [5, 5, 5, 5, 5]
Input:    k = 0
Expected: 5
```

**Case 4**

```
Input:    elements = [1, 2, 1, 2, 1, 2, 1]
Input:    k = 6
Expected: 7
```

**Case 5**

```
Input:    elements = [3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5]
Input:    k = 3
Expected: 6
```
