# Match Cyclic Shift to Descending Sequence

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | EASY |
| Topics | ARRAY, SIMULATION |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a1900e3c81f779dc6a2319e/practice?questionId=6a19022ac81f779dc6a231ab |

## Problem

For an array `nums` of length `n` and a non-negative integer `t` with `0 ≤ t < n`, a **cyclic `t`-shift** of `nums` is the array obtained by taking the last `t` elements of `nums` and moving them, in order, to the front.  Concretely:

- `t = 0` leaves the array unchanged: `[nums[0], nums[1], ..., nums[n-1]]`.
- `t = 1` produces `[nums[n-1], nums[0], nums[1], ..., nums[n-2]]`. 
- `t = 2` produces `[nums[n-2], nums[n-1], nums[0], nums[1], ..., nums[n-3]]`.
- `t = n-1` produces `[nums[1], nums[2], ..., nums[n-1], nums[0]]`.

You are given an array `nums` that is a permutation of the integers `1, 2, ..., n`, where `n`  is the length of `nums` array. Find the integer `t` with `0 ≤ t < n` such that the cyclic `t`-shift of `nums` equals the **descending** sequence `[n, n - 1, ..., 1]`. If no such `t` exists, return `-1`.

**Constraints:**
- 3 ≤ `nums.length` ≤ 100
- 1 ≤ `nums[i]` ≤ `nums.length`
- `nums` contains each integer in [1, `nums.length`] exactly once.

**Example 1:**
> **Input:** nums = [3, 2, 1, 5, 4]
> **Output:** 2
> **Explanation:** Moving the last 2 elements (5 and 4) to the front of [3, 2, 1, 5, 4] produces [5, 4, 3, 2, 1], which is the descending sequence of length 5. So the answer is 2.

**Example 2:**
> **Input:** nums = [1, 4, 2, 3]
> **Output:** -1

**Example 3:**
> **Input:** nums = [1, 5, 4, 3, 2]
> **Output:** 4

## Signature

```java
public int matchCyclicShift(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [3, 2, 1, 5, 4]
Expected: 2
```

**Case 2**

```
Input:    nums = [1, 4, 2, 3]
Expected: -1
```

**Case 3**

```
Input:    nums = [1, 5, 4, 3, 2]
Expected: 4
```

**Case 4**

```
Input:    nums = [2, 1, 5, 4, 3]
Expected: 3
```

**Case 5**

```
Input:    nums = [4, 3, 2, 1, 6, 5]
Expected: 2
```

**Case 6**

```
Input:    nums = [1, 2, 3]
Expected: -1
```

**Case 7**

```
Input:    nums = [3, 2, 1]
Expected: 0
```
