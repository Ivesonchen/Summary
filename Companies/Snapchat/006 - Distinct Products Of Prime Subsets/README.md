# Distinct Products Of Prime Subsets

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/6927c1979c0536c47b291ab4/practice?questionId=6927c1a99c0536c47b291ab5 |

## Problem

*(This question is a variation of the LeetCode question [90. Subsets II](https://leetcode.com/problems/subsets-ii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an array `primes` containing `n` integers, where each value is a **prime number** (with possible duplicates), find all **distinct** products that can be formed by multiplying the elements of any non-empty subset of the array.

**Constraints:**
* 1 ≤ `n` ≤ 15
* 2 ≤ `primes[i]` ≤ 50 (every `primes[i]` is a prime number)
* The output must not contain duplicate products.

**Example 1:**
> **Input:** primes = [2, 3]
> **Output:** [2, 3, 6]
> **Explanation:** All non-empty subsets are [2], [3], [2, 3]. Their products are 2, 3, 6.

**Example 2:**
> **Input:** primes = [2, 2, 3]
> **Output:** [2, 3, 4, 6, 12]

**Example 3:**
> **Input:** primes = [5]
> **Output:** [5]

## Signature

```java
public List<Integer> distinctProducts(int[] primes)
```

## Test cases

**Case 1**

```
Input:    primes = [2, 3]
Expected: [6, 2, 3]
```

**Case 2**

```
Input:    primes = [2, 2, 3]
Expected: [12, 4, 6, 2, 3]
```

**Case 3**

```
Input:    primes = [5]
Expected: [5]
```

**Case 4**

```
Input:    primes = [7, 7]
Expected: [49, 7]
```

**Case 5**

```
Input:    primes = [2, 3, 5]
Expected: [30, 10, 15, 5, 6, 2, 3]
```

**Case 6**

```
Input:    primes = [2, 2, 2, 3]
Expected: [24, 8, 12, 4, 6, 2, 3]
```

**Case 7**

```
Input:    primes = [3, 3, 3]
Expected: [27, 9, 3]
```

**Case 8**

```
Input:    primes = [2, 3, 3, 5]
Expected: [90, 30, 45, 15, 18, 6, 9, 3, 10, 2, 5]
```
