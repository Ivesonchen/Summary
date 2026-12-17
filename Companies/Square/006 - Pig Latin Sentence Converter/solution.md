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

## 推荐算法

**先拆下词尾标点，按首字母改写词干，再恢复大小写和标点**

后缀要放在词干和标点之间，撇号却是词的一部分，不能一并剥掉。先记住原词是否以大写开头，再统一用小写改写。辅音移到末尾后，恢复大写的是新词的首字母，而不是被移走的字母。

设输入长度为 n。分词、转换、拼接共用时间 O(n)，单词数组和结果缓冲区共占 O(n) 空间。

## 伪代码

```text
若句子为空就原样返回，否则按空格从左到右处理单词
    从末尾取下连续的标点并保存原顺序，撇号留在词内，没有词干则原样保留
    记下首字母是否大写，把词干转成小写
    若以 a、e、i、o、u 之一开头，直接在末尾加 way
    否则把第一个字符移到词干末尾，再加 ay
    原来首字母大写时，将新词的首字母转为大写，最后接回标点
用一个空格连接所有处理后的词，返回整句
```

## Solution

```java
public class Solution {
    public String convertToPigLatin(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return sentence;
        }

        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(" ");
            }
            result.append(convertWord(words[i]));
        }

        return result.toString();
    }

    private String convertWord(String word) {
        if (word.isEmpty()) {
            return word;
        }

        // Separate trailing punctuation
        String punctuation = "";
        int lastLetterIndex = word.length() - 1;
        while (lastLetterIndex >= 0 && !Character.isLetter(word.charAt(lastLetterIndex))
                && word.charAt(lastLetterIndex) != '\'') {
            lastLetterIndex--;
        }

        if (lastLetterIndex < 0) {
            return word;
        }

        if (lastLetterIndex < word.length() - 1) {
            punctuation = word.substring(lastLetterIndex + 1);
            word = word.substring(0, lastLetterIndex + 1);
        }

        // Check if first letter is uppercase
        boolean isCapitalized = Character.isUpperCase(word.charAt(0));

        String lowerWord = word.toLowerCase();

        // Check if starts with vowel
        char firstChar = lowerWord.charAt(0);
        boolean startsWithVowel = (firstChar == 'a' || firstChar == 'e' || firstChar == 'i' || firstChar == 'o'
                || firstChar == 'u');

        String transformed;
        if (startsWithVowel) {
            transformed = lowerWord + "way";
        } else {
            // Move first consonant to end and append "ay"
            transformed = lowerWord.substring(1) + lowerWord.charAt(0) + "ay";
        }

        // Apply capitalization to first letter only
        if (isCapitalized) {
            transformed = Character.toUpperCase(transformed.charAt(0)) + transformed.substring(1);
        }

        return transformed + punctuation;
    }
}
```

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
