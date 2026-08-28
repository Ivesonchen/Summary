# Prefix Frequency Partition

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a330e616849fecc81440a3b/practice?questionId=6a330e686849fecc81440a3c |

## Problem

You are given a string `s` consisting only of uppercase English letters `'A'` to `'Z'`. A positive integer `len` is called **valid** if:

1. `len` is the length of some prefix of `s`;
2. The entire string `s` can be split into one or more non-overlapping substrings of length `len`.
3. Every substring has exactly the same character frequency distribution as the prefix `s[0..len - 1]`.

The substrings do not need to be identical. They only need to contain the same number of each character. Equivalently, a prefix length `len` is valid if `s` can be partitioned into blocks of length `len`, and every block has the same character frequency distribution as the prefix `s[0..len - 1]`.

Return the number of valid prefix lengths.

**Constraints:**
* 1 <= `s.length()` <= `$$10^5$$`
* `s` consists only of uppercase English letters `'A'` to `'Z'`.

**Example 1:**

> **Input:** s = "ABABAB"
> **Output:** 2
> **Explanation:** The valid prefix lengths are 2 and 6.
> * For len = 2, the prefix is "AB", whose character counts are {A: 1, B: 1}. The string can be split into ["AB", "AB", "AB"], and every block has the same character count.
> * For len = 6, the prefix is the entire string, so it forms one block and is always valid.

**Example 2:**
> **Input:** s = "ABABABABABABABAB"
> **Output:** 4

**Example 3:**
> **Input:** s = "ABBA"
> **Output:** 2

## Signature

```java
public int countValidPartitions(String s)
```

## Test cases

**Case 1**

```
Input:    s = "ABABAB"
Expected: 2
```

**Case 2**

```
Input:    s = "ABABABABABABABAB"
Expected: 4
```

**Case 3**

```
Input:    s = "ABBA"
Expected: 2
```

**Case 4**

```
Input:    s = "ABBBAA"
Expected: 1
```

**Case 5**

```
Input:    s = "ABCABCABCABC"
Expected: 3
```

**Case 6**

```
Input:    s = "AAAA"
Expected: 3
```
