# Wildcard Matching

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | HARD |
| Topics | TWO_POINTER, STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/67798becdcf91f8e3c1c310c/practice?questionId=67799006dcf91f8e3c1c310d |

## Problem

> From an anonymous candidate: You are more recommended to use two pointers instead of dynamic programming to solve this problem during the interview

*(This qustion is a variation of a LeetCode question [44. Wildcard Matching](https://leetcode.com/problems/wildcard-matching/description/).)*

Given an input string `s` and a pattern `p`, implement wildcard pattern matching with support for `'*'` where:

- `'*'` Matches any sequence of characters (including the empty sequence).
- The matching should cover the entire input string (not partial).

**Constraints:**
- 0 <= `s.length`, `p.length` <= 2000
- `s` contains only lowercase English letters.
- `p` contains only lowercase English letters and `'*'` characters.

**Example 1:**
> **Input:** s = "aa", p = "a\*"
**Output:** true
**Explanation:** The pattern "a*" matches the entire string "aa" by replacing "*" with "a".

**Example 2:**
> **Input:** s = "ceebbccac", p = "c\*b\*a"
**Output:** false

**Example 3:**
> **Input:** s = "abcde", p = "\*"
**Output:** true

## Signature

```java
public boolean isMatch(String s, String p)
```

## Test cases

**Case 1**

```
Input:    s = "aa"
Input:    p = "a*"
Expected: true
```

**Case 2**

```
Input:    s = "ceebbccac"
Input:    p = "c*b*a"
Expected: false
```

**Case 3**

```
Input:    s = "abcde"
Input:    p = "*"
Expected: true
```

**Case 4**

```
Input:    s = "aa"
Input:    p = "a"
Expected: false
```

**Case 5**

```
Input:    s = "abcdeaaa"
Input:    p = "***a"
Expected: true
```

**Case 6**

```
Input:    s = "ceebbccac"
Input:    p = "c*a"
Expected: false
```

**Case 7**

```
Input:    s = "abdc"
Input:    p = "a**b*c"
Expected: true
```
