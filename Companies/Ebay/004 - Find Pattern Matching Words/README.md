# Find Pattern Matching Words

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | STRING, DYNAMIC_PROGRAMMING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a1f3c9a8b879849ebc10ffa/practice?questionId=6a1f3ca28b879849ebc10ffb |

## Problem

*(This question is a variation of the LeetCode question [44. Wildcard Matching](https://leetcode.com/problems/wildcard-matching/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a list of **distinct** words `wordDict` and a `pattern` string, return all words in `wordDict` that match the pattern. A pattern is matched from left to right using three rules:

- A lowercase letter matches only the identical letter in the word.
- `'?'` matches **exactly one** character.
- `'.'` matches **one or more** consecutive characters. It must consume at least one character.

A word matches only if the entire word and the entire pattern are consumed simultaneously. Return the matching words in **any order**. If no word matches, return an empty list.

**Constraints:**
- 1 ≤ `wordDict.size()` ≤ 10<sup>4</sup>
- 1 ≤ `pattern.length()` ≤ 100
- 1 ≤ `wordDict.get(i).length()` ≤ 100
- All characters in `wordDict.get(i)` are lowercase English letters.
- `pattern` consists of lowercase English letters, `'?'`, and `'.'` only.

**Example 1:**
> **Input:** wordDict = ["get", "got", "gut", "goat", "great", "grant", "at"], pattern = "g?t"
> **Output:** ["get", "got", "gut"]
> **Explanation:** '?' matches exactly one character. Only 3-character words starting with "g" and ending with "t" qualify: "get", "got", "gut". "goat" has two middle characters and does not fit. "at" does not start with "g".

**Example 2:**
> **Input:** wordDict = ["get", "got", "gut", "goat", "great", "grant", "at"], pattern = "g.t"
> **Output:** ["get", "goat", "got", "grant", "great", "gut"]

**Example 3:**
> **Input:** wordDict = ["hello", "world", "help", "held"], pattern = "hello"
> **Output:** ["hello"]

## Signature

```java
public List<String> findPatternMatchingWords(List<String> wordDict, String pattern)
```

## Test cases

**Case 1**

```
Input:    wordDict = ["get", "got", "gut", "goat", "great", "grant", "at"]
Input:    pattern = "g?t"
Expected: ["get", "got", "gut"]
```

**Case 2**

```
Input:    wordDict = ["get", "got", "gut", "goat", "great", "grant", "at"]
Input:    pattern = "g.t"
Expected: ["get", "goat", "got", "grant", "great", "gut"]
```

**Case 3**

```
Input:    wordDict = ["hello", "world", "help", "held"]
Input:    pattern = "hello"
Expected: ["hello"]
```

**Case 4**

```
Input:    wordDict = ["coat", "cat", "cart", "chat", "ct", "catastrophe"]
Input:    pattern = "c?.t"
Expected: ["cart", "chat", "coat"]
```

**Case 5**

```
Input:    wordDict = ["cat", "dog", "fish"]
Input:    pattern = "xyz"
Expected: []
```

**Case 6**

```
Input:    wordDict = ["a", "b", "c"]
Input:    pattern = "?"
Expected: ["a", "b", "c"]
```

**Case 7**

```
Input:    wordDict = ["ab", "acb", "accb", "acccb", "axyzb"]
Input:    pattern = "a..b"
Expected: ["accb", "acccb", "axyzb"]
```

**Case 8**

```
Input:    wordDict = ["ab", "acb", "accb", "acccb", "aeb"]
Input:    pattern = "a.b"
Expected: ["acb", "accb", "acccb", "aeb"]
```
