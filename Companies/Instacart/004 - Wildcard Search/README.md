# Wildcard Search

| Field | Value |
| --- | --- |
| Company | Instacart |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/instacart/coding-questions/6881593cf96758aa78e1d6b0/practice?questionId=68815970f96758aa78e1d6b1 |

## Problem

Given a string `pattern` representing a search pattern (which may include the wildcard character `'*'`), and a string `str` representing the input sequence.

The wildcard `'*'` in `pattern` can match **zero or more** arbitrary characters in `str`. All other characters in `pattern` must appear in `str` in the same order. Return the first **starting index** (0-based) in `str` where the pattern matches. If there is no such match, return `-1`.

**Constraints:**

* `pattern` and `str` consist only of uppercase English letters and the wildcard character `'*'`.
* 0 ≤ `pattern.length`, `str.length` ≤ `$$10^5$$`

**Example 1:**

> **Input:** pattern = "\*\*A", str = "CDFGAGB"
> **Output:** 0
> **Explanation:** The two wildcards can match the first four letters ("CDFG"), and the pattern's "A" matches at index 4. Thus, the pattern matches starting from index 0.

**Example 2:**

> **Input:** pattern = "A\*", str = "CDFGAGB"
> **Output:** 4

**Example 3:**

> **Input:** pattern = "B\*\*Y", str = "PROGRAMMING"
> **Output:** -1

## Signature

```java
public int searchIndex(String pattern, String str)
```

## Test cases

**Case 1**

```
Input:    pattern = "**A"
Input:    str = "CDFGAGB"
Expected: 0
```

**Case 2**

```
Input:    pattern = "A*"
Input:    str = "CDFGAGB"
Expected: 4
```

**Case 3**

```
Input:    pattern = "B**Y"
Input:    str = "PROGRAMMING"
Expected: -1
```

**Case 4**

```
Input:    pattern = "PRO*"
Input:    str = "PROGRAMMING"
Expected: 0
```

**Case 5**

```
Input:    pattern = "P***G*M**G"
Input:    str = "PROGRAMMING"
Expected: 0
```

**Case 6**

```
Input:    pattern = "ZX*"
Input:    str = "JAVACODE"
Expected: -1
```

**Case 7**

```
Input:    pattern = ""
Input:    str = "TESTING"
Expected: -1
```

**Case 8**

```
Input:    pattern = "***"
Input:    str = "DATABASE"
Expected: 0
```

**Case 9**

```
Input:    pattern = "A*G"
Input:    str = "TESTING"
Expected: -1
```
