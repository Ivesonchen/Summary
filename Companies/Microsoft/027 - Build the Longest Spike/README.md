# Build the Longest Spike

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | SORTING, GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67d83d0b1989183df53824ec/practice?questionId=67d842e41989183df53824ed |

## Problem

A **spike** is defined as a sequence of integers that first strictly increases and then strictly decreases. The peak element belongs to both the increasing and the decreasing parts. For example, [4, 5, 7, 6, 3, 2] is a valid spike, but [1, 1, 5, 4, 3] is not because the first part is not strictly increasing.

You are given an array `arr` with *N*  integers. Your goal is to build the longest possible spike by choosing and reordering some (or all) numbers from the array. Determine the **maximum** length of the spike that the array can build.

**Constraints:**
- 1 ≤ *N* ≤ 100,000
- 1 ≤ `arr[i]` ≤ 1,000,000

**Example 1:**
> **Input:** arr = [2, 5, 3, 2, 4, 1] 
> **Output:** 6
> **Explanation:** One valid spike of length 6 is [2, 4, 5, 3, 2, 1]. The sequence strictly increases from 2 → 4 → 5 and strictly decreases from 5 → 3 → 2 → 1. Hence, the spike length is 6.

**Example 2:**
> **Input:** arr = [1, 2] 
> **Output:** 2 

**Example 3:**
> **Input:** arr = [1] 
> **Output:** 1

## Signature

```java
public int longestSpike(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [2, 5, 3, 2, 4, 1]
Expected: 6
```

**Case 2**

```
Input:    arr = [1, 2]
Expected: 2
```

**Case 3**

```
Input:    arr = [1]
Expected: 1
```

**Case 4**

```
Input:    arr = [2, 3, 3, 2, 2, 2, 1]
Expected: 4
```

**Case 5**

```
Input:    arr = [2, 2, 2, 2]
Expected: 1
```
