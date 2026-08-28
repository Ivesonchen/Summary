# Multithreaded Array Sort

| Field | Value |
| --- | --- |
| Company | Xai |
| Difficulty | HARD |
| Topics | CONCURRENCY |
| Interview stage | SCREENING, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/xai/coding-questions/695ece632e3ae59d53a81ea6/practice?questionId=695ecf112e3ae59d53a81ea7 |

## Problem

A data processing service aims to accelerate array sorting by using multiple threads. Given an integer array `nums` of length `n` and an integer `k` (the number of worker threads), return a sorted array containing all elements of `nums` in **ascending order**. The following constraints must be met:

* Divide `nums` into `k` segments, each as evenly sized as possible, so that each thread is responsible for one segment.
* Threads operate **in parallel** and cannot access elements outside of their assigned segments.
* Each thread can only read from and write to its own assigned segment.
* Once all threads complete their sorting, merge the results into a single fully sorted array.

**Constraints:**

* `$$1$$` ≤ `nums.length` ≤ `$$10^5$$`
* `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`
* 1 ≤ `k` ≤ `nums.length`

**Example 1:**

> **Input:** nums = [5, 2, 3, 1, 4], k = 2
> **Output:** [1, 2, 3, 4, 5]
> **Explanation:** The array is sorted by dividing it into two segments, each processed by a separate worker thread running in parallel.

**Example 2:**

> **Input:** nums = [-5, 3, -1, 3, 0, -5, 7, 2], k = 1
> **Output:** [-5, -5, -1, 0, 2, 3, 3, 7]

**Example 3:**

> **Input:** nums = [42, -17, 33, 8, -99, 56, 0, 23, -42, 71, 19, -5, 88, 64, -31, 15, 99, -8, 3, 50, -60, 77, 12, -23, 45, 6, -71, 38, 91, -14], k = 10
> **Output:** [-99, -71, -60, -42, -31, -23, -17, -14, -8, -5, 0, 3, 6, 8, 12, 15, 19, 23, 33, 38, 42, 45, 50, 56, 64, 71, 77, 88, 91, 99]

## Test cases

**Case 1**

```
Input:    arg0 = [5, 2, 3, 1, 4]
Input:    arg1 = 2
Expected: [1, 2, 3, 4, 5]
```

**Case 2**

```
Input:    arg0 = [-5, 3, -1, 3, 0, -5, 7, 2]
Input:    arg1 = 1
Expected: [-5, -5, -1, 0, 2, 3, 3, 7]
```

**Case 3**

```
Input:    arg0 = [42, -17, 33, 8, -99, 56, 0, 23, -42, 71, 19, -5, 88, 64, -31, 15, 99, -8, 3, 50, -60, 77, 12, -23, 45, 6, -71, 38, 91, -14]
Input:    arg1 = 10
Expected: [-99, -71, -60, -42, -31, -23, -17, -14, -8, -5, 0, 3, 6, 8, 12, 15, 19, 23, 33, 38, 42, 45, 50, 56, 64, 71, 77, 88, 91, 99]
```
