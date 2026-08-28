# Reduce The Maximum To Even K Times

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/688fb248b3f942cc1004c00d/practice?questionId=688fb256b3f942cc1004c00e |

## Problem

You are given an array of **non-negative** integers `nums` and two integers `k` and `m`.  You must perform **exactly** `k` operations on `nums`.  In each operation:

1. Identify the current maximum value `N` in `nums`.
2. Replace that value with `N - (N % 2)`

After all exactly `k` operations, return any list containing the `m` largest values remaining in `nums`.  The order of those `m` values does not matter.

**Constraints:**

* 1 ≤ `nums.length` ≤ `$$10^5$$`
* 0 ≤ `nums[i]` ≤ `$$10^9$$`
* 0 ≤ `k` ≤ `$$10^5$$`
* 1 ≤ `m` ≤ `nums.length`

**Example 1:**

> **Input:** nums = \[5, 3, 8, 1], k = 2, m = 3
> **Output:** \[8, 5, 3]
> **Explanation:**
> - Operation 1: max = 8 (even), remains 8
> - Operation 2: max = 8 (even), remains 8
> - The three largest values are 8, 5, and 3.

**Example 2:**

> **Input:** nums = \[7, 5, 3], k = 1, m = 2
> **Output:** \[6, 5]

**Example 3:**

> **Input:** nums = \[2, 3, 4, 5], k = 3, m = 4
> **Output:** \[4, 4, 3, 2]

## Signature

```java
public List<Integer> largestAfterOperations(int[] nums, int k, int m)
```

## Test cases

**Case 1**

```
Input:    nums = [5, 3, 8, 1]
Input:    k = 2
Input:    m = 3
Expected: [8, 5, 3]
```

**Case 2**

```
Input:    nums = [7, 5, 3]
Input:    k = 1
Input:    m = 2
Expected: [6, 5]
```

**Case 3**

```
Input:    nums = [2, 3, 4, 5]
Input:    k = 3
Input:    m = 4
Expected: [4, 4, 3, 2]
```

**Case 4**

```
Input:    nums = [1, 3, 5]
Input:    k = 5
Input:    m = 3
Expected: [4, 3, 1]
```

**Case 5**

```
Input:    nums = [9, 8, 7, 6, 5]
Input:    k = 4
Input:    m = 2
Expected: [8, 8]
```
