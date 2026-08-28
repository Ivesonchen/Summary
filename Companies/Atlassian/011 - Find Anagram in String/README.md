# Find Anagram in String

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | EASY |
| Topics | HASH_TABLE, SLIDING_WINDOW |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68c87196df5a6365aa774b14/practice?questionId=68c8719bdf5a6365aa774b15 |

## Problem

*(This question is a variation of the LeetCode question [438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a list of distinct lowercase words called `words`, and a lowercase string `s`.

Return the first word in `words` (in their original order) such that any anagram of that word appears as a **substring** of `s`. If no such word exists, return an empty string.

A **substring** is a sequence of consecutive characters from `s`. Two strings are **anagrams** if one can be rearranged to form the other.

**Constraints:**

* `$$1$$` ≤ `words.length` ≤ `$$10^4$$`
* `$$1$$` ≤ `s.length` ≤ `$$10^5$$`
* All `words[i]` consist of lowercase English letters.
* All `words[i]` are distinct.

**Example 1:**

> **Input:** words = \["cat", "baby", "bird", "fruit"], s = "tacjbcebef"
> **Output:** "cat"
> **Explanation:** The substring "tac"  is an anagram of "cat". It appears at the beginning of `s`, and "cat" is the first word in words for which any anagram appears as a substring of `s`.

**Example 2:**

> **Input:** words = \["cat", "baby", "bird", "fruit"], s = "bacdrigb"
> **Output:** ""

**Example 3:** 

> **Input:** words = \["abcd", "efgh", "ijkl"], s = "mnopqrstuvwxdbca"
> **Output:** "abcd"

## Signature

```java
public String findAnagram(String[] words, String s)
```

## Test cases

**Case 1**

```
Input:    words = ["cat", "baby", "bird", "fruit"]
Input:    s = "tacjbcebef"
Expected: "cat"
```

**Case 2**

```
Input:    words = ["cat", "baby", "bird", "fruit"]
Input:    s = "bacdrigb"
Expected: ""
```

**Case 3**

```
Input:    words = ["abcd", "efgh", "ijkl"]
Input:    s = "mnopqrstuvwxdbca"
Expected: "abcd"
```

**Case 4**

```
Input:    words = ["abc", "def"]
Input:    s = "ghijk"
Expected: ""
```

**Case 5**

```
Input:    words = ["abc", "cab", "bca"]
Input:    s = "xybacdef"
Expected: "abc"
```

**Case 6**

```
Input:    words = []
Input:    s = "abcdef"
Expected: ""
```

**Case 7**

```
Input:    words = ["abcdef"]
Input:    s = "abc"
Expected: ""
```

**Case 8**

```
Input:    words = ["a", "b", "c"]
Input:    s = "xyzc"
Expected: "c"
```
