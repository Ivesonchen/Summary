# Minimal Difference in Two Arrays

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | TWO_POINTER |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/688a81cd32b6b01c49be543a/practice?questionId=688a81d832b6b01c49be543b |

## Problem

You are given two integer arrays, `A` and `B`, both sorted in ascending order. Implement a function `findMinAbsDiffPair(A, B)` that returns a pair of values `[a, b]`, where `a` comes from array `A` and `b` comes from array `B`, such that the absolute difference `|a - b|` is **minimum**.
If multiple pairs have the same minimum difference, return the one with the **smallest** `a`; if there is still a tie, return the one with the **smallest** `b`.

**Constraints:**

* `$$1$$` ≤ `A.length`, `B.length` ≤ `$$10^5$$`
* `$$–10^9$$` ≤ each element of `A`, `B` ≤ `$$10^9$$`
* `A` and `B` are sorted in non‑decreasing order

**Example 1:**

> **Input:** A = \[1, 3, 8], B = \[2, 5, 9]
> **Output:** \[1, 2]
> **Explanation:** The smallest absolute difference is 1, first achieved by the pair [1, 2]. [8, 9] also has the smallest absolute difference, but by the rule of tie breaking, [1, 2] has the smallest numbers. 

**Example 2:**

> **Input:** A = \[-1, 3, 8, 15, 20], B = \[5, 10, 17, 23]
> **Output:** \[15, 17]

**Example 3:**

> **Input:** A = \[-10, -5, 0, 5], B = \[-8, -3, 2, 7]
> **Output:** \[-5, -3]

## Signature

```java
public int[] findMinAbsDiffPair(int[] A, int[] B)
```

## Test cases

**Case 1**

```
Input:    A = [1, 3, 8]
Input:    B = [2, 5, 9]
Expected: [1, 2]
```

**Case 2**

```
Input:    A = [-1, 3, 8, 15, 20]
Input:    B = [5, 10, 17, 23]
Expected: [3, 5]
```

**Case 3**

```
Input:    A = [-10, -5, 0, 5]
Input:    B = [-8, -3, 2, 7]
Expected: [-10, -8]
```

**Case 4**

```
Input:    A = [5]
Input:    B = [3]
Expected: [5, 3]
```

**Case 5**

```
Input:    A = [1, 2, 3]
Input:    B = [2, 4, 6]
Expected: [2, 2]
```

**Case 6**

```
Input:    A = [1, 5, 10, 20, 40, 80]
Input:    B = [6, 9, 15, 25, 45]
Expected: [5, 6]
```

**Case 7**

```
Input:    A = [100, 200, 300]
Input:    B = [150, 250, 350]
Expected: [100, 150]
```

**Case 8**

```
Input:    A = [1, 100]
Input:    B = [2, 3, 4, 5, 50, 99]
Expected: [1, 2]
```

**Case 9**

```
Input:    A = [1, 3, 5]
Input:    B = [2, 4, 6]
Expected: [1, 2]
```

**Case 10**

```
Input:    A = [5, 5, 5]
Input:    B = [3, 7, 9]
Expected: [5, 3]
```
