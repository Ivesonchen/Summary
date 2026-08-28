# Collatz Sequence Steps

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING, MEMOIZATION |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68d833adae12841706c1fc57/practice?questionId=68d833b5ae12841706c1fc58 |

## Problem

The **Collatz conjecture** defines a process for any positive integer. Given an integer `n`, perform the following operations repeatedly until `n` becomes 1:

* If `n` is **even**, replace `n` with `n / 2`.
* If `n` is **odd**, replace `n` with `3 * n + 1`.

It is conjectured that this process will always reach `1`, no matter the starting value of `n`. Your task is to determine how many steps it takes for a given `n` to reach `1`.

**Constraints:**

-   `$$1$$` ≤ `n` ≤ `$$10^{\text{6}}$$`

**Example 1:**

> **Input:** n = 6
> **Output:** 8
> **Explanation:** The sequence for n = 6 proceeds as follows: 
> * Step 1: 6 is even, so the next number is 6 / 2 = 3.
> * Step 2: 3 is odd, so the next number is 3 * 3 + 1 = 10.
> * Step 3: 10 is even, so the next number is 10 / 2 = 5.
> * Step 4: 5 is odd, so the next number is 3 * 5 + 1 = 16.
> * Step 5: 16 is even, so the next number is 16 / 2 = 8.
> * Step 6: 8 is even, so the next number is 8 / 2 = 4.
> * Step 7: 4 is even, so the next number is 4 / 2 = 2.
> * Step 8: 2 is even, so the next number is 2 / 2 = 1.

**Example 2:**

> **Input:** n = 1
> **Output:** 0

**Example 3:**

> **Input:** n = 3
> **Output:** 7

## Signature

```java
public int collatzSteps(int n)
```

## Test cases

**Case 1**

```
Input:    n = 6
Expected: 8
```

**Case 2**

```
Input:    n = 1
Expected: 0
```

**Case 3**

```
Input:    n = 3
Expected: 7
```

**Case 4**

```
Input:    n = 16
Expected: 4
```

**Case 5**

```
Input:    n = 27
Expected: 111
```

**Case 6**

```
Input:    n = 10
Expected: 6
```

**Case 7**

```
Input:    n = 5
Expected: 5
```

**Case 8**

```
Input:    n = 20
Expected: 7
```

**Case 9**

```
Input:    n = 100000
Expected: 128
```

**Case 10**

```
Input:    n = 97
Expected: 118
```
