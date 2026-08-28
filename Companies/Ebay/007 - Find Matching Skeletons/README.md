# Find Matching Skeletons

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | EASY |
| Topics | STRING, HASH_TABLE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a1cd97b8b879849ebc0fdae/practice?questionId=6a1cd98b8b879849ebc0fdaf |

## Problem

You are given a string `word` consisting of lowercase English letters and an array of strings `skeletons`. Each skeleton has the same length as `word` and consists of **lowercase** English letters and the character `'-'`, which marks a position that may be filled according to the matching rules below.

A skeleton **matches** `word` when both of the following conditions hold:

1. At every non-dash position `i`, `skeleton[i]` must equal `word[i]`. 
2. At every dash position `i`, the character `word[i]` must appear **at least once** among the non-dash characters of the same skeleton. A single non-dash character can satisfy **multiple** dash positions; the rule only requires existence, not one-time consumption.

Return an array of strings every skeleton that matches `word`, preserving the original order of `skeletons`. If no skeleton matches, return an empty array. Duplicate skeletons in the input are each evaluated independently.

**Constraints:**
- 1 ≤ `word.length()` ≤ 100
- 1 ≤ `skeletons.length` ≤ 100

**Example 1:**
> **Input:** word = "hello", skeletons = ["he-lo", "he--o", "-ell-", "hello"]
> **Output:** ["he-lo", "hello"]
> **Explanation:** 
> - "he-lo" has one dash at position 2. Its non-dash characters are {h, e, l, o}, and word[2] = 'l' is present, so all conditions are satisfied. 
> - "he--o" has dashes at positions 2 and 3, both requiring 'l', but the non-dash characters {h, e, o} do not contain 'l'. 
> - "-ell-" needs 'h' and 'o' from its non-dash characters {e, l, l}; neither is available. 
> - "hello" has no dashes and matches word exactly.

**Example 2:**
> **Input:** word = "aaa", skeletons = ["a--", "--a", "---"]
> **Output:** ["a--", "--a"]

**Example 3:**
> **Input:** word = "abc", skeletons = ["bac", "a-c", "ab-"]
> **Output:** []

## Signature

```java
public String[] findMatchingSkeletons(String word, String[] skeletons)
```

## Test cases

**Case 1**

```
Input:    word = "hello"
Input:    skeletons = ["he-lo", "he--o", "-ell-", "hello"]
Expected: ["he-lo", "hello"]
```

**Case 2**

```
Input:    word = "aaa"
Input:    skeletons = ["a--", "--a", "---"]
Expected: ["a--", "--a"]
```

**Case 3**

```
Input:    word = "abc"
Input:    skeletons = ["bac", "a-c", "ab-"]
Expected: []
```

**Case 4**

```
Input:    word = "aaa"
Input:    skeletons = ["a--", "a--", "--a"]
Expected: ["a--", "a--", "--a"]
```

**Case 5**

```
Input:    word = "abca"
Input:    skeletons = ["abca", "a-ca", "abc-", "-bca", "zzzz"]
Expected: ["abca", "abc-", "-bca"]
```

**Case 6**

```
Input:    word = "z"
Input:    skeletons = ["z", "-"]
Expected: ["z"]
```
