# Top K Largest Elements

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a4813c83588ba8acc693029/practice?questionId=6a4813cd3588ba8acc69302a |

## Problem

*(This question is a variation of the LeetCode question [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an integer array `nums` and an integer `k`, return the `k` **largest** elements from `nums`. The result may be returned in any order.

If duplicate values fall within the top `k` elements, include each occurrence separately.

**Constraints:**
- 1 ≤ `k` ≤ `nums.length`
- 1 ≤ `nums.length` ≤ `$$10^6$$`
- `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums = [3, 1, 5, 12, 2, 11], k = 3
> **Output:** [12, 11, 5]
> **Explanation:** The three largest values in the array are 12, 11, and 5. The result may be returned in any order.

**Example 2:**
> **Input:** nums = [-3, -1, -7, -2], k = 2
> **Output:** [-1, -2]

**Example 3:**
> **Input:** nums = [4, 4, 4, 4], k = 3
> **Output:** [4, 4, 4]

## Signature

```java
public List<Integer> topKLargest(int[] nums, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [3, 1, 5, 12, 2, 11]
Input:    k = 3
Expected: [12, 11, 5]
```

**Case 2**

```
Input:    nums = [5, 1, 5, 3, 5, 2, 4]
Input:    k = 4
Expected: [5, 5, 5, 4]
```

**Case 3**

```
Input:    nums = [1, 2, 3, 4, 5]
Input:    k = 2
Expected: [5, 4]
```

**Case 4**

```
Input:    nums = [-10, 0, 7, -3, 7, 2, 9, -1]
Input:    k = 5
Expected: [9, 7, 7, 2, 0]
```

**Case 5**

```
Input:    nums = [9, 8, 7, 6, 5]
Input:    k = 3
Expected: [9, 8, 7]
```

**Case 6**

```
Input:    nums = [1, 2, 3, 100, 99, 98, 97, 96]
Input:    k = 4
Expected: [100, 99, 98, 97]
```

**Case 7**

```
Input:    nums = [1000000000, -1000000000, 0]
Input:    k = 3
Expected: [1000000000, 0, -1000000000]
```

**Case 8**

```
Input:    nums = [42]
Input:    k = 1
Expected: [42]
```
