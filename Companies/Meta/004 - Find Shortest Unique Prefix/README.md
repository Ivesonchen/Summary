# Find Shortest Unique Prefix

| Field | Value |
| --- | --- |
| Company | Meta |
| Difficulty | MEDIUM |
| Topics | TRIE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/meta/coding-questions/67e4aa9a50b60b77022f3849/practice?questionId=67e4ab3b50b60b77022f384a |

## Problem

Given a list of words, find the shortest unique prefix for each word such that the prefix uniquely identifies it among all words. The shortest unique prefix is the **minimum** starting substring that differentiates the word from the rest. Return the result list in the same order as the input.

**Constraints**
- 1 ≤ `words.length` ≤ 10⁵  
- 1 ≤ `words[i].length` ≤ 100  
-  Each word consists only of lowercase English letters ('a' - 'z').  
-  No word in the list is a prefix of another, ensuring each word can have a unique prefix.

**Example 1:**
> **Input:** words = ["zebra", "dog", "duck", "dove"]
> **Output:** ["z", "dog", "du", "dov"]
> **Explanation:** For "zebra", since no other word starts with 'z', the unique prefix is "z". For "dog", the letter "d" is common with "duck" and "dove", so the prefix is extended to "dog". Similarly, "duck" requires "du" and "dove" needs "dov" to be uniquely identified.

**Example 2:**
> **Input:** words = ["codetest", "code", "coder", "coding"]
> **Output:** ["codet", "code", "coder", "codi"]

**Example 3:**
> **Input:** words = ["a", "ab", "aab", "abc", "aabc", "def"]
> **Output:** ["a", "ab", "aab", "abc", "aabc", "d"]

## Signature

```java
public List<String> findShortestUniquePrefix(List<String> words)
```

## Test cases

**Case 1**

```
Input:    words = ["zebra", "dog", "duck", "dove"]
Expected: ["z", "dog", "du", "dov"]
```

**Case 2**

```
Input:    words = ["codetest", "code", "coder", "coding"]
Expected: ["codet", "code", "coder", "codi"]
```

**Case 3**

```
Input:    words = ["a", "ab", "aab", "abc", "aabc", "def"]
Expected: ["a", "ab", "aab", "abc", "aabc", "d"]
```

**Case 4**

```
Input:    words = ["application", "apple", "appreciate", "approach", "appropriate"]
Expected: ["appli", "apple", "appre", "approa", "approp"]
```

**Case 5**

```
Input:    words = ["cat", "category", "cathedral", "caterpillar", "catch"]
Expected: ["cat", "categ", "cath", "cater", "catc"]
```

**Case 6**

```
Input:    words = ["aaaaa", "aaaab", "aaaba", "aabaa", "abaaa", "baaaa", "caaaa"]
Expected: ["aaaaa", "aaaab", "aaab", "aab", "ab", "b", "c"]
```
