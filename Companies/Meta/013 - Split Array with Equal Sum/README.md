# Split Array with Equal Sum

| Field | Value |
| --- | --- |
| Company | Meta |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/meta/coding-questions/67db901200e020b60078a44b/practice?questionId=67db949600e020b60078a44d |

## Problem

Given an array of **positive** integers, find an index where the array can be split into two contiguous subarrays with equal sums. The element at the split index belongs to the left subarray, while the element immediately after starts the right subarray. If no valid split exists, return `-1`.

**Example 1:**
> **Input:** array = [1,2,1,1,3]
> **Output:** 2
> **Explanation:** The array's total sum is 8. By splitting the array at index 2, the left subarray [1,2,1] has a sum of 4, and the right subarray [1,3] also sums to 4.

**Example 2:**
> **Input:** array = [1,1,1,1,1,5]
> **Output:** 4

**Example 3:**
> **Input:** array = [1,2,3,4,6]
> **Output:** -1

## Signature

```java
public int findSplitIndex(int[] array)
```

## Test cases

**Case 1**

```
Input:    array = [1, 2, 1, 1, 3]
Expected: 2
```

**Case 2**

```
Input:    array = [1, 1, 1, 1, 1, 5]
Expected: 4
```

**Case 3**

```
Input:    array = [1, 2, 3, 4, 6]
Expected: -1
```

**Case 4**

```
Input:    array = [5, 2, 3]
Expected: 0
```

**Case 5**

```
Input:    array = [1, 1, 1, 1, 1]
Expected: -1
```
