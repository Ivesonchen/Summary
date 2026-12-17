# Longest Semi-Alternating Substring

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6854c50ec201117d348a25d4/practice?questionId=6854ca09c201117d348a25d5 |

## Problem

You are given a string `s` containing different characters. Your task is to find the length of the longest **semi-alternating substring**.

A string is considered semi-alternating if it does not contain three consecutive identical characters. For example, `"aabba"` is semi-alternating, but `"aaabb"` is not because of the `"aaa"` sequence.

**Constraints:**
*   0 <= `s.length` <= `$$10^5$$`

**Example 1:**
> **Input:** s = "aaabaaabaaab"
> **Output:** 5
> **Explanation:** The longest semi-alternating substring is "aabaa". Although the string contains other valid substrings, "aabaa" is the longest with a length of 5.

**Example 2:**
> **Input:** s = "aabbaabbaa"
> **Output:** 10
> **Explanation:**

**Example 3:**
> **Input:** s = "aaa"
> **Output:** 2
> **Explanation:**

## 推荐算法

**维护不含三个连续相同字符的最长后缀**

原窗口已经合法，加入一个字符只可能在右端形成新的三连。若出现三连，必须去掉三者中的第一个及其之前的内容，保留末尾两个就能得到以当前位置结尾的最长合法子串。

设字符串长度为 n。右端只扫一遍，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若字符串为空或不存在，返回 0
令左端和右端都为 0，最长长度为 0
逐次将右端向右移一位，右端指向窗口之后
    若窗口至少有三位且末尾三个字符相同，把左端移到右端减 2 的位置
    用右端减左端更新最长长度
返回最长长度
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int longestSemiAlternatingSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int maxLength = 0;
        int left = 0, right = 0;

        while (right < s.length()) {
            right++;
            if (right - left > 2 && s.charAt(right - 1) == s.charAt(right - 2)
                    && s.charAt(right - 1) == s.charAt(right - 3)) {
                left = right - 2;
            }
            maxLength = Math.max(maxLength, right - left);
        }

        return maxLength;
    }
}
```

## Signature

```java
public int longestSemiAlternatingSubstring(String s)
```

## Test cases

**Case 1**

```
Input:    s = "aaabaaabaaab"
Expected: 5
```

**Case 2**

```
Input:    s = "aabbaabbaa"
Expected: 10
```

**Case 3**

```
Input:    s = "aaa"
Expected: 2
```

**Case 4**

```
Input:    s = "aabbaabbaabbaa"
Expected: 14
```

**Case 5**

```
Input:    s = "bbbaaabbaaa"
Expected: 6
```

**Case 6**

```
Input:    s = "aabcccbaaa"
Expected: 5
```

**Case 7**

```
Input:    s = "xxxxyyyzzz"
Expected: 4
```

**Case 8**

```
Input:    s = "mnnooopppqqqrr"
Expected: 5
```

**Case 9**

```
Input:    s = "qwertyyyuuiop"
Expected: 7
```
