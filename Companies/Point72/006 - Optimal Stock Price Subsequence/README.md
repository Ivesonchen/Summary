# Optimal Stock Price Subsequence

| Field | Value |
| --- | --- |
| Company | Point72 |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/point72/coding-questions/6a513e88665efda9311f609c/practice?questionId=6a513eaa665efda9311f609d |

## Problem

*(This question is a variation of the LeetCode question [2926. Maximum Balanced Subsequence Sum](https://leetcode.com/problems/maximum-balanced-subsequence-sum/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an integer array `stockPrice` of length `n` where `stockPrice[i]` is the closing price of a stock on day `i`. A subsequence is an ordered subset of array elements maintaining the original index order.

A subsequence of `stockPrice` is called **balanced** if for every pair of consecutive chosen indices `i < j`, it satisfies `stockPrice[j] + j  ≥  stockPrice[i] + i`

Return the **maximum** sum of a balanced subsequence. A single element is always balanced.

**Constraints:**
- 1 ≤ `n` ≤ 10<sup>5</sup>
- 1 ≤ `stockPrice[i]` ≤ 10<sup>4</sup>

**Example 1:**
> **Input:** stockPrice = [5, 1, 8, 7, 3]
> **Output:** 20
> **Explanation:** Check the balance condition `stockPrice[j] + j ≥ stockPrice[i] + i` for each consecutive pair in the chosen subsequence indices [0, 2, 3]:
> - Pair (0, 2): 8 + 2 = 10 ≥ 5 + 0 = 5
> - Pair (2, 3): 7 + 3 = 10 ≥ 8 + 2 = 10
>
> The subsequence sum 5 + 8 + 7 = 20 is the maximum achievable.

**Example 2:**
> **Input:** stockPrice = [3, 2, 8, 7]
> **Output:** 20

**Example 3:**
> **Input:** stockPrice = [1, 100, 2, 3]
> **Output:** 101

## Signature

```java
public int getMaximumScore(int[] stockPrice)
```

## Test cases

**Case 1**

```
Input:    stockPrice = [5, 1, 8, 7, 3]
Expected: 20
```

**Case 2**

```
Input:    stockPrice = [3, 2, 8, 7]
Expected: 20
```

**Case 3**

```
Input:    stockPrice = [1, 100, 2, 3]
Expected: 101
```

**Case 4**

```
Input:    stockPrice = [5, 4, 1, 3]
Expected: 12
```

**Case 5**

```
Input:    stockPrice = [5, 4, 3, 2, 1]
Expected: 15
```

**Case 6**

```
Input:    stockPrice = [42]
Expected: 42
```

**Case 7**

```
Input:    stockPrice = [8, 6, 4, 2]
Expected: 8
```
