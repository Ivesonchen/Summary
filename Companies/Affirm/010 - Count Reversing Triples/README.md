# Count Reversing Triples

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/67840acad0faf7ec64cc3ada/practice?questionId=67840e27d0faf7ec64cc3adb |

## Problem

*(This question is a variation of the LeetCode question [334. Increasing Triplet Subsequence](https://leetcode.com/problems/increasing-triplet-subsequence/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an integer array `nums`, count the number of triplets `(i, j, k)` such that `i < j < k`, and `nums[i] > nums[j] > nums[k]`. Return the total count of such triplets.

**Constraints:**
- 0 ≤ `nums.length` ≤ `$$10^4$$ `
- `$$-10^5$$` ≤ `nums[i]` ≤ `$$10^5$$`

**Example 1:**
> **Input:** nums = [4, 1, 5, 3, 2]
**Output:** 2
**Explanation:** Only subarray [4, 3, 2] and [5, 3, 2] meet the requirement above. 

**Example 2:**
> **Input:** nums = [5, 4, 3, 2, 1]
**Output:** 10

**Example 3:**
> **Input:** nums = [2, 4, 1, 3, 5]
**Output:** 0

## Signature

```java
public int countReversingTriples(List<Integer> array)
```

## Test cases

**Case 1**

```
Input:    array = [4, 1, 5, 3, 2]
Expected: 2
```

**Case 2**

```
Input:    array = [5, 4, 3, 2, 1]
Expected: 10
```

**Case 3**

```
Input:    array = [2, 4, 1, 3, 5]
Expected: 0
```

**Case 4**

```
Input:    array = [1, 2, 3, 4, 5]
Expected: 0
```

**Case 5**

```
Input:    array = [5, 10, 3, 9, 6, 8, 1, 7]
Expected: 12
```
