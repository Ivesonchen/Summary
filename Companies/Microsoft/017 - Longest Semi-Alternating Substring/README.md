# Longest Semi-Alternating Substring

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6854c50ec201117d348a25d4/practice?questionId=6854ca09c201117d348a25d5 |

## Problem

You are given a string `s` containing different characters. Your task is to find the length of the longest **semi-alternating substring**.

A string is considered semi-alternating if it does not contain three consecutive identical characters. For example, `"aabba"` is semi-alternating, but `"aaabb"` is not because of the `"aaa"` sequence.

**Constraints:**
*   0 <= `s.length` <= `$$10^5$$`

**Example 1:**
> **Input:** s = "aaabaaabaaab"
> **Output:** 5
> **Explanation:** The longest semi-alternating substring is "aabaa". Although the string contains other valid substrings, "aabaa" is the longest with a length of 5.

**Example 2:**
> **Input:** s = "aabbaabbaa"
> **Output:** 10
> **Explanation:**

**Example 3:**
> **Input:** s = "aaa"
> **Output:** 2
> **Explanation:**

## Signature

```java
public int longestSemiAlternatingSubstring(String s)
```

## Test cases

**Case 1**

```
Input:    s = "aaabaaabaaab"
Expected: 5
```

**Case 2**

```
Input:    s = "aabbaabbaa"
Expected: 10
```

**Case 3**

```
Input:    s = "aaa"
Expected: 2
```

**Case 4**

```
Input:    s = "aabbaabbaabbaa"
Expected: 14
```

**Case 5**

```
Input:    s = "bbbaaabbaaa"
Expected: 6
```

**Case 6**

```
Input:    s = "aabcccbaaa"
Expected: 5
```

**Case 7**

```
Input:    s = "xxxxyyyzzz"
Expected: 4
```

**Case 8**

```
Input:    s = "mnnooopppqqqrr"
Expected: 5
```

**Case 9**

```
Input:    s = "qwertyyyuuiop"
Expected: 7
```
