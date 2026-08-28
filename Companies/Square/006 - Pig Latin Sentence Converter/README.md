# Pig Latin Sentence Converter

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | EASY |
| Topics | STRING, SIMULATION |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/68f2815df567e950995157d3/practice?questionId=68f283fbf567e950995157d6 |

## Problem

*(This question is a variation of the LeetCode question [824. Goat Latin](https://leetcode.com/problems/goat-latin/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are creating a "Pig Latin" translator. Given a string `sentence` consisting of words separated by single spaces, your goal is to transform each word into its Pig Latin equivalent and return the resulting sentence.

The transformation must follow these specific rules for each word:

  - If a word begins with a **vowel** (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`, case-insensitive), append `"way"` to the end of the word.
  - If a word begins with a **consonant**, move the **first letter** to the end of the word, then append `"ay"`. 
  - The original **capitalization** of the first letter must be preserved. If the original word began with an uppercase letter, the transformed word must also begin with an uppercase letter, with all subsequent letters being lowercase.
  - If a word includes **punctuation** at the end (such as `'.'`, `','`, `'!'`, `'?'`), the punctuation must be kept at the end of the transformed word.
  - Words may contain **apostrophes** (e.g., `"won't"`), which should be treated as a normal part of the word.

**Constraints:**

  - 1 ≤ `sentence.length` ≤ 10⁴
  - `sentence` contains only English letters (`'a'`-`'z'`, `'A'`-`'Z'`), spaces, apostrophes, and the specified punctuation marks at the end of words.
  - There are no leading or trailing spaces, and words are separated by a single space.

**Example 1:**

> **Input:** sentence = "hello World"
> **Output:** "ellohay Orldway"
> **Explanation:** The word "hello" begins with the consonant "h", so it becomes "ellohay". "World" begins with the consonant "W" and is capitalized, so it becomes "Orldway".

**Example 2:**

> **Input:** sentence = "hello, won't World!"
> **Output:** "ellohay, on'tway Orldway!"

**Example 3:**

> **Input:** sentence = "apple Oval! Egg"
> **Output:** "appleway Ovalway! Eggway"

## Signature

```java
public String convertToPigLatin(String sentence)
```

## Test cases

**Case 1**

```
Input:    sentence = "hello World"
Expected: "ellohay Orldway"
```

**Case 2**

```
Input:    sentence = "hello, won't World!"
Expected: "ellohay, on'tway Orldway!"
```

**Case 3**

```
Input:    sentence = "apple Oval! Egg"
Expected: "appleway Ovalway! Eggway"
```

**Case 4**

```
Input:    sentence = "The Quick brown Fox, jumps over lazy Dogs!"
Expected: "Hetay Uickqay rownbay Oxfay, umpsjay overway azylay Ogsday!"
```

**Case 5**

```
Input:    sentence = "I am a student"
Expected: "Iway amway away tudentsay"
```

**Case 6**

```
Input:    sentence = ""
Expected: ""
```

**Case 7**

```
Input:    sentence = "I won't EAT cheese 'n' crackers?"
Expected: "Iway on'tway Eatway heesecay n''ay rackerscay?"
```
