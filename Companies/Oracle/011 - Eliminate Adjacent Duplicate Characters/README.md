# Eliminate Adjacent Duplicate Characters

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/688fdf98b3f942cc1004c024/practice?questionId=688fe380b3f942cc1004c02a |

## Problem

You are given a lowercase string `str` of length *L*. In one operation, you may change any single character to any other lowercase letter. Determine the **minimum** number of operations required so that **no two adjacent characters** in the string are the same.

**Constraints:**

* 1 ≤ *L* ≤ `$$10^5$$`
* `str` consists only of lowercase English letters (`'a'` - `'z'`).

**Example 1:**

> **Input:** str = "caaab"
> **Output:** 1
> **Explanation:** Change the second 'a' (index 2) to any letter other than 'a' or 'c' (for instance 'b'), yielding "cabab", which has no adjacent duplicates.

**Example 2:**

> **Input:** str = "xxxxxxx"
> **Output:** 3

**Example 3:**

> **Input:** str = "ab"
> **Output:** 0

## Signature

```java
public int minOperations(String str)
```

## Test cases

**Case 1**

```
Input:    str = "caaab"
Expected: 1
```

**Case 2**

```
Input:    str = "xxxxxxx"
Expected: 3
```

**Case 3**

```
Input:    str = "ab"
Expected: 0
```

**Case 4**

```
Input:    str = "aabbaa"
Expected: 3
```

**Case 5**

```
Input:    str = "a"
Expected: 0
```
