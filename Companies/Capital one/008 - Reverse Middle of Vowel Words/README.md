# Reverse Middle of Vowel Words

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | EASY |
| Topics | TWO_POINTER |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a32b2b6e73e4abccc9bf12/practice?questionId=69a32b466e73e4abccc9bf13 |

## Problem

You are developing a text-analyzing tool to enhance the readability and engagement of documents by making subtle adjustments to specific words.

Given an array of strings `text` where each string represents a word in a document, identify all words that **start and end with a vowel** (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`, case-insensitive). For each identified word, **reverse** the substring between the first and last character, keeping the first and last character **unchanged**. Leave all other words unchanged and in their original positions. Return the modified array of strings.

Vowels are considered case-insensitively: both uppercase and lowercase vowels qualify. A word of length `1` or `2` that starts and ends with a vowel has no middle characters to reverse.

**Constraints:**
- 0 ≤ `text.length` ≤ 1000
- 1 ≤ `text[i].length` ≤ 50
- Each `text[i]` consists of English letters only (`'a'`-`'z'`, `'A'`-`'Z'`)

**Example 1:**
> **Input:** text = ["apple", "banana", "OranGe"]
> **Output:** ["alppe", "banana", "OGnare"]
> **Explanation:** 
> - The word "apple" starts with 'a' and ends with 'e', both vowels. 
> - The middle portion "ppl" is reversed to "lpp", producing "alppe". 
> - The word "banana" does not start with a vowel, so it stays unchanged. The word "OranGe" starts with 'O' and ends with 'e', both vowels. 
> - The middle portion "ranG" is reversed to "Gnar", producing "OGnare".
> 

**Example 2:**
> **Input:** text = ["AE", "CodeSignal"]
> **Output:** ["AE", "CodeSignal"]

**Example 3:**
> **Input:** text = ["hello", "olive", "world"]
> **Output:** ["hello", "ovile", "world"]

## Signature

```java
public String[] reverseMiddleOfVowelWords(String[] text)
```

## Test cases

**Case 1**

```
Input:    text = ["apple", "banana", "OranGe"]
Expected: ["alppe", "banana", "OGnare"]
```

**Case 2**

```
Input:    text = ["AE", "CodeSignal"]
Expected: ["AE", "CodeSignal"]
```

**Case 3**

```
Input:    text = ["hello", "olive", "world"]
Expected: ["hello", "ovile", "world"]
```

**Case 4**

```
Input:    text = ["Ape", "Eagle", "Ice", "Orange", "Umbrella"]
Expected: ["Ape", "Elgae", "Ice", "Ognare", "Ullerbma"]
```

**Case 5**

```
Input:    text = ["abcde", "UVWXE", "oia"]
Expected: ["adcbe", "UXWVE", "oia"]
```

**Case 6**

```
Input:    text = []
Expected: []
```

**Case 7**

```
Input:    text = ["a", "b", "E", "z"]
Expected: ["a", "b", "E", "z"]
```
