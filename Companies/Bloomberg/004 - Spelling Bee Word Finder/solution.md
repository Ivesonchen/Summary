# Spelling Bee Word Finder

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | EASY |
| Topics | STRING, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68dc0a3c9736cfa4e90623e7/practice?questionId=68dc5d69dd5418be11109b00 |

## Problem

You are tasked with creating a "Spelling Bee" word finder. You are given a `requiredLetter`, a list of `optionalLetters`, and a `dictionary` of words. Your goal is to find all the words from the `dictionary` that meet a specific set of rules.

A word is considered valid if it satisfies all of the following conditions:
1.  It must have a length of **at least** 4 characters.
2.  It must contain the `requiredLetter` **at least once**.
3.  Every character in the word must be either the `requiredLetter` or one of the `optionalLetters`. No other characters are permitted.

You should return a list of all the valid words, in any order.

**Constraints:**
- 1 ≤ `dictionary.length` ≤ `$$10^5$$`
- 4 ≤ `dictionary[i].length` ≤ 100
- `requiredLetter` is a single uppercase English letter.
- `optionalLetters` contains distinct uppercase English letters.

**Example 1:**
> **Input:** requiredLetter = "O", optionalLetters = ["G","L","E","P","T","N"], dictionary = ["ENCODE", "NONCE", "DONE", "NODE", "POLE", "TONE", "TOLL", "GONE", "TROPE", "TON", "TONER", "PLOT", "PNG", "OPEN"]
> **Output:** ["GONE", "OPEN", "PLOT", "POLE", "TONE", "TOLL"]
> **Explanation:**
> - "PLOT" is a valid word because it is long enough, contains "O", and all its letters are in the allowed set {"O", "G", "L", "E", "P", "T", "N"}.
> - "ENCODE" is invalid because it contains "C" and "D", which are not in the allowed set.
> - "TON" is invalid because it is shorter than 4 characters.
> - "TONER" is invalid because it contains "R", which is not in the allowed set.

**Example 2:**
> **Input:** requiredLetter = "A", optionalLetters = ["B", "C", "D", "E"], dictionary = ["ACE", "BADE", "CAB", "DEED", "FACE"]
> **Output:** ["BADE"]

**Example 3:**
> **Input:** requiredLetter = "S", optionalLetters = ["T", "A", "R", "E"], dictionary = ["STARE", "STARS", "TEARS", "RARE", "STRESS", "TESTS", "SEAT", "TARTS", "STREET"]
> **Output:** ["STARE", "STARS", "TEARS", "STRESS", "TESTS", "SEAT", "TARTS", "STREET"]

## 推荐算法

**先检查必选字母，再做字母集合包含判断**

一个允许的字母可以用很多次，次数不受限制。把单词中不同的字母收成集合，就能判断是否有非法字母。只做包含判断还不够，因为仅用可选字母拼出的词也会通过，所以要单独检查必选字母。

字典总字符数 N，最长词长 L，合格词数 r。时间 O(N + 26)，辅助空间 O(26 + L)，结果列表另占 O(r)。

## 伪代码

```text
把可选字母和必选字母合成允许集合
依次检查字典中的单词
    不满 4 个字符或没出现必选字母就跳过
    收集当前词中不同的字母
    若允许集合包含其中每一个字母，就把原词加入结果
返回全部合格单词
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> findWords(String requiredLetter, List<String> optionalLetters, List<String> dictionary) {
        Set<String> allowedLetters = new HashSet<>(optionalLetters);
        allowedLetters.add(requiredLetter);

        List<String> validWords = new ArrayList<>();
        for (String word : dictionary) {
            if (word.length() < 4) {
                continue;
            }

            if (!word.contains(requiredLetter)) {
                continue;
            }

            Set<String> wordLetters = new HashSet<>();
            for (char c : word.toCharArray()) {
                wordLetters.add(String.valueOf(c));
            }
            if (allowedLetters.containsAll(wordLetters)) {
                validWords.add(word);
            }
        }

        return validWords;
    }
}
```

## Signature

```java
public List<String> findWords(String requiredLetter, List<String> optionalLetters, List<String> dictionary)
```

## Test cases

**Case 1**

```
Input:    requiredLetter = "O"
Input:    optionalLetters = ["G", "L", "E", "P", "T", "N"]
Input:    dictionary = ["ENCODE", "NONCE", "DONE", "NODE", "POLE", "TONE", "TOLL", "GONE", "TROPE", "TON", "TONER", "PLOT", "PNG", "OPEN"]
Expected: ["GONE", "OPEN", "PLOT", "POLE", "TONE", "TOLL"]
```

**Case 2**

```
Input:    requiredLetter = "A"
Input:    optionalLetters = ["B", "C", "D", "E"]
Input:    dictionary = ["ACE", "BADE", "CAB", "DEED", "FACE"]
Expected: ["BADE"]
```

**Case 3**

```
Input:    requiredLetter = "S"
Input:    optionalLetters = ["T", "A", "R", "E"]
Input:    dictionary = ["STARE", "STARS", "TEARS", "RARE", "STRESS", "TESTS", "SEAT", "TARTS", "STREET"]
Expected: ["SEAT", "STARE", "STARS", "STREET", "STRESS", "TARTS", "TEARS", "TESTS"]
```

**Case 4**

```
Input:    requiredLetter = "L"
Input:    optionalLetters = ["A", "B", "O"]
Input:    dictionary = ["BALL", "LABEL", "ABOLL", "LOLL", "BOLL"]
Expected: ["ABOLL", "BALL", "BOLL", "LOLL"]
```

**Case 5**

```
Input:    requiredLetter = "X"
Input:    optionalLetters = ["Y", "Z"]
Input:    dictionary = []
Expected: []
```

**Case 6**

```
Input:    requiredLetter = "P"
Input:    optionalLetters = ["Q", "R"]
Input:    dictionary = ["QUIP", "POOR", "RAPP", "QUIET"]
Expected: []
```

**Case 7**

```
Input:    requiredLetter = "Z"
Input:    optionalLetters = ["A", "B"]
Input:    dictionary = ["ZZZZ", "ZAZA", "ZZZ", "ABBA"]
Expected: ["ZAZA", "ZZZZ"]
```
