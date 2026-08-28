# Count Distinct Elements in Window

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | SLIDING_WINDOW |
| Interview stage | SCREENING, ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67e08f3ea59c3d249d3625df/practice?questionId=67e08fffa59c3d249d3625e0 |

## Problem

Given an array of integers `nums` and an integer `k`, compute the number of distinct numbers in every contiguous subarray (window) of size `k`. For each window, determine how many unique elements it contains and return these counts as an array.

**Constraints:**
- 1 ≤ `k` ≤ `nums.length`
- The array may include any integers (positive, negative, or zero).

**Example 1:**
> **Input:** arr = [1, 2, 1, 3, 4, 2, 3], k = 4
> **Output:** [3, 4, 4, 3]
> **Explanation:** Below is the calculation of the result for a fixed window size of 4:
> - Window  [1, 2, 1, 3] → Unique elements: {1, 2, 3} → Count = 3  
> - Window [2, 1, 3, 4] → Unique elements: {1, 2, 3, 4} → Count = 4  
> - Window [1, 3, 4, 2] → Unique elements: {1, 2, 3, 4} → Count = 4  
> - Window [3, 4, 2, 3] → Unique elements: {2, 3, 4} → Count = 3  

**Example 2:**
> **Input:** nums = [1, 2, 4, 4], k = 2
**Output:** [2, 2, 1]

**Example 3:**
> **Input:** [1, 2, 4, 4], k = 3
**Output:** [3, 2]

## Signature

```java
public int[] countWindowDistinct(int[] nums, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [1, 2, 1, 3, 4, 2, 3]
Input:    k = 4
Expected: [3, 4, 4, 3]
```

**Case 2**

```
Input:    nums = [1, 2, 4, 4]
Input:    k = 2
Expected: [2, 2, 1]
```

**Case 3**

```
Input:    nums = [1, 2, 4, 4]
Input:    k = 3
Expected: [3, 2]
```

**Case 4**

```
Input:    nums = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Input:    k = 4
Expected: [4, 4, 4, 4, 4, 4, 4]
```

**Case 5**

```
Input:    nums = [5, 5, 5, 5, 5, 5]
Input:    k = 3
Expected: [1, 1, 1, 1]
```

**Case 6**

```
Input:    nums = [1, 2, 3, 4, 5]
Input:    k = 5
Expected: [5]
```
