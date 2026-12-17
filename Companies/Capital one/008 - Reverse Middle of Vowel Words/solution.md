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

## 推荐算法

**只反转首尾均为元音的单词内部**

判断元音时忽略大小写，但拼接结果时必须使用原始首尾字符。长度只有 1 或 2 的词没有中间部分，直接保留。每个单词单独处理，结果下标与原下标相同。

单词数 n，总字符数 S，最长词长 L。最坏时间 O(n + S)，单词处理的临时空间 O(L)，含输出的空间 O(n + S)。

## 伪代码

```text
为每个输入单词保留一个对应的输出位置
逐词取出首尾字母的小写形式用于判断
    若长度不超过 2，或任一端不是元音，就在原位置保留该词
    否则取出不含首尾的部分，将它反转
        把原首字母、反转后的中间部分和原尾字母拼成新词
返回与原单词顺序一致的数组
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String[] reverseMiddleOfVowelWords(String[] text) {
        String[] result = new String[text.length];
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));

        for (int i = 0; i < text.length; i++) {
            String word = text[i];
            char first = Character.toLowerCase(word.charAt(0));
            char last = Character.toLowerCase(word.charAt(word.length() - 1));

            if (vowels.contains(first) && vowels.contains(last) && word.length() > 2) {
                String middle = word.substring(1, word.length() - 1);
                StringBuilder reversed = new StringBuilder(middle).reverse();
                result[i] = word.charAt(0) + reversed.toString() + word.charAt(word.length() - 1);
            } else {
                result[i] = word;
            }
        }

        return result;

    }
}
```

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
