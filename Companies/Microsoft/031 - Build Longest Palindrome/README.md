# Build Longest Palindrome

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | HARD |
| Topics | STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67cf327d8f73eb6319edd22f/practice?questionId=67cf33498f73eb6319edd230 |

## Problem

Given an array of strings, determine the length of the **longest possible palindrome** that can be constructed by concatenating some or all of these strings **in any order**.  

A palindrome is a sequence that reads the same forward and backward. Each string may be used **at most once** in the palindrome, and only as many times as it appears in the array.

**Constraints:**  
- 1 <= `words.length` <= `$$10^4$$ `
- 1 <= `words[i].length` <= 100  
- Each string in `words` consists of only lowercase English letters.

**Example 1:**
> **Input:** ["abc", "cba", "aaa", "aba"]
> **Output:** 9 
> **Explanation:** The longest possible palindrome is "abc" + "aba" + "cba" = "abcabacba" or "abc" + "aaa" + "cba" = "abcaaacba", which all have a length of 9.

**Example 2:**
> **Input:** ["ab", "ba", "abc", "cba", "xy", "yx"] 
> **Output:** 14

**Example 3:**
> **Input:** ["aa", "bb", "cc", "dd", "ee"] 
> **Output:** 2

## Signature

```java
public int longestPalindromeLength(String[] words)
```

## Test cases

**Case 1**

```
Input:    words = ["abc", "cba", "aaa", "aba"]
Expected: 9
```

**Case 2**

```
Input:    words = ["ab", "ba", "abc", "cba", "xy", "yx"]
Expected: 14
```

**Case 3**

```
Input:    words = ["aa", "bb", "cc", "dd", "ee"]
Expected: 2
```

**Case 4**

```
Input:    words = ["abc", "def", "ghi"]
Expected: 0
```

**Case 5**

```
Input:    words = ["a", "aa", "aaa", "aaaa"]
Expected: 10
```

**Case 6**

```
Input:    words = ["xyza", "aa", "zyx", "bb", "bba"]
Expected: 14
```

**Case 7**

```
Input:    words = ["xyza", "aa", "zyx"]
Expected: 9
```

**Case 8**

```
Input:    words = ["xyzc", "aa", "zyx"]
Expected: 7
```
