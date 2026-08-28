# Sentence Variations with Anagram

| Field | Value |
| --- | --- |
| Company | Squarepoint |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/squarepoint/coding-questions/699b517e6e73e4abccc9a847/practice?questionId=699bb05f6e73e4abccc9a9e4 |

## Problem

*(This question is a variation of the LeetCode question [49. Group Anagrams
](https://leetcode.com/problems/group-anagrams/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given:

- A list of words `wordSet` of size `n`, where each element in `wordSet` is unique.
- A list of sentences `sentences` of size `m`, where each sentence is a string of space-separated words, and every word consists of only lowercase English letters.

Two words are considered **anagrams** if they contain exactly the same characters with the same frequencies, possibly in a different order.  For every sentence, you are allowed to substitute any word with any of its anagrams that are present in `wordSet`.  

If a word in the sentence has no anagrams in `wordSet` (including itself), then no valid sentence can be formed, and the count for that sentence is `0`.

Your task is to return an array `result` of size `m`, where `result[i]` equals the number of distinct sentences that can be formed from `sentences[i]`. 

**Constraints:** 
- 0 ≤ `wordSet.length` ≤ `$$10^4$$`
- 1 ≤ `sentences.length` ≤ `$$10^3$$`
- 1 ≤ `wordSet[i].length` ≤ 20
- All words in this question are lowercase letters only

**Example 1:**
> **Input:** wordSet = ["listen", "silent", "it", "is"], sentences = ["listen it is silent"]
> **Output:** [4]
> **Explanation:** The 4 possible sentences are:
> - "listen it is listen"
> - "listen it is silent"
> - "silent it is listen"
> - "silent it is silent"

**Example 2:**
> **Input:** wordSet = ["ab", "ba", "cd"], sentences = ["ab ef"]
> **Output:** [0]

**Example 3:**
> **Input:** wordSet = ["ab", "ba", "abc", "bca", "cab", "de", "ed"], sentences = ["ab abc de abc", "ba cab ed ab", "cab ed ab ba", "abc abc abc", "ab de", "abc ba de", "xy ab"]
> **Output:** [36, 24, 24, 27, 4, 12, 0]

## Signature

```java
public List<Integer> countSentences(List<String> wordSet, List<String> sentences)
```

## Test cases

**Case 1**

```
Input:    wordSet = ["listen", "silent", "it", "is"]
Input:    sentences = ["listen it is silent"]
Expected: [4]
```

**Case 2**

```
Input:    wordSet = ["ab", "ba", "cd"]
Input:    sentences = ["ab ef"]
Expected: [0]
```

**Case 3**

```
Input:    wordSet = ["ab", "ba", "abc", "bca", "cab", "de", "ed"]
Input:    sentences = ["ab abc de abc", "ba cab ed ab", "cab ed ab ba", "abc abc abc", "ab de", "abc ba de", "xy ab"]
Expected: [36, 24, 24, 27, 4, 12, 0]
```

**Case 4**

```
Input:    wordSet = ["ab", "ba"]
Input:    sentences = ["ab ab"]
Expected: [4]
```

**Case 5**

```
Input:    wordSet = ["a", "b"]
Input:    sentences = ["a   b", "   a", "b   "]
Expected: [1, 1, 1]
```

**Case 6**

```
Input:    wordSet = []
Input:    sentences = ["a b c"]
Expected: [0]
```
