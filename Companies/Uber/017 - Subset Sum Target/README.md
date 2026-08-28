# Subset Sum Target

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/68e870b380f69c7a0170688b/practice?questionId=68e870c780f69c7a0170688c |

## Problem

You are given a set of positive integers, `nums`, and a target integer, `target`.

Your task is to determine if there exists a **subset** of `nums` whose elements sum up to the given `target`. You may use each element in `nums` **at most once**.

Return `true` if such a subset exists, and `false` otherwise.

**Constraints:**

- 1 ≤ `nums.length` ≤ 1000
- 1 ≤ `nums[i]` ≤ 1000
- 1 ≤ `target` ≤ 1000
- All elements in `nums` are unique.

**Example 1:**
> **Input:** nums = [2, 5, 3, 11], target = 10
> **Output:** true
> **Explanation:** The subset {2, 5, 3} sums to 10.

**Example 2:**
> **Input:** nums = [3, 9, 4], target = 8
> **Output:** false

**Example 3:**
> **Input:** nums = [1, 2, 3, 7], target = 6
> **Output:** true

## Signature

```java
public boolean subsetSum(List<Integer> nums, int target)
```

## Test cases

**Case 1**

```
Input:    nums = [2, 5, 3, 11]
Input:    target = 10
Expected: true
```

**Case 2**

```
Input:    nums = [3, 9, 4]
Input:    target = 8
Expected: false
```

**Case 3**

```
Input:    nums = [1, 2, 3, 7]
Input:    target = 6
Expected: true
```

**Case 4**

```
Input:    nums = [3, 34, 4, 12, 5, 2]
Input:    target = 30
Expected: false
```

**Case 5**

```
Input:    nums = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19]
Input:    target = 100
Expected: true
```

**Case 6**

```
Input:    nums = []
Input:    target = 5
Expected: false
```

**Case 7**

```
Input:    nums = [1, 2, 3]
Input:    target = 0
Expected: true
```

**Case 8**

```
Input:    nums = [1, 2, 3]
Input:    target = 7
Expected: false
```
