# Fancy Number

| Field | Value |
| --- | --- |
| Company | Hrt |
| Difficulty | MEDIUM |
| Topics | MATH, BIT_MANIPULATION |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/hrt/coding-questions/69c0a13221f6ab42269647a5/practice?questionId=69c0a3ed21f6ab42269647c2 |

## Problem

A number is fancy if every digit in its base-4 representation is either `0` or `1`. For example, `17` is fancy because its base-4 representation is `101`, while `18` is not because its base-4 representation is `102`.

Given a positive integer `n`, return the number of fancy positive integers that are **strictly less than** `n`.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^9$$`

**Example 1:**
> **Input:** n = 18
> **Output:** 5
> **Explanation:** Numbers below are all the fancy positive integers smaller than 18, so the answer is 5.
> - 1 in base 4 is 1.
> - 4 in base 4 is 10.
> - 5 in base 4 is 11.
> - 16 in base 4 is 100.
> - 17 in base 4 is 101.

**Example 2:**
> **Input:** n = 6
> **Output:** 3

**Example 3:**
> **Input:** n = 1
> **Output:** 0

## Signature

```java
public int countFancy(int n)
```

## Test cases

**Case 1**

```
Input:    n = 18
Expected: 5
```

**Case 2**

```
Input:    n = 6
Expected: 3
```

**Case 3**

```
Input:    n = 1
Expected: 0
```

**Case 4**

```
Input:    n = 2
Expected: 1
```

**Case 5**

```
Input:    n = 64
Expected: 7
```

**Case 6**

```
Input:    n = 100
Expected: 15
```

**Case 7**

```
Input:    n = 1000000000
Expected: 32767
```
