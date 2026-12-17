# Find Pattern Matching Words

| Field | Value |
| --- | --- |
| Company | Ebay |
| Difficulty | MEDIUM |
| Topics | STRING, DYNAMIC_PROGRAMMING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/ebay/coding-questions/6a1f3c9a8b879849ebc10ffa/practice?questionId=6a1f3ca28b879849ebc10ffb |

## Problem

*(This question is a variation of the LeetCode question [44. Wildcard Matching](https://leetcode.com/problems/wildcard-matching/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a list of **distinct** words `wordDict` and a `pattern` string, return all words in `wordDict` that match the pattern. A pattern is matched from left to right using three rules:

- A lowercase letter matches only the identical letter in the word.
- `'?'` matches **exactly one** character.
- `'.'` matches **one or more** consecutive characters. It must consume at least one character.

A word matches only if the entire word and the entire pattern are consumed simultaneously. Return the matching words in **any order**. If no word matches, return an empty list.

**Constraints:**
- 1 ≤ `wordDict.size()` ≤ 10<sup>4</sup>
- 1 ≤ `pattern.length()` ≤ 100
- 1 ≤ `wordDict.get(i).length()` ≤ 100
- All characters in `wordDict.get(i)` are lowercase English letters.
- `pattern` consists of lowercase English letters, `'?'`, and `'.'` only.

**Example 1:**
> **Input:** wordDict = ["get", "got", "gut", "goat", "great", "grant", "at"], pattern = "g?t"
> **Output:** ["get", "got", "gut"]
> **Explanation:** '?' matches exactly one character. Only 3-character words starting with "g" and ending with "t" qualify: "get", "got", "gut". "goat" has two middle characters and does not fit. "at" does not start with "g".

**Example 2:**
> **Input:** wordDict = ["get", "got", "gut", "goat", "great", "grant", "at"], pattern = "g.t"
> **Output:** ["get", "goat", "got", "grant", "great", "gut"]

**Example 3:**
> **Input:** wordDict = ["hello", "world", "help", "held"], pattern = "hello"
> **Output:** ["hello"]

## 推荐算法

**用前缀动态规划区分恰好一个字符与至少一个字符**

表中第 i 行第 j 列表示前 i 个模式符能否完整匹配单词的前 j 个字符。问号只能新匹配一个字符。句点可以刚开始匹配，也可以在已匹配过一个字符后继续延长，不能一个都不取。

设模式长 p，所有单词总长 L，最长单词长 w。时间 O(pL)，逐词复用计算空间的上界为 O(pw)，另需存放命中单词的引用。

## 伪代码

```text
逐个检查字典里的单词，新建布尔表，仅空模式与空单词匹配
    按模式前缀从短到长填表，非空模式对空单词均为假
    依次考虑单词每个非空前缀
        普通字母要求当前字符相同且左上格为真
        问号直接取左上格，表示双方各用掉一个字符
        句点取左上格或左格，分别表示第一次匹配或再多匹配一个
    仅当右下角为真时把完整单词加入结果
返回所有匹配的单词
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> findPatternMatchingWords(List<String> wordDict, String pattern) {
        List<String> result = new ArrayList<>();
        for (String word : wordDict) {
            if (matches(pattern, word)) {
                result.add(word);
            }
        }
        return result;
    }

    private boolean matches(String pattern, String word) {
        int p = pattern.length();
        int w = word.length();
        // dp[i][j] = true if pattern matches the word
        boolean[][] dp = new boolean[p + 1][w + 1];
        dp[0][0] = true;

        for (int i = 1; i <= p; i = i + 1) {
            char pc = pattern.charAt(i - 1);
            for (int j = 0; j <= w; j = j + 1) {
                if (pc == '.') {
                    dp[i][j] = j > 0 && (dp[i - 1][j - 1] || dp[i][j - 1]);
                } else if (pc == '?') {
                    dp[i][j] = j > 0 && dp[i - 1][j - 1];
                } else {
                    dp[i][j] = j > 0 && dp[i - 1][j - 1] && pc == word.charAt(j - 1);
                }
            }
        }

        return dp[p][w];
    }
}
```

## Signature

```java
public List<String> findPatternMatchingWords(List<String> wordDict, String pattern)
```

## Test cases

**Case 1**

```
Input:    wordDict = ["get", "got", "gut", "goat", "great", "grant", "at"]
Input:    pattern = "g?t"
Expected: ["get", "got", "gut"]
```

**Case 2**

```
Input:    wordDict = ["get", "got", "gut", "goat", "great", "grant", "at"]
Input:    pattern = "g.t"
Expected: ["get", "goat", "got", "grant", "great", "gut"]
```

**Case 3**

```
Input:    wordDict = ["hello", "world", "help", "held"]
Input:    pattern = "hello"
Expected: ["hello"]
```

**Case 4**

```
Input:    wordDict = ["coat", "cat", "cart", "chat", "ct", "catastrophe"]
Input:    pattern = "c?.t"
Expected: ["cart", "chat", "coat"]
```

**Case 5**

```
Input:    wordDict = ["cat", "dog", "fish"]
Input:    pattern = "xyz"
Expected: []
```

**Case 6**

```
Input:    wordDict = ["a", "b", "c"]
Input:    pattern = "?"
Expected: ["a", "b", "c"]
```

**Case 7**

```
Input:    wordDict = ["ab", "acb", "accb", "acccb", "axyzb"]
Input:    pattern = "a..b"
Expected: ["accb", "acccb", "axyzb"]
```

**Case 8**

```
Input:    wordDict = ["ab", "acb", "accb", "acccb", "aeb"]
Input:    pattern = "a.b"
Expected: ["acb", "accb", "acccb", "aeb"]
```
