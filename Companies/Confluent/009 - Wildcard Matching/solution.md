# Wildcard Matching

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | HARD |
| Topics | TWO_POINTER, STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/67798becdcf91f8e3c1c310c/practice?questionId=67799006dcf91f8e3c1c310d |

## Problem

> From an anonymous candidate: You are more recommended to use two pointers instead of dynamic programming to solve this problem during the interview

*(This qustion is a variation of a LeetCode question [44. Wildcard Matching](https://leetcode.com/problems/wildcard-matching/description/).)*

Given an input string `s` and a pattern `p`, implement wildcard pattern matching with support for `'*'` where:

- `'*'` Matches any sequence of characters (including the empty sequence).
- The matching should cover the entire input string (not partial).

**Constraints:**
- 0 <= `s.length`, `p.length` <= 2000
- `s` contains only lowercase English letters.
- `p` contains only lowercase English letters and `'*'` characters.

**Example 1:**
> **Input:** s = "aa", p = "a\*"
**Output:** true
**Explanation:** The pattern "a*" matches the entire string "aa" by replacing "*" with "a".

**Example 2:**
> **Input:** s = "ceebbccac", p = "c\*b\*a"
**Output:** false

**Example 3:**
> **Input:** s = "abcde", p = "\*"
**Output:** true

## 推荐算法

**双指针匹配，失败时让最近的星号多接收一个字符**

先把星号当作空串，尝试尽早匹配后面的文字。遇到新星号后，更早的匹配不必撤销，因为当前星号也能接收多出来的字符。若后续文字对不上，就逐次增加最近星号匹配的长度。

设原串长 m、模式长 n。星号后的一段文字可能被反复比较，最坏时间 O(mn + m + n + 1)，额外空间 O(1)。

## 伪代码

```text
两个指针分别指向原串和模式开头，初始没有可回退的星号
当原串还有字符时
    若当前文字相同，两个指针一起前进
    否则若模式当前位置是星号，记下它和原串当前位置，只前进模式指针
    否则若记过星号，把它在原串中的结束边界向右移一位
        从新边界和该星号之后重新匹配
    否则返回假
原串耗尽后跳过模式中剩余的连续星号，仅当模式也耗尽才返回真
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        int i = 0, j = 0, starPos = -1, lastMatched = -1; // Tracks the position of the last '*' and the last match in s

        while (i < m) {
            if (j < n && s.charAt(i) == p.charAt(j)) {
                i++;
                j++;
            } else if (j < n && p.charAt(j) == '*') {
                // Found a '*' in the pattern; record its position and prepare for potential matches
                starPos = j;
                j++;
                lastMatched = i; // Record the current position in s
            } else if (starPos != -1) {
                // When a mismatch occurs but a previous '*' exists, backtrack
                // Treat '*' as matching one more character in s
                j = starPos + 1; // Reset pattern pointer to the position after '*'
                lastMatched++; // Expand the match range for '*'
                i = lastMatched; // Update s pointer to the expanded range
            } else {
                // No match and no previous '*', so return false
                return false;
            }
        }

        // Ensure remaining characters in the pattern are all '*'
        while (j < n && p.charAt(j) == '*') {
            j++;
        }

        // Pattern matches the string if we have processed all characters in the pattern
        return j == n;
    }
}
```

## Signature

```java
public boolean isMatch(String s, String p)
```

## Test cases

**Case 1**

```
Input:    s = "aa"
Input:    p = "a*"
Expected: true
```

**Case 2**

```
Input:    s = "ceebbccac"
Input:    p = "c*b*a"
Expected: false
```

**Case 3**

```
Input:    s = "abcde"
Input:    p = "*"
Expected: true
```

**Case 4**

```
Input:    s = "aa"
Input:    p = "a"
Expected: false
```

**Case 5**

```
Input:    s = "abcdeaaa"
Input:    p = "***a"
Expected: true
```

**Case 6**

```
Input:    s = "ceebbccac"
Input:    p = "c*a"
Expected: false
```

**Case 7**

```
Input:    s = "abdc"
Input:    p = "a**b*c"
Expected: true
```
