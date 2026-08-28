# Valid Zero-Based Permutation Check

| Field | Value |
| --- | --- |
| Company | Tesla |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/tesla/coding-questions/69cb1cc0ff3ebde766cedbbc/practice?questionId=69cb2283ff3ebde766cedbdd |

## Problem

You are given an integer array `nums` of length `n`. Determine whether `nums` is a permutation of `[0, 1, 2, ..., n-1]`. A valid permutation contains every integer from `0` to `n-1` **exactly once**. Array values may include integers outside this range. You may modify `nums` in-place, and your solution must use ***O(1)* extra space**.

**Constraints:**
- 1 ≤ `nums.length` ≤ 10<sup>5</sup>
- -10<sup>4</sup> ≤ `nums[i]` ≤ 10<sup>4</sup>

**Example 1:**
> **Input:** nums = [0, 1, 2, 3]
> **Output:** true
> **Explanation:** The array contains every value from 0 to 3 exactly once, forming a valid permutation of [0, 1, 2, 3].

**Example 2:**
> **Input:** nums = [2, 0, 1]
> **Output:** true

**Example 3:**
> **Input:** nums = [0, 1, 1, 3]
> **Output:** false

## Signature

```java
public boolean isPermutation(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [0, 1, 2, 3]
Expected: true
```

**Case 2**

```
Input:    nums = [2, 0, 1]
Expected: true
```

**Case 3**

```
Input:    nums = [0, 1, 1, 3]
Expected: false
```

**Case 4**

```
Input:    nums = [1, 2, 3, 4]
Expected: false
```

**Case 5**

```
Input:    nums = [0]
Expected: true
```

**Case 6**

```
Input:    nums = [-1, 0, 1]
Expected: false
```

**Case 7**

```
Input:    nums = [3, 2, 1, 0]
Expected: true
```

**Case 8**

```
Input:    nums = [0, 0, 0, 0]
Expected: false
```
