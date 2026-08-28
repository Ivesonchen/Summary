# Minimum Operations to Reduce to Zero

| Field | Value |
| --- | --- |
| Company | Twosigma |
| Difficulty | MEDIUM |
| Topics | MATH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/twosigma/coding-questions/6982c645d92d0020410a9911/practice?questionId=698793abfedd959e9aa444b7 |

## Problem

*(This question is a variation of the LeetCode question [397. Integer Replacement
](https://leetcode.com/problems/integer-replacement/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a positive integer `n`. Your task is to reduce this number to zero using as few steps as possible.

In one move, you can add or subtract any power of two (E.g. 1, 2, 4, 8, 16, …). You may make the number negative during the process.

Return the **minimum** number of moves required to make `n` become `0`.

**Constraints:**
- 1 ≤ `n` < `$$2^{31} -1$$`

  
**Example 1:**
> **Input:** n = 5
> **Output:** 2
> **Explanation:** One way to reach zero in two steps: 
> -  `$$5 - 2^2 = 1$$`
> -  `$$1 - 2^0 = 0$$`

**Example 2:**
> **Input:** n = 21
> **Output:** 3

**Example 3:**
> **Input:** n = 1
> **Output:** 1

## Signature

```java
public int getMinOperations(int n)
```

## Test cases

**Case 1**

```
Input:    n = 5
Expected: 2
```

**Case 2**

```
Input:    n = 21
Expected: 3
```

**Case 3**

```
Input:    n = 1
Expected: 1
```

**Case 4**

```
Input:    n = 3
Expected: 2
```

**Case 5**

```
Input:    n = 15
Expected: 2
```

**Case 6**

```
Input:    n = 100
Expected: 3
```

**Case 7**

```
Input:    n = 1023
Expected: 2
```

**Case 8**

```
Input:    n = 1048575
Expected: 2
```
