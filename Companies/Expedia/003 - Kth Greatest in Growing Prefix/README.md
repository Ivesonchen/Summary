# Kth Greatest in Growing Prefix

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | EASY |
| Topics | HEAP, QUEUE |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/6a04f73a3141bbc31efdd6f0/practice?questionId=6a04f7473141bbc31efdd6f1 |

## Problem

*(This question is a variation of the LeetCode question [703. Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a permutation `arr` of the integers from `1` to `n` (each integer appears exactly once), and an integer `k`. For each prefix of `arr` of length `i`, where `i` ranges `[k, n]` inclusive, find the `$$k^{\text{th}}$$` greatest element among the first `i` elements.

The `$$k^{\text{th}}$$` greatest element is the element that would appear at position `k` when the prefix is sorted in **descending** order (1-indexed).

Return an array of length `n - k + 1`, containing the answers for prefix lengths from `k` to `n` in order.

**Constraints:**
- 1 ≤ `arr.length` ≤ 2 × 10<sup>5</sup>
- 1 ≤ `arr[i]` ≤ `arr.length`, all values distinct
- 1 ≤ `k` ≤ `arr.length`

**Example 1:**
> **Input:** arr = [4, 2, 1, 3], k = 2
> **Output:** [2, 2, 3]
> **Explanation:** For each prefix starting at length k = 2, find the 2nd greatest element:
> - Prefix [4, 2]: sorted descending [4, 2], 2nd greatest = 2. 
> - Prefix [4, 2, 1]: sorted [4, 2, 1], 2nd greatest = 2. 
> - Prefix [4, 2, 1, 3]: sorted [4, 3, 2, 1], 2nd greatest = 3.

**Example 2:**
> **Input:** arr = [3, 1, 4, 2, 5], k = 1
> **Output:** [3, 3, 4, 4, 5]

**Example 3:**
> **Input:** arr = [4, 2, 1, 3], k = 4
> **Output:** [1]

## Signature

```java
public int[] getGreatestElements(int[] arr, int k)
```

## Test cases

**Case 1**

```
Input:    arr = [4, 2, 1, 3]
Input:    k = 2
Expected: [2, 2, 3]
```

**Case 2**

```
Input:    arr = [3, 1, 4, 2, 5]
Input:    k = 1
Expected: [3, 3, 4, 4, 5]
```

**Case 3**

```
Input:    arr = [4, 2, 1, 3]
Input:    k = 4
Expected: [1]
```

**Case 4**

```
Input:    arr = [1, 2, 3, 4, 5]
Input:    k = 2
Expected: [1, 2, 3, 4]
```

**Case 5**

```
Input:    arr = [5, 4, 3, 2, 1]
Input:    k = 2
Expected: [4, 4, 4, 4]
```

**Case 6**

```
Input:    arr = [1]
Input:    k = 1
Expected: [1]
```

**Case 7**

```
Input:    arr = [2, 5, 1, 4, 3]
Input:    k = 4
Expected: [1, 2]
```

**Case 8**

```
Input:    arr = [7, 3, 5, 1, 6, 2, 8, 4]
Input:    k = 3
Expected: [3, 3, 5, 5, 6, 6]
```
