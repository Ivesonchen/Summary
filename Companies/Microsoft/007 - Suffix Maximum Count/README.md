# Suffix Maximum Count

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a5143de665efda9311f60bf/practice?questionId=6a51443a665efda9311f60c6 |

## Problem

You are given an array of integers `nums` and an array of indices `query`. For each index in `query`, consider the suffix of `nums` that starts at that index and continues to the end of the array, and determine how many times the **largest** value in that suffix occurs. Return an array of these counts, in the **same order** as `query`.

**Constraints:**
- 1 ≤ `nums.length`, `query.length` ≤ `$$10^5$$`
- 0 ≤ `query[i]` ≤ `nums.length` - 1
- `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums = [7, 5, 7, 2, 7], query = [0, 1, 2, 3, 4]
> **Output:** [3, 2, 2, 1, 1]
> **Explanation:** 
> - For query index 0, the suffix is the entire array [7, 5, 7, 2, 7], whose largest value is 7, appearing 3 times. 
> - For query index 1, the suffix is [5, 7, 2, 7], whose largest value is 7, appearing 2 times. 
> - The remaining suffixes are handled the same way: [7, 2, 7] has 7 appearing twice, [2, 7] has 7 appearing once, and [7] has 7 appearing once.

**Example 2:**
> **Input:** nums = [4, 9, 1, 9, 3, 10, 10, 2], query = [0, 1, 2, 3, 4, 5, 6, 7]
> **Output:** [2, 2, 2, 2, 2, 2, 1, 1]

**Example 3:**
> **Input:** nums = [2, 6, 1, 4], query = [1, 3]
> **Output:** [1, 1]

## Signature

```java
public int[] countMaxInSuffix(int[] nums, int[] query)
```

## Test cases

**Case 1**

```
Input:    nums = [7, 5, 7, 2, 7]
Input:    query = [0, 1, 2, 3, 4]
Expected: [3, 2, 2, 1, 1]
```

**Case 2**

```
Input:    nums = [4, 9, 1, 9, 3, 10, 10, 2]
Input:    query = [0, 1, 2, 3, 4, 5, 6, 7]
Expected: [2, 2, 2, 2, 2, 2, 1, 1]
```

**Case 3**

```
Input:    nums = [2, 6, 1, 4]
Input:    query = [1, 3]
Expected: [1, 1]
```

**Case 4**

```
Input:    nums = [-5, 0, -1, 0, -2, 0]
Input:    query = [0, 1, 2, 3, 4, 5]
Expected: [3, 3, 2, 2, 1, 1]
```

**Case 5**

```
Input:    nums = [1, 3, 3, 2, 5, 1, 5, 5]
Input:    query = [6, 4, 0, 2, 7, 5]
Expected: [2, 3, 3, 3, 1, 2]
```

**Case 6**

```
Input:    nums = [-1000000000]
Input:    query = [0, 0]
Expected: [1, 1]
```
