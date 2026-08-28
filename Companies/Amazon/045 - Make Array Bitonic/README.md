# Make Array Bitonic

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/677de038052a260e01657067/practice?questionId=677de134052a260e01657068 |

## Problem

You are given an array `arr` of `n` integers. In a single operation, you can reduce any element of the array by 1. Find the minimum number of operations required to transform the array into a **bitonic array**.

A bitonic array satisfies the following conditions:

1. It may have a prefix and/or suffix consisting only of zeros.
2. The non-zero part of the array must strictly increase from `1` to a peak value `k` and then decrease back to `1`.

Example of a valid bitonic array: [0, 1, 2, 3, 2, 1, 0, 0].

**Constraints:**
- 1 <= `n` <= `$$10^5$$`
- 0 <= `arr[i]` <= `$$10^9$$`

**Example 1:**
> **Input:** arr = [3, 3, 3, 3, 3]
> **Output:** 6
> **Explanation:** Final Array: [1, 2, 3, 2, 1]. The minimal number of operations required is 1 + 2 + 0 + 2 + 1 = 6.

**Example 2:**
> **Input:** arr = [1, 1, 3, 1, 1]
> **Output:** 3
> **Explanation:** Final Array: [0, 1, 2, 1, 0]. The minimal number of operations required is 1 + 0 + 1 + 2 + 0 = 3

**Example 3:**
> **Input:** arr = [1, 2, 1, 3, 2]
> **Output:** 5
> **Explanation:** Final Array: [1, 2, 1, 0, 0] or [0, 0, 1, 2, 1]. The minimal number of operations required is  0 + 0 + 0 + 3 + 2 = 5 or 1 + 2 + 0 + 1 + 1 = 5

## Signature

```java
public int makeArrayBitonic(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [3, 3, 3, 3, 3]
Expected: 6
```

**Case 2**

```
Input:    arr = [1, 1, 3, 1, 1]
Expected: 3
```

**Case 3**

```
Input:    arr = [1, 2, 1, 3, 2]
Expected: 5
```

**Case 4**

```
Input:    arr = [9, 9, 0, 9, 9]
Expected: 35
```
