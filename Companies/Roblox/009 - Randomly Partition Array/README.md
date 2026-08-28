# Randomly Partition Array

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ac67651bf7d2097f647efd/practice?questionId=68ac67eb1bf7d2097f647efe |

## Problem

Given an integer array `nums` of length `n` and an integer `k`, your task is to **randomly** split the array into `k` segments, with each segment containing **exactly** `n / k` integers.  

Every integer from `nums` must be assigned to exactly one segment, and no integer can appear in more than one segment. The output should contain `k` lists, each of equal size and representing one possible random division. 

Since the split must be random, there are potentially multiple valid outputs for the same input. You may assume that `n` is always divisible by `k`.

**Constraints:**

* 1 ≤ `k` ≤ `n` ≤ 1000
* All elements of nums are integers in the range [-1000, 1000].

**Example 1:**

> **Input:** nums = \[1, 2, 3, 4, 5, 6], k = 2
> **Output:** \[\[2, 5, 6], \[1, 3, 4]]
> **Explanation:** This is one of the valid splits because both segments contain 3 elements and together include every value from the input array exactly once.

**Example 2:**

> **Input:** nums = \[1, 2, 3, 4], k = 4
> **Output:** \[\[1], \[2], \[3], \[4]]

**Example 3:**

> **Input:** nums = \[1, 1, 2, 2], k = 2
> **Output:** \[\[2, 1], \[1, 2]]
