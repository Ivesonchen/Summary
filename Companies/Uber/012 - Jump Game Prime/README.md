# Jump Game Prime

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e9319cfbaf3da641828683/practice?questionId=69e931b2fbaf3da641828684 |

## Problem

*(This question is a variation of the LeetCode question [1696. Jump Game VI](https://leetcode.com/problems/jump-game-vi/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a 0-indexed integer array `nums` of length `n`. Starting at index `0`, you can jump forward using one of two move types at each step:

- Jump exactly `1` step forward
- Jump exactly `p` steps forward, where `p` is any **prime number whose last digit is `3`** (e.g., `3`, `13`, `23`, `43`, ...)

At every index you land on, including the start (index `0`) and the destination (index `n - 1`), you collect the value at that position. Return the **maximum** total sum you can collect along any valid path from index `0` to index `n - 1`.

**Constraints:**
- 1 ≤ `nums.length` ≤ `$$10^4$$`
- `$$-10^4$$` ≤ `nums[i]` ≤ `$$10^4$$`

**Example 1:**
> **Input:** nums = [3, -2, -3, 4, 5]
> **Output:** 12
> **Explanation:** Jumping 3 steps from index 0 lands on index 3, then 1 step to index 4, collecting 3 + 4 + 5 = 12. Taking all 1-step hops instead yields 3 + (−2) + (−3) + 4 + 5 = 7, which is worse. Since 3 is a prime whose last digit is 3, the large jump is a valid move, and the maximum collectible sum is 12.

**Example 2:**
> **Input:** nums = [1, 2, 3, 4, 5]
> **Output:** 15

**Example 3:**
> **Input:** nums = [5, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 8]
> **Output:** 13

## Signature

```java
public int maxSumJump(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [3, -2, -3, 4, 5]
Expected: 12
```

**Case 2**

```
Input:    nums = [1, 2, 3, 4, 5]
Expected: 15
```

**Case 3**

```
Input:    nums = [5, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 8]
Expected: 13
```

**Case 4**

```
Input:    nums = [7]
Expected: 7
```

**Case 5**

```
Input:    nums = [5, -100, 10, -100, 20, 30]
Expected: -45
```

**Case 6**

```
Input:    nums = [-1, -2, -3, -4]
Expected: -5
```

**Case 7**

```
Input:    nums = [10, -100, 2, 3, 4]
Expected: 17
```

**Case 8**

```
Input:    nums = [1, -5, 3]
Expected: -1
```
