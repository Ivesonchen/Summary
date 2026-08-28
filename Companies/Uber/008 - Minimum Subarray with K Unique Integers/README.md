# Minimum Subarray with K Unique Integers

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | EASY |
| Topics | SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e93d76fbaf3da6418286c8/practice?questionId=69e93d83fbaf3da6418286c9 |

## Problem

*(This question is a variation of the LeetCode question [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an array `arr` of `n` positive integers and an integer `k`, a subarray is considered good if it contains **at least** `k` **distinct** integers. Find the **minimum** length of a good subarray. If no good subarray exists, return `-1`.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 1 ≤ `arr[i]` ≤ `$$10^6$$`
- 1 ≤ `k` ≤ `n`

**Example 1:**
> **Input:** arr = [2, 2, 1, 1, 3], k = 3
> **Output:** 4
> **Explanation:** The subarrays containing at least 3 distinct integers are [2, 2, 1, 1, 3] (length 5) and [2, 1, 1, 3] (length 4), both containing {1, 2, 3}. The minimum length is 4.

**Example 2:**
> **Input:** arr = [1, 2, 3], k = 2
> **Output:** 2

**Example 3:**
> **Input:** arr = [1, 1, 1, 1], k = 2
> **Output:** -1

## Signature

```java
public int findMinimumLengthSubarray(int[] arr, int k)
```

## Test cases

**Case 1**

```
Input:    arr = [2, 2, 1, 1, 3]
Input:    k = 3
Expected: 4
```

**Case 2**

```
Input:    arr = [1, 2, 3]
Input:    k = 2
Expected: 2
```

**Case 3**

```
Input:    arr = [1, 1, 1, 1]
Input:    k = 2
Expected: -1
```

**Case 4**

```
Input:    arr = [5, 3, 2]
Input:    k = 1
Expected: 1
```

**Case 5**

```
Input:    arr = [1, 2, 3, 4, 5]
Input:    k = 5
Expected: 5
```

**Case 6**

```
Input:    arr = [1, 1, 2, 3]
Input:    k = 3
Expected: 3
```

**Case 7**

```
Input:    arr = [4, 3, 1, 2]
Input:    k = 4
Expected: 4
```

**Case 8**

```
Input:    arr = [1, 1, 1, 2, 3]
Input:    k = 3
Expected: 3
```
