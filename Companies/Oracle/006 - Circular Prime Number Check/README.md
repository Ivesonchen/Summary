# Circular Prime Number Check

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | MEDIUM |
| Topics | MATH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/68fd473647bea664c0bba33b/practice?questionId=68fd47ba47bea664c0bba33c |

## Problem

Given a positive integer `n`, determine if it is a **circular prime**. A circular prime is a number such that **every** cyclic rotation of its decimal digits is also prime. A rotation consists of moving the leftmost digit of `n` to the end, and repeating this operation as many times as there are digits. 

A prime number is a positive integer greater than `1` that has no positive divisors other than `1` and itself. By convention, `1` is not considered a prime number.

Return `true` if `n` is a circular prime, or `false` otherwise.

**Constraints:**

* 1 ≤ `n` ≤ `$$10^9$$`
* The decimal representation of `n` contains no digit `0`.

**Example 1:**
> **Input:** n = 197
> **Output:** true
> **Explanation:** 197 is a circular prime because when you treat it like a string and rotate it, 197 → 971 → 719, every rotation is still a prime number.

**Example 2:**
> **Input:** n = 23
> **Output:** false

**Example 3:**
> **Input:** n = 2
> **Output:** true

## Signature

```java
public boolean isCircularPrime(int n)
```

## Test cases

**Case 1**

```
Input:    n = 2
Expected: true
```

**Case 2**

```
Input:    n = 23
Expected: false
```

**Case 3**

```
Input:    n = 197
Expected: true
```

**Case 4**

```
Input:    n = 119
Expected: false
```

**Case 5**

```
Input:    n = 11
Expected: true
```

**Case 6**

```
Input:    n = 113
Expected: true
```

**Case 7**

```
Input:    n = 1
Expected: false
```

**Case 8**

```
Input:    n = 1999999973
Expected: false
```
