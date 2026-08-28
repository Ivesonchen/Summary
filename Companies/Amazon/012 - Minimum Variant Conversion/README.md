# Minimum Variant Conversion

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | GREEDY, SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a330b946849fecc81440a20/practice?questionId=6a330b986849fecc81440a21 |

## Problem

A factory tracks two variants of a product: variant A (`0`) and variant B (`1`). You are given a binary array `product` of length `n` and a positive integer `k`.

In a single operation, you:
1. Choose a contiguous subarray of exactly `k` elements at indices `[l, r]` (where `r - l + 1 = k`).
2. Pay a cost equal to the **current sum** of all elements in `product[l..r]`.
3. Choose any index in `[l, r]` where the element is `1` and set it to `0`. 

Return the **minimum total cost** to convert every `1` to `0`. It is guaranteed that all `1`s can always be converted to `0`s.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^4$$`
- 1 ≤ `k` ≤ `n`
- `product[i]` is `0` or `1`

**Example 1:**
> **Input:** product = [0, 1, 0, 1, 0], k = 3
> **Output:** 2
> **Explanation:** The minimal conversion is achieved as follows:
> - Operation 1: Choose window [0, 2] (current values [0, 1, 0]), cost = 0 + 1 + 0 = 1. Flip `product[1]` to 0. Array becomes [0, 0, 0, 1, 0].
> - Operation 2: Choose window [2, 4] (current values [0, 1, 0]), cost = 0 + 1 + 0 = 1. Flip `product[3]` to 0. Array becomes [0, 0, 0, 0, 0].
> - Total cost = 1 + 1 = 2.

**Example 2:**
> **Input:** product = [1, 1, 1, 1, 1], k = 3
> **Output:** 8

**Example 3:**
> **Input:** product = [1, 0, 1], k = 2
> **Output:** 2

## Signature

```java
public int minConversionCost(int[] product, int k)
```

## Test cases

**Case 1**

```
Input:    product = [0, 1, 0, 1, 0]
Input:    k = 3
Expected: 2
```

**Case 2**

```
Input:    product = [1, 1, 1, 1, 1]
Input:    k = 3
Expected: 8
```

**Case 3**

```
Input:    product = [1, 0, 1]
Input:    k = 2
Expected: 2
```

**Case 4**

```
Input:    product = [0, 1, 1, 0, 1]
Input:    k = 3
Expected: 4
```

**Case 5**

```
Input:    product = [1, 1, 0, 1, 1]
Input:    k = 4
Expected: 7
```

**Case 6**

```
Input:    product = [1, 0, 1, 1]
Input:    k = 4
Expected: 6
```

**Case 7**

```
Input:    product = [0, 0, 0]
Input:    k = 2
Expected: 0
```

**Case 8**

```
Input:    product = [1]
Input:    k = 1
Expected: 1
```
