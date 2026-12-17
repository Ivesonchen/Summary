# Template String Formatter II

| Field | Value |
| --- | --- |
| Company | Figma |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/figma/coding-questions/6a0616e2e94b1341e4df5dd8/practice?questionId=69d18cb017b72775cc49c0c4 |

## Problem

You are given a `text` string that may contain two types of template expressions:

1. **Variable placeholders** in the form `"{varName}"`.
2. **Plural format blocks** in the form `"{varName, plural, one{# singularText} other{# pluralText}}"`.

You are also given two lists `keys` and `values`, where each `keys[i]` maps to `values[i]`.

For a variable placeholder `"{varName}"`, replace it with the corresponding value.

For a plural block:

* Interpret the value of `varName` as a non-negative integer count.
* Use the `one` branch if the count equals `1`. Otherwise, use the `other` branch.
* Within the selected branch, replace every `'#'` character with the count value.

You may assume:

* Every referenced variable exists in `keys`
* All placeholders and plural blocks are well-formed
* Plural blocks are not nested
* Variable values are plain strings and do not contain placeholders or plural blocks

Return the fully formatted string.

**Constraints:**

* 1 ≤ length of `text` ≤ `$$10^4$$`
* Variable names use only lowercase English letters `['a'-'z']`
* Variable names are non-empty
* 0 ≤ length of `keys` ≤ 100
* Values used as plural counts are valid non-negative integer strings

**Example 1:**

> **Input:** text = "I have {count, plural, one{# dog} other{# dogs}}.", keys = ["count"], values = ["1"]
> **Output:** "I have 1 dog."
> **Explanation:** The count is 1, so the singular form is used, and the '#' token is replaced by the digit 1.

**Example 2:**

> **Input:** text = "I have {count, plural, one{# dog} other{# dogs}}.", keys = ["count"], values = ["5"]
> **Output:** "I have 5 dogs."

**Example 3:**

> **Input:** text = "{name} has {count, plural, one{# cat} other{# cats}}.", keys = ["name", "count"], values = ["Alice", "2"]
> **Output:** "Alice has 2 cats."

## 推荐算法

**按花括号深度切分模板，按计数选择单复数分支**

复数表达式内部还有两对花括号，遇到第一个右括号就停会截断模板。用深度归零来确定外层边界。判断是否等于 1 只需忽略计数字符串开头的零，不必把很大的计数转成 int。替换井号时仍用原计数字符串。

设模板长度 n、键总长 K、各次判断单复数所查计数的总长度 C、输出长度 R。平均时间 O(K + n + C + R)，哈希表、临时片段和输出占 O(K + n + R) 空间。

## 伪代码

```text
按对应下标把变量名和值存入表，从左向右读模板
普通字符直接写入结果，遇到左花括号则找出与之配对的右花括号
    从左括号开始计数，遇左括号加一，遇右括号减一，首次归零处就是块尾
    若块内没有逗号，按变量名查值并追加
    否则用第一个逗号之前的变量名查出计数字符串
        数值为 1 时选 one，其他情况选 other，用同样的配对方法取出分支内容
        逐字追加所选内容，每个 # 都换成原计数值
跳过整个外层块继续扫描，返回拼接结果
```

## Solution

```java
import java.util.*;

class Solution {
    public String translate(String text, List<String> keys, List<String> values) {
        Map<String, String> vars = new HashMap<>();
        for (int i = 0; i < keys.size(); i++) vars.put(keys.get(i), values.get(i));
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            if (text.charAt(i) != '{') {
                result.append(text.charAt(i++));
                continue;
            }
            int end = matchingClose(text, i);
            String block = text.substring(i + 1, end);
            int comma = block.indexOf(',');
            if (comma < 0) {
                result.append(vars.get(block));
            } else {
                String count = vars.get(block.substring(0, comma).trim());
                String label = isOne(count) ? "one{" : "other{";
                int open = block.indexOf(label, comma) + label.length() - 1;
                int close = matchingClose(block, open);
                for (int j = open + 1; j < close; j++) {
                    char ch = block.charAt(j);
                    if (ch == '#') result.append(count);
                    else result.append(ch);
                }
            }
            i = end + 1;
        }
        return result.toString();
    }

    private boolean isOne(String number) {
        int i = 0;
        while (i + 1 < number.length() && number.charAt(i) == '0') i++;
        return i == number.length() - 1 && number.charAt(i) == '1';
    }

    private int matchingClose(String text, int open) {
        int depth = 0;
        for (int i = open; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '{') depth++;
            if (c == '}' && --depth == 0) return i;
        }
        throw new IllegalArgumentException("Missing closing brace");
    }
}
```

## Signature

```java
public String translate(String text, List<String> keys, List<String> values)
```

## Test cases

**Case 1**

```
Input:    text = "I have {count, plural, one{# dog} other{# dogs}}."
Input:    keys = ["count"]
Input:    values = ["1"]
Expected: "I have 1 dog."
```

**Case 2**

```
Input:    text = "I have {count, plural, one{# dog} other{# dogs}}."
Input:    keys = ["count"]
Input:    values = ["5"]
Expected: "I have 5 dogs."
```

**Case 3**

```
Input:    text = "{name} has {count, plural, one{# cat} other{# cats}}."
Input:    keys = ["name", "count"]
Input:    values = ["Alice", "2"]
Expected: "Alice has 2 cats."
```

**Case 4**

```
Input:    text = "There {count, plural, one{is # item} other{are # items}} in the cart."
Input:    keys = ["count"]
Input:    values = ["0"]
Expected: "There are 0 items in the cart."
```

**Case 5**

```
Input:    text = "Hello {name}!"
Input:    keys = ["name"]
Input:    values = ["Bob"]
Expected: "Hello Bob!"
```

**Case 6**

```
Input:    text = "{a, plural, one{# apple} other{# apples}} and {b, plural, one{# banana} other{# bananas}}"
Input:    keys = ["a", "b"]
Input:    values = ["1", "3"]
Expected: "1 apple and 3 bananas"
```

**Case 7**

```
Input:    text = "{n, plural, one{a single item} other{multiple items}}"
Input:    keys = ["n"]
Input:    values = ["5"]
Expected: "multiple items"
```
