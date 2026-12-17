# Newspaper Text Alignment

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | MEDIUM |
| Topics | GREEDY, ARRAY |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/6999391a6e73e4abccc9a3b0/practice?questionId=699939266e73e4abccc9a3b1 |

## Problem

You are moderating a newspaper page and must format text according to specified alignment rules. Given `paragraphs` (a 2D array of words), `aligns` (an array of alignment directions), and `width` (the maximum number of characters per line), produce a formatted newspaper page.

For each paragraph, pack as **many words as possible** onto each line (words are separated by single spaces), starting a new line when the next word would exceed `width`. Then pad each line to exactly `width` characters:
- If `aligns[i]` is `"LEFT"`: add **trailing** spaces.
- If `aligns[i]` is `"RIGHT"`: add **leading** spaces.

Surround the entire result with a border of `*` characters. The first and last rows are full rows of `'*'` characters of length `width + 2`. Each content row starts and ends with one `*`, with exactly `width` characters of content in between. The `'*'` border characters do **not** count toward `width`.

Return the formatted newspaper page as a list of strings.

**Constraints:**
- 1 ≤ `paragraphs.length` ≤ 100
- 1 ≤ `paragraphs[i].length` ≤ 100
- 1 ≤ `paragraphs[i][j].length` ≤ `width`
- 1 ≤ `width` ≤ 200
- `aligns[i]` is either `"LEFT"` or `"RIGHT"`
- It is guaranteed that every word fits within `width`

**Example 1:**

> **Input:** paragraphs = [["hello", "world"], ["How", "areYou", "doing"], ["Please look", "and align", "to right"]], aligns = ["LEFT", "RIGHT", "RIGHT"], width = 16
> **Output:**
[
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*",
&nbsp; "\*hello world     \*",
&nbsp; "\*How areYou doing\*",
&nbsp; "\*     Please look\*",
&nbsp; "\*       and align\*",
&nbsp; "\*        to right\*",
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*"
]
> **Explanation:**
> - Paragraph 0 packs both words onto one line with combined length 11; since width = 16, 5 trailing spaces are added for "LEFT" alignment.
> - Paragraph 1 packs all three words onto one line with length exactly 16, so no padding is needed.
> - Paragraph 2 places each word on its own line with leading spaces for "RIGHT" alignment. The border rows are 18 asterisks (width + 2).

**Example 2:**

> **Input:** paragraphs = [["hello"]], aligns = ["LEFT"], width = 10
> **Output:**
[
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*",
&nbsp; "\*hello     \*",
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*"
]

**Example 3:**

> **Input:** paragraphs = [["hello"]], aligns = ["RIGHT"], width = 10
> **Output:**
[
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*",
&nbsp; "\*     hello\*",
&nbsp; "\*\*\*\*\*\*\*\*\*\*\*\*"
]

## 推荐算法

**先贪心装满每行，再按段落方向补空格**

每加一个词，除了词长还要为它与前词之间的空格留一格。下一词放不下就换行，不跨段拼接。决定行内有哪些词之后再补齐宽度，左右边框不占正文的字符数。

所有单词共 S 个字符，正文排成 h 行，宽度为 w。时间 O(S + (h + 2)w)，返回页面占空间 O((h + 2)w)，另存当前段的行文本。

## 伪代码

```text
先输出由 w+2 个星号组成的上边框
逐段从尚未排入的第一个词开始装行
    先放一个词，再尽量追加一个空格和下一个词，总长不能超过 w
    一行装不下就另起一行，直到本段结束
    对本段每一行，计算要补的空格数 = w − 行长
        LEFT 在右边补，RIGHT 在左边补，再在两端各加一个星号
        将完成的行追加到页面
补上与上边框相同的下边框，返回页面
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> formatNewspaper(List<List<String>> paragraphs, List<String> aligns, int width) {
        List<String> result = new ArrayList<>();
        String border = "*".repeat(width + 2);

        result.add(border);

        for (int i = 0; i < paragraphs.size(); i++) {
            List<String> words = paragraphs.get(i);
            String align = aligns.get(i);
            List<String> lines = packLines(words, width);

            for (String line : lines) {
                int padding = width - line.length();
                String content;
                if (align.equals("LEFT")) {
                    content = line + " ".repeat(padding);
                } else {
                    content = " ".repeat(padding) + line;
                }
                result.add("*" + content + "*");
            }
        }

        result.add(border);
        return result;
    }

    private List<String> packLines(List<String> words, int width) {
        List<String> lines = new ArrayList<>();
        int start = 0;

        while (start < words.size()) {
            int lineLen = words.get(start).length();
            int end = start + 1;

            while (end < words.size()) {
                int nextLen = lineLen + 1 + words.get(end).length();
                if (nextLen > width) {
                    break;
                }
                lineLen = nextLen;
                end = end + 1;
            }

            StringBuilder sb = new StringBuilder();
            for (int i = start; i < end; i++) {
                if (i > start) {
                    sb.append(" ");
                }
                sb.append(words.get(i));
            }
            lines.add(sb.toString());
            start = end;
        }

        return lines;
    }
}
```

## Signature

```java
public List<String> formatNewspaper(List<List<String>> paragraphs, List<String> aligns, int width)
```

## Test cases

**Case 1**

```
Input:    paragraphs = [["hello", "world"], ["How", "areYou", "doing"], ["Please look", "and align", "to right"]]
Input:    aligns = ["LEFT", "RIGHT", "RIGHT"]
Input:    width = 16
Expected: ["******************", "*hello world     *", "*How areYou doing*", "*     Please look*", "*       and align*", "*        to right*", "******************"]
```

**Case 2**

```
Input:    paragraphs = [["hello"]]
Input:    aligns = ["LEFT"]
Input:    width = 10
Expected: ["************", "*hello     *", "************"]
```

**Case 3**

```
Input:    paragraphs = [["hello"]]
Input:    aligns = ["RIGHT"]
Input:    width = 10
Expected: ["************", "*     hello*", "************"]
```

**Case 4**

```
Input:    paragraphs = [["one", "two", "three", "four"], ["alpha", "beta"]]
Input:    aligns = ["LEFT", "RIGHT"]
Input:    width = 8
Expected: ["**********", "*one two *", "*three   *", "*four    *", "*   alpha*", "*    beta*", "**********"]
```

**Case 5**

```
Input:    paragraphs = [["abcde", "fghij"]]
Input:    aligns = ["LEFT"]
Input:    width = 11
Expected: ["*************", "*abcde fghij*", "*************"]
```

**Case 6**

```
Input:    paragraphs = [["hello", "world"]]
Input:    aligns = ["RIGHT"]
Input:    width = 5
Expected: ["*******", "*hello*", "*world*", "*******"]
```

**Case 7**

```
Input:    paragraphs = [["a"], ["b"], ["c"]]
Input:    aligns = ["LEFT", "RIGHT", "LEFT"]
Input:    width = 4
Expected: ["******", "*a   *", "*   b*", "*c   *", "******"]
```
