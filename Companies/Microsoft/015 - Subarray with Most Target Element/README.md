# Subarray with Most Target Element

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/68ac3bca1bf7d2097f647eeb/practice?questionId=68ac3bd61bf7d2097f647eec |

## Problem

You are given an integer array `nums`, an integer `targetIndex`, and an integer `windowSize`. Assuming the target value is the value at position `targetIndex` in `nums`.

Find the starting index of a contiguous subarray of length `windowSize` that contains the **maximum** number of occurrences of the target value. If there are multiple such subarrays, return the one with the minimum starting index.

**Constraints:**

* 1 ≤ `nums.length` ≤ 10⁵
* 0 ≤ `targetIndex` < `nums.length`
* 1 ≤ `windowSize` ≤ `nums.length`

**Example 1:**

> **Input:** nums = \[1, 2, 3, 2, 2, 1, 2], targetIndex = 1, windowSize = 3
> **Output:** 1
> **Explanation:** The target value is 2. All subarrays of length 3 are:
> - \[1, 2, 3] (1 occurrence),
> - \[2, 3, 2] (2 occurrences),
> - \[3, 2, 2] (2 occurrences),
> - \[2, 2, 1] (2 occurrences),
> - \[2, 1, 2] (2 occurrences).
>
> Maximum number of occurrences is 2, achieved by multiple subarrays. The one with the smallest starting index is 1.

**Example 2:**

> **Input:** nums = \[5, 5, 5, 1], targetIndex = 0, windowSize = 2
> **Output:** 0

**Example 3:**

> **Input:** nums = \[1, 2, 1, 2, 1, 2], targetIndex = 0, windowSize = 2
> **Output:** 0

## Signature

```java
public int findBestStartingIndex(int[] nums, int targetIndex, int windowSize)
```

## Test cases

**Case 1**

```
Input:    nums = [1, 2, 3, 2, 2, 1, 2]
Input:    targetIndex = 1
Input:    windowSize = 3
Expected: 1
```

**Case 2**

```
Input:    nums = [5, 5, 5, 1]
Input:    targetIndex = 0
Input:    windowSize = 2
Expected: 0
```

**Case 3**

```
Input:    nums = [1, 2, 1, 2, 1, 2]
Input:    targetIndex = 0
Input:    windowSize = 2
Expected: 0
```

**Case 4**

```
Input:    nums = [3, 1, 2, 2, 3, 1, 2]
Input:    targetIndex = 2
Input:    windowSize = 3
Expected: 1
```

**Case 5**

```
Input:    nums = [4, 4, 1, 4]
Input:    targetIndex = 0
Input:    windowSize = 4
Expected: 0
```

**Case 6**

```
Input:    nums = [7, 3, 7, 2, 7]
Input:    targetIndex = 2
Input:    windowSize = 1
Expected: 0
```

**Case 7**

```
Input:    nums = [1, 3, 3, 1, 3, 1, 1, 3, 3, 1]
Input:    targetIndex = 1
Input:    windowSize = 4
Expected: 1
```

**Case 8**

```
Input:    nums = [9]
Input:    targetIndex = 0
Input:    windowSize = 1
Expected: 0
```
