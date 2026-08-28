# Partition Array by Equivalence Function

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | MEDIUM |
| Topics | UNION_FIND |
| Interview stage | SCREENING |
| Frequency | 1 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68dc08499736cfa4e90623e4/practice?questionId=68dc36c49736cfa4e9062419 |

## Problem

You are given an integer array `nums` and an **equivalence function** `equiv(x, y)`. The `equiv` function returns `true` if two elements `x` and `y` belong to the same equivalence class, and `false` otherwise. The function is guaranteed to represent a valid equivalence relation (i.e., it is reflexive, symmetric, and transitive).

Your task is to partition the input array `nums` into groups of subarrays based on this equivalence relation. The partitioning must satisfy the following conditions:

- All elements within a single subarray must be equivalent to each other.
- Elements from different subarrays must **not** be equivalent.
- The relative order of elements within each subarray must be preserved from the original `nums` array, but the subarray order in the final output is not required.

**Constraints:**
- 1 ≤ `nums.length` ≤ `$$10^4$$`
- `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums = [2, 4, 7, 9, 6], equiv(x, y) => (x % 2 == y % 2)
> **Output:** [[2, 4, 6], [7, 9]]
> **Explanation:** The equivalence function checks for the same parity. The numbers 2, 4, and 6 are all even and are grouped together in their original order. The numbers 7 and 9 are both odd and form another group.

**Example 2:**
> **Input:** nums = [5, 10, 15, 20], equiv(x, y) => (x % 5 == y % 5)
> **Output:** [[5, 10, 15, 20]]

**Example 3:**
> **Input:** nums = [-1, 1, -2, 0, 5, -9, 0, 8], equiv(x, y) => (x and y have the same sign)
> **Output:** [[-1, -2, -9], [1, 5, 8], [0, 0]]
