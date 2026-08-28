# Find K Distinct Element Subarray

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/69f131a496981f58ae1f7653/practice?questionId=69f131b096981f58ae1f7654 |

## Problem

*(This question is a variation of the LeetCode question [992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an integer array `arr` and an integer `k`, a subarray is called **good** if it contains **at least** `k` **distinct** integers. Return the length of the **shortest** good subarray. If no good subarray exists, return `-1`.

**Constraints:**
- 1 ≤ `arr.length` ≤ `$$10^5$$`
- 1 ≤ `arr[i]` ≤ `$$10^5$$`
- 1 ≤ `k` ≤ `arr.length`

**Example 1:**
> **Input:** arr = [1, 2, 1, 2, 3], k = 2
> **Output:** 2
> **Explanation:** The subarray [1, 2] (indices 0 to 1) contains 2 distinct integers and is the shortest such subarray.

**Example 2:**
> **Input:** arr = [1, 2], k = 2
> **Output:** 2

**Example 3:**
> **Input:** arr = [7, 7, 1, 1, 2, 2, 3, 3, 4, 4, 2, 5], k = 5
> **Output:** 8

## Signature

```java
public int shortestSubarrayWithKDistinct(int[] arr, int k)
```

## Test cases

**Case 1**

```
Input:    arr = [1, 2, 1, 2, 3]
Input:    k = 2
Expected: 2
```

**Case 2**

```
Input:    arr = [1, 2]
Input:    k = 2
Expected: 2
```

**Case 3**

```
Input:    arr = [7, 7, 1, 1, 2, 2, 3, 3, 4, 4, 2, 5]
Input:    k = 5
Expected: 8
```

**Case 4**

```
Input:    arr = [1, 1, 1, 2, 3]
Input:    k = 3
Expected: 3
```

**Case 5**

```
Input:    arr = [1, 1, 1]
Input:    k = 2
Expected: -1
```

**Case 6**

```
Input:    arr = [1, 2, 1, 2]
Input:    k = 3
Expected: -1
```

**Case 7**

```
Input:    arr = [5]
Input:    k = 1
Expected: 1
```

**Case 8**

```
Input:    arr = [3, 3, 3, 3]
Input:    k = 1
Expected: 1
```
