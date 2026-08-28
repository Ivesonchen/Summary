# Minimum Operations to Sort by Rotate and Flip

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a32d62365569fa70cc7eba2/practice?questionId=6a32d62c65569fa70cc7eba3 |

## Problem

Given an integer array `arr` of `n` **distinct** integers, you have exactly two operations available, each counted as one step:

- **Rotate**: Move the first element to the end of the array. For example, `[a, b, c, d]` becomes `[b, c, d, a]`.
- **Flip**: Reverse the entire array. For example, `[a, b, c, d]` becomes `[d, c, b, a]`.

You may apply these operations in any order and any number of times. Return the **minimum** number of steps to sort `arr` in **non-decreasing** order, or `-1` if it is not possible to reach the sorted order using these operations.

**Constraints:**
- 1 ≤ `n` ≤ 8
- `$$-10^4$$` ≤ `arr[i]` ≤ `$$10^4$$`

**Example 1:**
> **Input:** arr = [3, 2, 1]
> **Output:** 1
> **Explanation:** Applying Flip once transforms [3, 2, 1] into [1, 2, 3], which is sorted.

**Example 2:**
> **Input:** arr = [2, 1, 4, 3]
> **Output:** 3

**Example 3:**
> **Input:** arr = [2, 1, 3]
> **Output:** 2

## Signature

```java
public int minSteps(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [3, 2, 1]
Expected: 1
```

**Case 2**

```
Input:    arr = [2, 1, 4, 3]
Expected: 3
```

**Case 3**

```
Input:    arr = [2, 1, 3]
Expected: 2
```

**Case 4**

```
Input:    arr = [2, 1, 3, 4]
Expected: -1
```

**Case 5**

```
Input:    arr = [3, 4, 1, 2]
Expected: 2
```

**Case 6**

```
Input:    arr = [1]
Expected: 0
```

**Case 7**

```
Input:    arr = [1, -2, -5]
Expected: 1
```

**Case 8**

```
Input:    arr = [1, 2, 3]
Expected: 0
```
