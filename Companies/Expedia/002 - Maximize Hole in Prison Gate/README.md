# Maximize Hole in Prison Gate

| Field | Value |
| --- | --- |
| Company | Expedia |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/expedia/coding-questions/69fa55bf661bab75bbca3b9c/practice?questionId=69fa55d2661bab75bbca3b9d |

## Problem

*(This question is a variation of the LeetCode question [2943. Maximize Area of Square Hole in Grid](https://leetcode.com/problems/maximize-area-of-square-hole-in-grid/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A prisoner is planning to escape from prison. The gate consists of `n` horizontal bars and `m` vertical bars, equally spaced one unit apart, forming a grid where every opening has an initial area of `1 × 1`. The prisoner can remove certain bars to create larger openings.

Given `n`, `m`, and the 1-indexed indices of bars to remove (`h` for horizontal bars and `v` for vertical bars), return the area of the **largest** hole in the gate after all specified bars have been removed.

**Constraints:**
- 1 ≤ `n`, `m` ≤ 10<sup>4</sup>
- 1 ≤ `h.length` ≤ `n`
- 1 ≤ `v.length` ≤ `m`
- 1 ≤ `h[i]` ≤ `n`
- 1 ≤ `v[j]` ≤ `m`
- All values in `h` are distinct.
- All values in `v` are distinct.

**Example 1:**
> **Input:** n = 6, m = 6, h = [4], v = [2]
> **Output:** 4
> **Explanation:** 
> - Removing horizontal bar 4 creates a vertical gap of height 2 between the remaining bars at positions 3 and 5. 
> - Removing vertical bar 2 creates a horizontal gap of width 2 between the remaining bars at positions 1 and 3. 
> 
> The largest hole is 2 × 2 = 4.
>
> <img src="https://assets.hack2hire.com/post/69fa55bf661bab75bbca3b9c/107e69fe-b5ac-4781-8505-31e9600a9e60_20260505.jpg" alt="" height=300 />

**Example 2:**
> **Input:** n = 2, m = 2, h = [1], v = [2]
> **Output:** 4

**Example 3:**
> **Input:** n = 5, m = 5, h = [4, 2, 3], v = [3]
> **Output:** 8

## Signature

```java
public int prison(int n, int m, int[] h, int[] v)
```

## Test cases

**Case 1**

```
Input:    n = 6
Input:    m = 6
Input:    h = [4]
Input:    v = [2]
Expected: 4
```

**Case 2**

```
Input:    n = 2
Input:    m = 2
Input:    h = [1]
Input:    v = [2]
Expected: 4
```

**Case 3**

```
Input:    n = 5
Input:    m = 5
Input:    h = [4, 2, 3]
Input:    v = [3]
Expected: 8
```

**Case 4**

```
Input:    n = 5
Input:    m = 5
Input:    h = [1, 3, 5]
Input:    v = [2, 4]
Expected: 4
```

**Case 5**

```
Input:    n = 4
Input:    m = 4
Input:    h = [1, 2, 3, 4]
Input:    v = [2]
Expected: 10
```

**Case 6**

```
Input:    n = 3
Input:    m = 3
Input:    h = [1, 2, 3]
Input:    v = [1, 2, 3]
Expected: 16
```

**Case 7**

```
Input:    n = 3
Input:    m = 3
Input:    h = [3]
Input:    v = [3]
Expected: 4
```

**Case 8**

```
Input:    n = 1
Input:    m = 1
Input:    h = [1]
Input:    v = [1]
Expected: 4
```
