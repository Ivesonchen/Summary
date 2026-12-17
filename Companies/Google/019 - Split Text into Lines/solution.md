# Split Text into Lines

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/68756b86ab23078e4e46aa30/practice?questionId=68757267ab23078e4e46aa3c |

## Problem

Given a non-empty string `text` and an integer `maxWidth`, return the **minimum number of lines** required to fit all words in `text` such that:

* Each line contains one or more words separated by a **single space**.
* The total length of each line (including spaces) does not exceed `maxWidth`, unless a single word is longer than `maxWidth` (in which case it is placed alone, even if it overflows).

* Words are separated by one or more spaces in the original `text`, but output lines must use **exactly one space** between words.
* There is no need to justify lines or adjust the spacing.

**Constraints:**
- `text` may contain letters, digits, punctuation, and spaces.
- 0 ≤ `text.length` ≤ `$$10^6$$`
- 1 ≤ `maxWidth` ≤ `$$10^6$$`

**Example 1:**
> **Input:** text = "Hello world", maxWidth = 11
> **Output:** 1
> **Explanation:** All words fit: "Hello world" has length 11.

**Example 2:**
> **Input:** text = "Hello world example", maxWidth = 11
> **Output:** 2

**Example 3:**
> **Input:** text = "A longwordhere beyond", maxWidth = 5
> **Output:** 3

## 推荐算法

**按原顺序贪心地把尽可能多的单词放在当前行**

单词不能拆开或调换顺序。当前行多放一个能放下的词，后面要排的词只会更少，不会多占一行。超宽的词单独成行，连续空格只算一个词间隔，首尾的空格不占宽度。

文本有 n 个字符。逐个扫描的时间为 O(n)，只记录下标、行宽和行数，额外空间 O(1)。

## 伪代码

```text
行数和已用宽度都从零开始
从左往右跳过空格，读完整个单词并算出词长
    若还没有行，或再加一个空格和这个词就超宽
        新开一行，已用宽度取词长，即使这个词本身超宽
    否则在原行补一个空格和这个词，增加已用宽度
返回行数，空文本或全是空格时返回 0
```

## Solution

```java
public class Solution {
    public int splitWords(String text, int maxWidth) {
        if (text == null) return 0;
        int i = 0, used = 0, lines = 0;
        while (i < text.length()) {
            if (text.charAt(i) == ' ') {
                i++;
                continue;
            }
            int start = i;
            while (i < text.length() && text.charAt(i) != ' ') i++;
            int length = i - start;
            if (used == 0 || used + 1 + length > maxWidth) {
                lines++;
                used = length;
            } else {
                used += 1 + length;
            }
        }
        return lines;
    }
}
```

## Signature

```java
public int splitWords(String text, int maxWidth)
```

## Test cases

**Case 1**

```
Input:    text = "Hello world"
Input:    maxWidth = 11
Expected: 1
```

**Case 2**

```
Input:    text = "Hello world example"
Input:    maxWidth = 11
Expected: 2
```

**Case 3**

```
Input:    text = "A longwordhere beyond"
Input:    maxWidth = 5
Expected: 3
```

**Case 4**

```
Input:    text = "   The   quick brown    fox  jumps   over    the lazy   dog   "
Input:    maxWidth = 10
Expected: 5
```

**Case 5**

```
Input:    text = "a  bb   ccc dddd     eeeee f"
Input:    maxWidth = 4
Expected: 5
```
