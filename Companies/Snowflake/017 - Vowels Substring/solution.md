# Vowels Substring

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/67fc75a3216af53465a7221b/practice?questionId=67fdb0ced2adf72ba62b0eda |

## Problem

Given a string `s` consisting of lowercase English letters, count how many of its **contiguous** substrings are made up entirely of vowels and contain every vowel ('a', 'e', 'i', 'o', 'u') at least once. In other words, every valid substring must include each of the five vowels one or more times. Note that substrings are allowed to repeat, and different occurrences are counted separately.

**Constraints:**
- 1 ≤ `s.length` ≤ 10⁵
- Each character in s is within the ASCII range 'a'-'z'.

**Example 1:**
> **Input:** s = "aeiouxaeaeiouu"
> **Output:** 7
> **Explanation:** There are in total 6 unique substrings "aeiou", "aeiouu", "eaeiou", "aeaeiou", "eaeiouu" and "aeaeiouu", where "aeiou" appears twice. So the final output is 7.

**Example 2:**
> **Input:** s = "aeiouxa"
> **Output:** 1

**Example 3:**
> **Input:** s = "bcdfg"
> **Output:** 0

## 推荐算法

**固定右端点，用五个元音最近出现的位置限定左端点**

左端点必须在最近的辅音之后，又不能晚于五个元音最近位置中最靠左的一个。满足这两个界限就恰好覆盖全部元音且不含辅音，一次减法能数完以当前位置结尾的合法子串。十万字符可能产生超过 int 上限的答案，完整计数用 vowelSubstringLong。

设字符串长度为 n。每步只检查固定的五个位置，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
把五个元音的最近位置和最近辅音位置 b 都置为 −1，长整数总数置零
从左到右枚举子串右端点 i
    若是辅音，令 b = i，跳过这个右端点
    若是元音，更新该元音的最近位置，取五个位置的最小值 a
    当 a > b 时，左端点可取 b+1 到 a，给总数加上 a−b
返回总数，若使用原 int 入口，超出范围时报算术溢出
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int vowelSubstring(String s) {
        return Math.toIntExact(vowelSubstringLong(s));
    }

    public long vowelSubstringLong(String s) {
        int[] last = new int[5];
        Arrays.fill(last, -1);
        int boundary = -1;
        long count = 0;
        for (int i = 0; i < s.length(); i++) {
            int vowel = "aeiou".indexOf(s.charAt(i));
            if (vowel < 0) {
                boundary = i;
                continue;
            }
            last[vowel] = i;
            int earliest = last[0];
            for (int index : last) {
                earliest = Math.min(earliest, index);
            }
            if (earliest > boundary) {
                count += earliest - boundary;
            }
        }
        return count;
    }
}
```

## Signature

```java
public int vowelSubstring(String s)
```

## Test cases

**Case 1**

```
Input:    s = "aeiouxaeaeiouu"
Expected: 7
```

**Case 2**

```
Input:    s = "aeiouxa"
Expected: 1
```

**Case 3**

```
Input:    s = "bcdfg"
Expected: 0
```

**Case 4**

```
Input:    s = "iouaeiouxaeioaazeioouaei"
Expected: 17
```

**Case 5**

```
Input:    s = "uoieaxuoieaxoieua"
Expected: 3
```
