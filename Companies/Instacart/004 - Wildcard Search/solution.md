# Wildcard Search

| Field | Value |
| --- | --- |
| Company | Instacart |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/instacart/coding-questions/6881593cf96758aa78e1d6b0/practice?questionId=68815970f96758aa78e1d6b1 |

## Problem

Given a string `pattern` representing a search pattern (which may include the wildcard character `'*'`), and a string `str` representing the input sequence.

The wildcard `'*'` in `pattern` can match **zero or more** arbitrary characters in `str`. All other characters in `pattern` must appear in `str` in the same order. Return the first **starting index** (0-based) in `str` where the pattern matches. If there is no such match, return `-1`.

**Constraints:**

* `pattern` and `str` consist only of uppercase English letters and the wildcard character `'*'`.
* 0 ≤ `pattern.length`, `str.length` ≤ `$$10^5$$`

**Example 1:**

> **Input:** pattern = "\*\*A", str = "CDFGAGB"
> **Output:** 0
> **Explanation:** The two wildcards can match the first four letters ("CDFG"), and the pattern's "A" matches at index 4. Thus, the pattern matches starting from index 0.

**Example 2:**

> **Input:** pattern = "A\*", str = "CDFGAGB"
> **Output:** 4

**Example 3:**

> **Input:** pattern = "B\*\*Y", str = "PROGRAMMING"
> **Output:** -1

## 推荐算法

**按星号拆分字面片段，用 KMP 顺次寻找最早的不重叠匹配**

星号能吸收任意长度的空隙。每段越早结束，留给后续片段的字符就越多，因此不必回头尝试更晚的位置。若开头是星号，它还能吸收第一段之前的全部字符。空模式按用例只匹配空串，全星号则能匹配零个字符。

模式长 P，文本长 S。每段只建立一次最长相等前后缀表，文本指针不回退，时间 O(P + S)，拆分和前缀表空间 O(P)。

## 伪代码

```text
若模式为空，文本也为空时返回 0，否则返回 -1
按星号切出非空片段，文本搜索位置从 0 开始
若模式以星号开头，答案起点先定为 0，否则等第一段命中再定
依次处理每个片段
    为片段算出各前缀的最长相等真前后缀长度
    从当前搜索位置逐字匹配，失配时按前缀表缩短已匹配长度，不退回文本
    若找不到完整片段就返回 -1，若起点未定就记下本次命中的原文下标
    下一段从本段末尾的下一字符开始，不允许重用本段的字符
返回记录的起点
```

## Solution

```java
class Solution {
    public int searchIndex(String pattern, String str) {
        if (pattern.isEmpty()) return str.isEmpty() ? 0 : -1;
        int answer = pattern.charAt(0) == '*' ? 0 : -1;
        int from = 0;
        for (String block : pattern.split("\\*")) {
            if (block.isEmpty()) continue;
            int start = canFind(block, from, str);
            if (start < 0) return -1;
            if (answer < 0) answer = start;
            from = start + block.length();
        }
        return answer;
    }

    public int canFind(String substr, int start, String str) {
        if (substr.isEmpty()) return start;
        int[] prefix = new int[substr.length()];
        for (int i = 1, j = 0; i < substr.length(); i++) {
            while (j > 0 && substr.charAt(j) != substr.charAt(i)) j = prefix[j - 1];
            if (substr.charAt(j) == substr.charAt(i)) j++;
            prefix[i] = j;
        }
        for (int i = start, j = 0; i < str.length(); i++) {
            while (j > 0 && substr.charAt(j) != str.charAt(i)) j = prefix[j - 1];
            if (substr.charAt(j) == str.charAt(i)) j++;
            if (j == substr.length()) return i - j + 1;
        }
        return -1;
    }
}
```

## Signature

```java
public int searchIndex(String pattern, String str)
```

## Test cases

**Case 1**

```
Input:    pattern = "**A"
Input:    str = "CDFGAGB"
Expected: 0
```

**Case 2**

```
Input:    pattern = "A*"
Input:    str = "CDFGAGB"
Expected: 4
```

**Case 3**

```
Input:    pattern = "B**Y"
Input:    str = "PROGRAMMING"
Expected: -1
```

**Case 4**

```
Input:    pattern = "PRO*"
Input:    str = "PROGRAMMING"
Expected: 0
```

**Case 5**

```
Input:    pattern = "P***G*M**G"
Input:    str = "PROGRAMMING"
Expected: 0
```

**Case 6**

```
Input:    pattern = "ZX*"
Input:    str = "JAVACODE"
Expected: -1
```

**Case 7**

```
Input:    pattern = ""
Input:    str = "TESTING"
Expected: -1
```

**Case 8**

```
Input:    pattern = "***"
Input:    str = "DATABASE"
Expected: 0
```

**Case 9**

```
Input:    pattern = "A*G"
Input:    str = "TESTING"
Expected: -1
```
