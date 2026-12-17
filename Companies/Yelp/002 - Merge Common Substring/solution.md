# Merge Common Substring

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/68007362c48db1937ce88f5b/practice?questionId=6800861ac48db1937ce88f5d |

## Problem

Given two strings `str1` and `str2`, implement a function that concatenates them by merging the longest common substring that appears as a suffix of `str1` and a prefix of `str2`.

**Constraints:**
- 1 ≤ `str1.length`, `str2.length` ≤ `$$10^5$$`
- `str1` and `str2` only consist of lowercase English letters.

**Example 1:**
> **Input:** str1 = "hello", str2 = "loworld"
**Output:** "helloworld"
**Explanation:** The longest common part for both strings is "lo". So merging gives "helloworld".

**Example 2:**
> **Input:** str1 = "abc", str2 = "abcdef"
**Output:** "abcdef"

**Example 3:**
> **Input:** str1 = "abc", str2 = "xyz"
**Output:** "abcxyz"

## 推荐算法

**从长到短核对第一串后缀和第二串前缀**

能合并的部分必须同时贴住第一串末尾和第二串开头，长度不可能超过较短的串。按候选长度递减比较，第一次完整相等的就是最长重合部分，第二串只需追加尚未覆盖的后缀。

两串长度 n、m，令 k = min(n,m)。最坏比较时间 O(k²)，含拼接总时间 O(k² + n + m)，比较额外空间 O(1)，含返回字符串空间 O(n + m)。

## 伪代码

```text
将重合长度先设为 0
从较短串的长度开始，逐次将候选长度 d 减一，直到 1
    将第一串下标 n − d 与第二串下标 0 对齐
    向右逐字符比较 d 位，遇到不等就放弃这个长度
    若全部相等，记录重合长度 d 并停止搜索
在第一串末尾接上第二串跳过重合部分后的余串，返回合并结果
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String mergeStrings(String str1, String str2) {
        int n = str1.length(), m = str2.length();
        int minLen = Math.min(n, m);
        int overlap = 0;

        for (int len = minLen; len > 0; len--) {
            boolean match = true;

            // Compare str1’s suffix of length len with str2’s prefix of length len
            for (int i = 0; i < len; i++) {
                if (str1.charAt(n - len + i) != str2.charAt(i)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                overlap = len;
                break;
            }
        }

        return str1 + str2.substring(overlap);
    }
}
```

## Signature

```java
public String mergeStrings(String str1, String str2)
```

## Test cases

**Case 1**

```
Input:    str1 = "hello"
Input:    str2 = "loworld"
Expected: "helloworld"
```

**Case 2**

```
Input:    str1 = "abc"
Input:    str2 = "abcdef"
Expected: "abcdef"
```

**Case 3**

```
Input:    str1 = "abc"
Input:    str2 = "xyz"
Expected: "abcxyz"
```

**Case 4**

```
Input:    str1 = "abc"
Input:    str2 = "abc"
Expected: "abc"
```

**Case 5**

```
Input:    str1 = "abcabc"
Input:    str2 = "abc"
Expected: "abcabc"
```

**Case 6**

```
Input:    str1 = "titanic"
Input:    str2 = "tanictic"
Expected: "titanictic"
```
