# Word Pattern Match

| Field | Value |
| --- | --- |
| Company | Meta |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/meta/coding-questions/67e45b2050b60b77022f382d/practice?questionId=67e45b2850b60b77022f382e |

## Problem

*(This question is a variation of the LeetCode question [290. Word Pattern](https://leetcode.com/problems/word-pattern/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a pattern string and a list of words, for each word, determine whether it follows the given pattern or not. 

A word matches the pattern if there exists a **one-to-one** mapping between each character in the pattern and a character in the word. In other words, every occurrence of a character in the pattern must map to the same character in the word, and no two different characters in the pattern can map to the same character in the word. Additionally, each character in the word can be mapped to only one character from the pattern.

For example, given pattern `"wzzw"`, the words `"ewwe"`, `"dlld"`, and `"poop"` match the pattern because:

*   For `"ewwe"`, we can map `'w' -> 'e'` and `'z' -> 'w'`.
*   For `"dlld"`, we can map `'w' -> 'd'` and `'z' -> 'l'`.
*   For `"poop"`, we can map `'w' -> 'p'` and `'z' -> 'o'`.

**Constraints:**
- The pattern string consists of lowercase English letters.
- Each word in the word list consists of lowercase English letters.

**Example 1:**
> **Input:** pattern = "wzzw", words = ["ewwe", "dlld", "poop", "wdde", "wzz"]
**Output:** [true, true, true, false, false]
**Explanation:** 
> - The strings "ewwe", "dlld", and "poop" match the pattern "wzzw" because there is a one-to-one mapping between them. 
> - String "wdde" does not match "wzzw" due to the absence of a consistent one-to-one mapping. 
> - String "wzz" cannot be a match because the character 'w' in the pattern appears twice, but there is only one mapping character available in the string.

**Example 2:**
> **Input:** pattern = "aabb", words = ["bbaa", "cccc", "dede", "aaab"]
**Output:** [true, false, false, false]

**Example 3:**
> **Input:** pattern = "abab", words = ["yzyz", "zzzz", "abab", "baba"]
**Output:** [true, false, true, true]

## Signature

```java
public List<Boolean> patternMatch(String pattern, List<String> word)
```

## Test cases

**Case 1**

```
Input:    pattern = "wzzw"
Input:    word = ["ewwe", "dlld", "poop", "wdde", "wzz"]
Expected: [true, true, true, false, false]
```

**Case 2**

```
Input:    pattern = "aabb"
Input:    word = ["bbaa", "cccc", "dede", "aaab"]
Expected: [true, false, false, false]
```

**Case 3**

```
Input:    pattern = "abab"
Input:    word = ["yzyz", "zzzz", "abab", "baba"]
Expected: [true, false, true, true]
```

**Case 4**

```
Input:    pattern = "abc"
Input:    word = ["dog", "cat", "egg", "x", "abcd"]
Expected: [true, true, false, false, false]
```
