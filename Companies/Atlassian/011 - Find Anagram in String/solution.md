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

## 推荐算法

**按词表顺序逐词检查定长滑动窗口**

题目要的是词表中最靠前的匹配词，不是文本中最早出现的片段。固定一个词后，只需比较等长窗口里的 26 个字母频次。右移时只有移出和移入的字符改变计数，不必枚举排列。

文本长 n，词数 q，参与匹配的最长单词长 L。最坏时间 O(qn × 26)，两张频次表和单词字符副本占辅助空间 O(26 + L)。

## 伪代码

```text
按给定顺序取出每个单词，长度超过文本就跳过
    统计单词的字母频次，再统计文本开头同样长的窗口
    两张表相同就返回当前单词
    把窗口逐格向右移动
        新进入的字母加 1，离开的字母减 1
        频次相同就返回当前单词
所有词都没有匹配窗口时，返回空字符串
```

## Solution

```java
import java.util.*;
import java.math.*;

public class Solution {

    public String findAnagram(String[] words, String s) {
        for (String word : words) {
            if (hasAnagramSubstring(word, s)) {
                return word;
            }
        }
        return "";
    }

    private boolean hasAnagramSubstring(String word, String s) {
        int wordLen = word.length();
        if (wordLen > s.length()) {
            return false;
        }

        // Get frequency array for the word
        int[] wordFreq = new int[26];
        for (char c : word.toCharArray()) {
            wordFreq[c - 'a']++;
        }

        int[] windowFreq = new int[26];

        for (int i = 0; i < wordLen; i++) {
            windowFreq[s.charAt(i) - 'a']++;
        }

        // Check if first window is an anagram
        if (Arrays.equals(wordFreq, windowFreq)) {
            return true;
        }

        // Slide the window through the rest of string
        for (int i = wordLen; i < s.length(); i++) {
            windowFreq[s.charAt(i) - 'a']++;

            windowFreq[s.charAt(i - wordLen) - 'a']--;

            if (Arrays.equals(wordFreq, windowFreq)) {
                return true;
            }
        }

        return false;
    }
}
```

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
