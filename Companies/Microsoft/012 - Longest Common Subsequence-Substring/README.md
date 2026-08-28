# Longest Common Subsequence-Substring

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | STRING, DYNAMIC_PROGRAMMING |
| Interview stage | OA, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a0236a62608e589a944a2b9/practice?questionId=6a0237332608e589a944a2be |

## Problem

*(This question is a variation of the LeetCode question [1143. Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given two strings `x` and `y`, return the length of the **longest subsequence** of `x` that is also a **substring** of `y`. If no non-empty match exists, return `0`.

A subsequence is formed by deleting zero or more characters from a string without changing the order of the remaining characters. A substring is a contiguous segment of one or more characters within a string.

**Constraints:**
- 1 ≤ `x.length()`, `y.length()` ≤ 1000

**Example 1:**
> **Input:** x = "abcd", y = "abdc"
> **Output:** 3
> **Explanation:** The longest string that is both a subsequence of "abcd" and a substring of "abdc" is "abd" (length 3). It is a subsequence of "abcd" using positions 0, 1, and 3, and a substring of "abdc" at positions 0 to 2.

**Example 2:**
> **Input:** x = "abcde", y = "zzbcdzz"
> **Output:** 3

**Example 3:**
> **Input:** x = "axbxcxd", y = "abcd"
> **Output:** 4

## Signature

```java
public int longestSubsequence(String x, String y)
```

## Test cases

**Case 1**

```
Input:    x = "abcd"
Input:    y = "abdc"
Expected: 3
```

**Case 2**

```
Input:    x = "abcde"
Input:    y = "zzbcdzz"
Expected: 3
```

**Case 3**

```
Input:    x = "axbxcxd"
Input:    y = "abcd"
Expected: 4
```

**Case 4**

```
Input:    x = "abc"
Input:    y = "xyz"
Expected: 0
```

**Case 5**

```
Input:    x = "abc"
Input:    y = "azbzc"
Expected: 1
```

**Case 6**

```
Input:    x = "aaaa"
Input:    y = "aa"
Expected: 2
```

**Case 7**

```
Input:    x = "ababa"
Input:    y = "baba"
Expected: 4
```

**Case 8**

```
Input:    x = "dcba"
Input:    y = "abcd"
Expected: 1
```
