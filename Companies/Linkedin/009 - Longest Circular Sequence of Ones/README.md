# Longest Circular Sequence of Ones

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/688baabb3867670cfb894156/practice?questionId=688baac33867670cfb894157 |

## Problem

*(This question is a variation of the LeetCode question [1004. Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/). If you haven't completed that question yet, it is recommended to solve it first.)*

A network engineer is monitoring a circular buffer of packet success indicators. Each element in the buffer is either a **1** (success) or a **0** (failure). Given a binary array `nums` arranged **circularly**, you may flip **at most** `k` **0**s into **1**s. 

Return the **maximum** number of consecutive ones obtainable in the circular array after up to `k` flips.

**Constraints:**

* `$$1$$` ≤ `nums.length` ≤ `$$10^5$$`
* `$$0$$` ≤ `k` ≤ `nums.length`
* `nums[i]` is either 0 or 1.

**Example 1:**

> **Input:** nums = \[1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0], k = 2
> **Output:** 9
> **Explanation:** Flipping the zeros at index 5 and 10 gives [1, 1, 1, 0, 0, **1**, 1, 1, 1, 1, **1**], yielding nine consecutive ones from index 5 to index 10, and index 0 to index 2.

**Example 2:**

> **Input:** nums = \[0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1], k = 3
> **Output:** 10

**Example 3:**

> **Input:** nums = \[1, 0, 1, 1, 0], k = 1
> **Output:** 4

## Signature

```java
public int longestOnes(int[] nums, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0]
Input:    k = 2
Expected: 9
```

**Case 2**

```
Input:    nums = [0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1]
Input:    k = 3
Expected: 10
```

**Case 3**

```
Input:    nums = [1, 0, 1, 1, 0]
Input:    k = 1
Expected: 4
```

**Case 4**

```
Input:    nums = [0, 0, 0, 0, 0]
Input:    k = 2
Expected: 2
```

**Case 5**

```
Input:    nums = [1, 1, 1, 1, 1]
Input:    k = 2
Expected: 5
```

**Case 6**

```
Input:    nums = [0, 1, 1, 0, 0, 1, 1, 1, 0, 1]
Input:    k = 3
Expected: 9
```

**Case 7**

```
Input:    nums = [0, 0, 1, 0, 1]
Input:    k = 5
Expected: 5
```

**Case 8**

```
Input:    nums = [1, 1, 0, 1, 1, 1]
Input:    k = 0
Expected: 5
```
