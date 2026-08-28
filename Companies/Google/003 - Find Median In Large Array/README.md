# Find Median In Large Array

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/68c2d9081f64f4312b0a3df1/practice?questionId=68c2d9291f64f4312b0a3df2 |

## Problem

*(This question is a variation of the LeetCode question [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

In the world of big data, analysts often work with massive, unsorted datasets. Imagine you are given a very large and **unsorted** array of integers `nums`. Your task is to develop an efficient method to find its **median**.

The median is the middle value in an ordered dataset, which is defined as:
* If the array contains an **odd** number of elements, the median is the single middle element after sorting.
* If the array contains an **even** number of elements, the median is the average of the two middle elements after sorting.

Since the array can be extremely large,  your solution must run in the time complexity of amortized `$$O(N )$$` .

**Constraints:**
* 1 ≤ `nums.length` ≤ `$$10^5$$`
* `$$-2^{31}$$` ≤ `nums[i]` ≤ `$$2^{31} - 1$$`

**Example 1:**
> **Input:** nums = [3, 1, 2, 4, 5]
> **Output:** 3.0
> **Explanation:** The array has 5 elements (an odd number). After sorting, the array becomes [1, 2, 3, 4, 5]. The middle element is at the 3rd position, which is 3.

**Example 2:**
> **Input:** nums = [7, 4, 1, 2]
> **Output:** 3.0

**Example 3:**
> **Input:** nums = [9, 2, 5, 3, 5, 8, 9, 7, 9, 3, 2]
> **Output:** 5.0

## Signature

```java
public double findMedian(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [3, 1, 2, 4, 5]
Expected: 3
```

**Case 2**

```
Input:    nums = [7, 4, 1, 2]
Expected: 3
```

**Case 3**

```
Input:    nums = [9, 2, 5, 3, 5, 8, 9, 7, 9, 3, 2]
Expected: 5
```

**Case 4**

```
Input:    nums = [2147483647, -2147483648, 0, 1000000000, -1000000000]
Expected: 0
```

**Case 5**

```
Input:    nums = [1]
Expected: 1
```
