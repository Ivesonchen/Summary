# Word Pattern Match

| Field | Value |
| --- | --- |
| Company | Meta |
| Difficulty | EASY |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/meta/coding-questions/67e45b2050b60b77022f382d/practice?questionId=67e45b2850b60b77022f382e |

## Problem

*(This question is a variation of the LeetCode question [290. Word Pattern](https://leetcode.com/problems/word-pattern/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a pattern string and a list of words, for each word, determine whether it follows the given pattern or not.

A word matches the pattern if there exists a **one-to-one** mapping between each character in the pattern and a character in the word. In other words, every occurrence of a character in the pattern must map to the same character in the word, and no two different characters in the pattern can map to the same character in the word. Additionally, each character in the word can be mapped to only one character from the pattern.

For example, given pattern `"wzzw"`, the words `"ewwe"`, `"dlld"`, and `"poop"` match the pattern because:

*   For `"ewwe"`, we can map `'w' -> 'e'` and `'z' -> 'w'`.
*   For `"dlld"`, we can map `'w' -> 'd'` and `'z' -> 'l'`.
*   For `"poop"`, we can map `'w' -> 'p'` and `'z' -> 'o'`.

**Constraints:**
- The pattern string consists of lowercase English letters.
- Each word in the word list consists of lowercase English letters.

**Example 1:**
> **Input:** pattern = "wzzw", words = ["ewwe", "dlld", "poop", "wdde", "wzz"]
**Output:** [true, true, true, false, false]
**Explanation:**
> - The strings "ewwe", "dlld", and "poop" match the pattern "wzzw" because there is a one-to-one mapping between them.
> - String "wdde" does not match "wzzw" due to the absence of a consistent one-to-one mapping.
> - String "wzz" cannot be a match because the character 'w' in the pattern appears twice, but there is only one mapping character available in the string.

**Example 2:**
> **Input:** pattern = "aabb", words = ["bbaa", "cccc", "dede", "aaab"]
**Output:** [true, false, false, false]

**Example 3:**
> **Input:** pattern = "abab", words = ["yzyz", "zzzz", "abab", "baba"]
**Output:** [true, false, true, true]

## 推荐算法

**正反两张映射表检查字符是否一一对应**

正向映射保证同一个模式字母不会变成两个字母，反向映射保证不同模式字母不会挤到同一个字母上。只做正向检查会把模式 ab 和单词 xx 误判为匹配。每个词都要重新建立对应关系。

有 n 个词，总长 L。每个等长词至多扫描一次，时间 O(n + L)，固定小写字母表下工作空间 O(1)，结果空间 O(n)。

## 伪代码

```text
按输入顺序逐词检查，长度与模式不同就记为假并换下一个词
为当前词准备空的模式到单词、单词到模式两张映射表
    逐位读取模式字母 p 和单词字母 w
    若 p 已对应其他字母，或 w 已被其他模式字母占用，判为假并停止检查当前词
    否则登记 p 和 w 的双向对应关系，继续检查下一位
全部位置都没有冲突就记为真，最后按原序返回布尔列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Boolean> patternMatch(String pattern, List<String> words) {
        List<Boolean> result = new ArrayList<>();
        for (String word : words) {
            result.add(isMatch(pattern, word));
        }
        return result;
    }

    private boolean isMatch(String pattern, String word) {
        if (pattern.length() != word.length()) {
            return false;
        }

        Map<Character, Character> pToW = new HashMap<>();
        Map<Character, Character> wToP = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char pChar = pattern.charAt(i);
            char wChar = word.charAt(i);

            // Check existing mapping from pattern to word
            if (pToW.containsKey(pChar)) {
                if (pToW.get(pChar) != wChar) {
                    return false;
                }
            } else {
                pToW.put(pChar, wChar);
            }

            // Check existing mapping from word to pattern
            if (wToP.containsKey(wChar)) {
                if (wToP.get(wChar) != pChar) {
                    return false;
                }
            } else {
                wToP.put(wChar, pChar);
            }
        }

        return true;
    }
}
```

## Signature

```java
public List<Boolean> patternMatch(String pattern, List<String> word)
```

## Test cases

**Case 1**

```
Input:    pattern = "wzzw"
Input:    word = ["ewwe", "dlld", "poop", "wdde", "wzz"]
Expected: [true, true, true, false, false]
```

**Case 2**

```
Input:    pattern = "aabb"
Input:    word = ["bbaa", "cccc", "dede", "aaab"]
Expected: [true, false, false, false]
```

**Case 3**

```
Input:    pattern = "abab"
Input:    word = ["yzyz", "zzzz", "abab", "baba"]
Expected: [true, false, true, true]
```

**Case 4**

```
Input:    pattern = "abc"
Input:    word = ["dog", "cat", "egg", "x", "abcd"]
Expected: [true, true, false, false, false]
```
