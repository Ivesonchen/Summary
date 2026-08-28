# Subset Sum Equals K

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING, MEMOIZATION |
| Interview stage | ONSITE, SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/677c87c55cbaff553b53b06d/practice?questionId=677c8aba5cbaff553b53b06e |

## Problem

*(This question is a variation of the LeetCode question [39. Combination Sum](https://leetcode.com/problems/combination-sum/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a list of **positive** integers and a target number `k`, write a function that returns `true` if there exists a subset of `nums` that adds up to `k`, and `false` otherwise. Note that numbers can appear more than once in the list. 

**Constraints:**
- 1 <= nums.length <= 1000
- 1 <= nums[i] <= `$$10^6$$`
- 1 <= k <= `$$10^9$$`

**Example 1:**
> **Input:** nums = [12, 1, 61, 5, 9, 2], k = 24
**Output:** true
**Explanation:** There exists a subset [12, 9, 2, 1] that sums up to 24.

**Example 2:**
> **Input:** nums = [3, 34, 4, 12, 5, 2, 2], k = 9
**Output:** true
**Explanation:** There exists a subset [4, 5] that sums up to 9.

**Example 3:**
> **Input:** nums = [5, 3, 9, 2, 7], k = 6
**Output:** false

## Signature

```java
public boolean findSubsetSum(int[] nums, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [12, 1, 61, 5, 9, 2]
Input:    k = 24
Expected: true
```

**Case 2**

```
Input:    nums = [3, 34, 4, 12, 5, 2, 2]
Input:    k = 9
Expected: true
```

**Case 3**

```
Input:    nums = [5, 3, 9, 2, 7]
Input:    k = 6
Expected: false
```

**Case 4**

```
Input:    nums = [7, 3, 2, 5, 8]
Input:    k = 14
Expected: true
```

**Case 5**

```
Input:    nums = [10, 20, 15, 5, 25]
Input:    k = 53
Expected: false
```
