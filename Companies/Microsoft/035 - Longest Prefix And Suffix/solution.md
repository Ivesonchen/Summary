# Longest Prefix And Suffix

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67a92032ea201244f8fae260/practice?questionId=67a922ffea201244f8fae261 |

## Problem

Given a string s, find the length of the longest substring that appears as both a proper prefix and a proper suffix of **s**. A prefix is the leading part of the string, and a proper prefix excludes the entire string. Similarly, a suffix is the trailing part, and a proper suffix excludes the entire string.

If there is a prefix-suffix match, return the maximum length, if no such non-empty prefix-suffix match exists, return 0.

> A **prefix** of a string is any leading contiguous part of s. For example, the string "codility" has the following prefixes: "c", "co", "cod", "codi", "codil", "codili", "codilit" and "codility". **A prefix of s is called proper only if it is shorter than the original string.**
>
> A **suffix** of a string is any trailing contiguous part of s. For example, the string "codility" has the following suffixes: "y", "ty", "ity", "lity", "ility", "dility", "odility" and "codility". **A suffix of s is called proper if it is shorter than the original string**.
>

**Constraints:**
- 1 ≤ `s.length` ≤ 1,000,000
- `s` consists only of lowercase letters ("a" - "z").

**Example 1:**
> **Input:** s = "abbabba"
> **Output:** 4
> **Explanation:**
> - Proper prefixes: "", "a", "ab", "abb", "abba", "abbab", "abbabb"
> - Proper suffixes: "", "a", "ba", "bba", "abba" , "babba", "bbabba"
> - "abba"  is the longest common string between the two sets (length 4).

**Example 2:**
> **Input:** s = "codility"
> **Output:** 0

**Example 3:**
> **Input:** s = "abcabca"
> **Output:** 4

## 推荐算法

**用 KMP 前缀表逐步延长相同的真前缀与真后缀**

处理到每个位置时，表中记录这一段的最长相同真前后缀长度。新字符不匹配时，能继续尝试的较短前缀还必须是已匹配段的后缀。查表退到其中最长的一个，就不用重扫已经处理过的字符。前后缀允许重叠。

设串长为 n。匹配长度的回退总量不超过增长总量，时间 O(n)，前缀表空间 O(n)。

## 伪代码

```text
首字符的表项为 0，当前匹配长度设为 0，从第二个字符开始
只要还有新字符待处理，就将它与前缀中下标为当前长度的字符比较
    相同则长度加 1，填入当前表项，再处理下一字符
    不同而长度非零，则查长度减 1 处的表项作为新长度，重试同一字符
    不同且长度已为 0，则填 0 并前进
返回最后一个表项，单字符或没有非空匹配时为 0
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int computePrefixSuffix(String s) {
        int m = s.length();
        int[] lps = new int[m];
        int length = 0;
        int i = 1;

        // Traverse the string to compute the longest prefix suffix values
        while (i < m) {
            // If the current character matches the next character in the prefix
            if (s.charAt(i) == s.charAt(length)) {
                length++;
                lps[i] = length; // Store the match length in the lps array
                i++;
            } else {
                // If there is no match and the match length is not zero
                if (length != 0) {
                    length = lps[length - 1]; // Fall back to the previous match position
                } else {
                    // If the match length is zero, no prefix suffix match exists
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps[m - 1];
     }
}
```

## Signature

```java
public int computePrefixSuffix(String s)
```

## Test cases

**Case 1**

```
Input:    s = "abbabba"
Expected: 4
```

**Case 2**

```
Input:    s = "codility"
Expected: 0
```

**Case 3**

```
Input:    s = "abcabca"
Expected: 4
```

**Case 4**

```
Input:    s = "xyzxy"
Expected: 2
```

**Case 5**

```
Input:    s = "aaaa"
Expected: 3
```
