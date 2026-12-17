# String Replacement

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | TWO_POINTER, STRING |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/688bd3c53867670cfb894185/practice?questionId=688bd40e3867670cfb894186 |

## Problem

You are asked to implement a custom version of the standard string replace operation without using any built-in substring, slice, or replace functions.

Given three inputs:

* `source`: the original text
* `target`: a substring to find within `source`
* `replacement`: the string to substitute in place of each occurrence of `target`

Return a new string where **every non-overlapping** occurrence of `target` in `source` is replaced by `replacement`.

**Constraints:**

* `$$0$$` ≤ `source.length` ≤ `$$10^5$$`
* `$$0$$` ≤ `target.length` ≤ `$$10^5$$`
* `$$0$$` ≤ `replacement.length` ≤ `$$10^5$$`

**Example 1:**

> **Input:** source = "hello world", target = "world", replacement = "java"
> **Output:** "hello java"
> **Explanation:** The substring "world" begins at index 6. Replacing it with "java" yields "hello java".

**Example 2:**

> **Input:** source = "abc abc abc", target = "abc", replacement = "xyz"
> **Output:** "xyz xyz xyz"

**Example 3:**

> **Input:** source = "hello world", target = "xyz", replacement = "abc"
> **Output:** "hello world"

## 推荐算法

**用 KMP 找不重叠的匹配位置，再逐字符拼接**

失配时可以用目标串前缀表保留已有的部分匹配，不必回退源串。完整命中后却必须清零匹配长度，防止下一次匹配沿用刚替换的字符。把查找和输出分开，替换文本中即使含有目标也不会再次被替换。

源串长 n，目标长 m，命中 t 次，结果长 R。时间 O(n + m + R)，前缀表、命中位置和构造结果的空间 O(m + t + R)。

## 伪代码

```text
若有参数为 null 或目标串为空，原样返回源串
为目标串各前缀计算最长相等真前后缀长度
逐字符扫描源串，失配时按表缩短已匹配的前缀，无法保留时才跳过当前字符
    完整命中就记录起点，并把匹配长度清零，从这一段之后继续
从源串开头按命中顺序构造结果
    逐字复制上次处理位置到本次命中之前的内容
    追加替换文本，跳过源串中整个命中段
逐字补上最后的未匹配部分，返回新字符串
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String replace(String source, String target, String replacement) {
        if (source == null || target == null || replacement == null || target.length() == 0) {
            return source;
        }

        // Find all occurrences of target in source using KMP
        List<Integer> occurrences = kmpSearch(source, target);

        // Build result string
        StringBuilder result = new StringBuilder();
        int sourceIndex = 0;

        for (int occurrence : occurrences) {
            // Add characters from sourceIndex to occurrence
            while (sourceIndex < occurrence) {
                result.append(source.charAt(sourceIndex));
                sourceIndex++;
            }

            // Add replacement string
            result.append(replacement);
            sourceIndex += target.length(); // Skip the matched target
        }

        // Add remaining characters after last occurrence
        while (sourceIndex < source.length()) {
            result.append(source.charAt(sourceIndex));
            sourceIndex++;
        }

        return result.toString();
    }

    // KMP algorithm to find all occurrences of pattern in text
    private List<Integer> kmpSearch(String text, String pattern) {
        List<Integer> occurrences = new ArrayList<>();

        if (pattern.length() == 0) {
            return occurrences;
        }

        // Build KMP failure function (longest proper prefix that is also suffix)
        int[] lps = buildLPS(pattern);

        int i = 0; // index for text
        int j = 0; // index for pattern

        while (i < text.length()) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == pattern.length()) {
                // Found a match
                occurrences.add(i - j);
                j = 0; // Reset to start of pattern for non-overlapping matches
            } else if (i < text.length() && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return occurrences;
    }

    // Build Longest Proper Prefix that is also Suffix (LPS) array
    private int[] buildLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        lps[0] = 0; // LPS of first character is always 0

        int len = 0; // length of previous longest prefix suffix
        int i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }
}
```

## Signature

```java
public String replace(String source, String target, String replacement)
```

## Test cases

**Case 1**

```
Input:    source = "hello world"
Input:    target = "world"
Input:    replacement = "java"
Expected: "hello java"
```

**Case 2**

```
Input:    source = "abc abc abc"
Input:    target = "abc"
Input:    replacement = "xyz"
Expected: "xyz xyz xyz"
```

**Case 3**

```
Input:    source = "hello world"
Input:    target = "xyz"
Input:    replacement = "abc"
Expected: "hello world"
```

**Case 4**

```
Input:    source = "hello world world"
Input:    target = "world"
Input:    replacement = ""
Expected: "hello  "
```

**Case 5**

```
Input:    source = "cat dog"
Input:    target = "cat"
Input:    replacement = "elephant"
Expected: "elephant dog"
```

**Case 6**

```
Input:    source = "ababab"
Input:    target = "aba"
Input:    replacement = "xyz"
Expected: "xyzbab"
```

**Case 7**

```
Input:    source = ""
Input:    target = "abc"
Input:    replacement = "xyz"
Expected: ""
```

**Case 8**

```
Input:    source = "test"
Input:    target = "test"
Input:    replacement = "replaced"
Expected: "replaced"
```
