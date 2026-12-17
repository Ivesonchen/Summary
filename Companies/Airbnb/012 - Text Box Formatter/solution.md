# Text Box Formatter

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68d566de569e57bd10bbd431/practice?questionId=68d56825569e57bd10bbd432 |

## Problem

*(This question is a variation of the LeetCode question [68. Text Justification](https://leetcode.com/problems/text-justification/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a list of sentences, where each element in `sentences` is a non-empty string containing printable ASCII characters and spaces.

Return the formatted text as a list of strings, where each sentence appears inside its own ASCII box, using the following formatting rules:

* Each box's inner width is set to the **length of the longest sentence** in `sentences`.
* Each sentence appears **left-aligned** in its box. If the sentence is shorter than the box width, pad the right side with spaces so its visible length matches the box width.
* Each box has borders:

  * The **top and bottom** use a plus sign `'+'` at both corners and hyphens `'-'` for the horizontal edges.
  * The sides use vertical bars `'|'`.
* The output should list all lines in the exact order to be printed: for each sentence, first the top border, then the sentence line, then the bottom border.

Return all lines, including borders and padding, as a list of strings.

**Constraints:**

* 1 ≤ `sentences.length` ≤ 100
* 1 ≤ length of each sentence ≤ 100
* Each sentence contains only printable ASCII characters and spaces.

**Examples**

**Example 1:**

> **Input:** sentences = ["first word", "my second sentence", "now it's third"]
> **Output:** ["+------------------+","|first word        |","+------------------+","|my second sentence|","+------------------+","|now it's third    |","+------------------+"]
> **Explanation:**
> ```
> +------------------+
> |first word        |
> +------------------+
> |my second sentence|
> +------------------+
> |now it's third    |
> +------------------+
>```
>The longest sentence is "my second sentence" (length 18). Each box is therefore 18 characters wide.
> * "first word" is padded with 8 spaces on the right.
> * "my second sentence" already matches the full width.
> * "now it's third" is padded with 5 spaces on the right.
>   Each sentence is wrapped in its own box with matching borders.

**Example 2:**

> **Input:** sentences = ["a", "bc"]
> **Output:** ["+--+","|a |","+--+","|bc|","+--+"]
>```
> +--+
> |a |
> +--+
> |bc|
> +--+
>```

**Example 3:**

> **Input:** sentences = ["hi"]
> **Output:** ["+--+","|hi|","+--+"]
> ```
> +--+
> |hi|
> +--+
> ```

## 推荐算法

**先求最宽一行，再用同一条边框包住每行**

上下分隔线必须对齐，所以先扫描一遍确定内容区宽度。短句只在右侧补空格，左右各加一条竖线。相邻两句共享一条边框，不需要为每句重复画上下两条。

设句子数为 n、最大长度为 W。构造时间 O((n + 1)(W + 1))，包含输出的空间 O((n + 1)(W + 1))。

## 伪代码

```text
找到所有句子中最大的长度 W
用两个加号夹住 W 个减号，制成一条水平边框，先输出一次
按原顺序处理每个句子：
    在右侧补空格到 W 个字符，两边加竖线并输出
    再输出同一条水平边框
返回整组文本行
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    private String repeat(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> formatBox(List<String> sentences) {
        int maxLen = 0;
        for (String s : sentences)
            maxLen = Math.max(maxLen, s.length());

        String border = "+" + repeat("-", maxLen) + "+";
        List<String> res = new ArrayList<>();
        res.add(border);

        for (String s : sentences) {
            String line = "|" + s + repeat(" ", maxLen - s.length()) + "|";
            res.add(line);
            res.add(border);
        }
        return res;
    }
}
```

## Signature

```java
public List<String> formatBox(List<String> sentences)
```

## Test cases

**Case 1**

```
Input:    sentences = ["first word", "my second sentence", "now it's third"]
Expected: ["+------------------+", "|first word        |", "+------------------+", "|my second sentence|", "+------------------+", "|now it's third    |", "+------------------+"]
```

**Case 2**

```
Input:    sentences = ["a", "bc"]
Expected: ["+--+", "|a |", "+--+", "|bc|", "+--+"]
```

**Case 3**

```
Input:    sentences = ["hi"]
Expected: ["+--+", "|hi|", "+--+"]
```

**Case 4**

```
Input:    sentences = ["This is a very long sentence that pushes the boundaries", "short", "medium length."]
Expected: ["+-------------------------------------------------------+", "|This is a very long sentence that pushes the boundaries|", "+-------------------------------------------------------+", "|short                                                  |", "+-------------------------------------------------------+", "|medium length.                                         |", "+-------------------------------------------------------+"]
```

**Case 5**

```
Input:    sentences = ["xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx"]
Expected: ["+------------------------------------------------------------------------------------------------+", "|xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx|", "+------------------------------------------------------------------------------------------------+"]
```

**Case 6**

```
Input:    sentences = ["   ", "a"]
Expected: ["+---+", "|   |", "+---+", "|a  |", "+---+"]
```
