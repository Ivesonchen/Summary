# Merge Unique Arrays

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a4816493588ba8acc693046/practice?questionId=6a48164d3588ba8acc693047 |

## Problem

*(This question is a variation of the LeetCode question [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/description//). If you haven't completed that question yet, it is recommended to solve it first.)*

Given two sorted integer arrays `nums1` and `nums2`, merge them into one sorted array with every **distinct** value appearing exactly once, in ascending order.

Both `nums1` and `nums2` are guaranteed to be already sorted in non-decreasing order. 

**Constraints:**
- 0 ≤ `nums1.length`, `nums2.length` ≤ `$$10^5$$`
- `$$-10^9$$` ≤ `nums1[i]`, `nums2[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums1 = [1, 2, 2, 4, 7], nums2 = [2, 3, 4, 4, 5]
> **Output:** [1, 2, 3, 4, 5, 7]
> **Explanation:** Combining both arrays gives the values [1, 2, 2, 2, 3, 4, 4, 4, 5, 7]. Keeping only one copy of each distinct value in ascending order produces [1, 2, 3, 4, 5, 7].

**Example 2:**
> **Input:** nums1 = [1, 1, 2, 2, 3, 5, 5], nums2 = [1, 2, 2, 4, 5, 5, 6]
> **Output:** [1, 2, 3, 4, 5, 6]

**Example 3:**
> **Input:** nums1 = [1, 3, 5], nums2 = [2, 4, 6]
> **Output:** [1, 2, 3, 4, 5, 6]

## Signature

```java
public int[] mergeUniqueArrays(int[] nums1, int[] nums2)
```

## Test cases

**Case 1**

```
Input:    nums1 = [1, 2, 2, 4, 7]
Input:    nums2 = [2, 3, 4, 4, 5]
Expected: [1, 2, 3, 4, 5, 7]
```

**Case 2**

```
Input:    nums1 = [1, 1, 2, 2, 3, 5, 5]
Input:    nums2 = [1, 2, 2, 4, 5, 5, 6]
Expected: [1, 2, 3, 4, 5, 6]
```

**Case 3**

```
Input:    nums1 = [1, 3, 5]
Input:    nums2 = [2, 4, 6]
Expected: [1, 2, 3, 4, 5, 6]
```

**Case 4**

```
Input:    nums1 = [-5, -3, -3, 0, 2, 2]
Input:    nums2 = [-4, -3, 0, 0, 1, 2]
Expected: [-5, -4, -3, 0, 1, 2]
```

**Case 5**

```
Input:    nums1 = [1, 1, 1, 2, 8, 9, 9]
Input:    nums2 = [3, 4, 4, 5, 8, 10]
Expected: [1, 2, 3, 4, 5, 8, 9, 10]
```

**Case 6**

```
Input:    nums1 = []
Input:    nums2 = []
Expected: []
```
