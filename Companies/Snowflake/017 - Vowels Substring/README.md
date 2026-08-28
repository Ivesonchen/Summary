# Vowels Substring

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/67fc75a3216af53465a7221b/practice?questionId=67fdb0ced2adf72ba62b0eda |

## Problem

Given a string `s` consisting of lowercase English letters, count how many of its **contiguous** substrings are made up entirely of vowels and contain every vowel ('a', 'e', 'i', 'o', 'u') at least once. In other words, every valid substring must include each of the five vowels one or more times. Note that substrings are allowed to repeat, and different occurrences are counted separately.

**Constraints:**
- 1 ≤ `s.length` ≤ 10⁵  
- Each character in s is within the ASCII range 'a'-'z'.

**Example 1:**
> **Input:** s = "aeiouxaeaeiouu"
> **Output:** 7
> **Explanation:** There are in total 6 unique substrings "aeiou", "aeiouu", "eaeiou", "aeaeiou", "eaeiouu" and "aeaeiouu", where "aeiou" appears twice. So the final output is 7.

**Example 2:**
> **Input:** s = "aeiouxa"
> **Output:** 1

**Example 3:**
> **Input:** s = "bcdfg"
> **Output:** 0

## Signature

```java
public int vowelSubstring(String s)
```

## Test cases

**Case 1**

```
Input:    s = "aeiouxaeaeiouu"
Expected: 7
```

**Case 2**

```
Input:    s = "aeiouxa"
Expected: 1
```

**Case 3**

```
Input:    s = "bcdfg"
Expected: 0
```

**Case 4**

```
Input:    s = "iouaeiouxaeioaazeioouaei"
Expected: 17
```

**Case 5**

```
Input:    s = "uoieaxuoieaxoieua"
Expected: 3
```
