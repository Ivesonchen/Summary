# Delete k Elements to Balance

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW, MATH |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/6867207da2d59460201f2cad/practice?questionId=68672293a2d59460201f2cae |

## Problem

You are given an integer array `nums` of length `n` and an integer `k`. Your task is to remove exactly `k` consecutive elements from `nums` so that the resulting array is **balanced**, which means the sum of values at even indices equals the sum of values at odd indices.

Return the **smallest** starting index of such a `k`-length consecutive elements to delete, or `-1` if no valid removal exists.

**Constraints:**

* 1 ≤ k ≤ n ≤ 10<sup>5</sup>
* –10<sup>9</sup> ≤ `nums[i]` ≤ 10<sup>9</sup>

**Example 1:**

> **Input:** nums = \[2, 1, 6, 4], k = 1
> **Output:** 1
> **Explanation:** Remove the element at index 1 (value 1), resulting in \[2, 6, 4], where even indices (0, 2) sum is 2 + 4 = 6, odd indices (1) sum is 6

**Example 2:**

> **Input:** nums = \[1, 1, 1, 1, 1, 1], k = 2
> **Output:** 0

**Example 3:**

> **Input:** nums = \[1, 2, 3], k = 1
> **Output:** -1

## Signature

```java
public int findSmallestIndex(int[] nums, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [2, 1, 6, 4]
Input:    k = 1
Expected: 1
```

**Case 2**

```
Input:    nums = [3, 7, 2, 8, 1, 6, 4, 5]
Input:    k = 3
Expected: -1
```

**Case 3**

```
Input:    nums = [4, 2, 2, 2, 2, 2]
Input:    k = 2
Expected: 0
```

**Case 4**

```
Input:    nums = [1, 5, 3, 9, 2, 6, 4, 8, 1, 3]
Input:    k = 4
Expected: -1
```

**Case 5**

```
Input:    nums = [1, 3, 2, 2, 3, 1]
Input:    k = 2
Expected: 2
```
