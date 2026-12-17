# Template String Formatter I

| Field | Value |
| --- | --- |
| Company | Figma |
| Difficulty | MEDIUM |
| Topics | RECURSION |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/figma/coding-questions/69d18c8117b72775cc49c0c1/practice?questionId=69d18c8717b72775cc49c0c2 |

## Problem

You are given a `text` string that may contain placeholders enclosed in `'{'` and `'}'`, where the content between them is the variable name `varName`, along with two lists `keys` and `values` pairing each variable name to its replacement text.

Replace every placeholder in `text` with its corresponding value and return the full resulting string. Literal characters outside placeholders are copied unchanged. You may assume every placeholder in `text` has a corresponding entry in `keys` and that all curly braces in `text` are well-formed.

**Constraints:**
- 1 ≤ length of `text` ≤ `$$10^4$$`
- Variable names use only lowercase English letters `['a'-'z']`
- Variable names are non-empty
- 0 ≤ length of `keys` ≤ 100

**Example 1:**
> **Input:** text = "I like {animal}. {animal} is great!", keys = ["animal"], values = ["dog"]
> **Output:** "I like dog. dog is great!"
> **Explanation:** Placeholders with the same name are filled with the same value each time they appear. Text outside braces is left as-is.

**Example 2:**
> **Input:** text = "Hello {name}, welcome to {place}!", keys = ["name", "place"], values = ["Alice", "Wonderland"]
> **Output:** "Hello Alice, welcome to Wonderland!"

**Example 3:**
> **Input:** text = "No variables here.", keys = [], values = []
> **Output:** "No variables here."

## 推荐算法

**建立变量表，单向扫描并替换完整占位符**

每对花括号里只有一个变量名，且保证有对应的值，所以从左括号找到下一处右括号就能确定整个占位符。只扫描原模板，不把刚写出的值当作新模板再次解析。

设键的总长度为 K，模板长 n，输出长 R。平均时间 O(K + n + R)，映射、临时变量名和拼接结果所需空间 O(K + n + R)。

## 伪代码

```text
把第 i 个变量名和第 i 个替换值配对存入表
从模板开头开始，未读完时依次处理
    如果不是左花括号，照抄当前字符并前进一位
    否则向后找右花括号，取中间的完整变量名
        追加表里的对应值，下一次从右花括号之后继续
返回拼接好的文本
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String translate(String text, List<String> keys, List<String> values) {
        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < keys.size(); i++) {
            map.put(keys.get(i), values.get(i));
        }

        StringBuilder result = new StringBuilder();
        int idx = 0;

        while (idx < text.length()) {
            if (text.charAt(idx) == '{') {
                int j = idx + 1;
                while (text.charAt(j) != '}') {
                    j = j + 1;
                }

                String varName = text.substring(idx + 1, j);
                result.append(map.get(varName));
                idx = j + 1;
            } else {
                result.append(text.charAt(idx));
                idx = idx + 1;
            }
        }

        return result.toString();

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
Input:    text = "I like {animal}. {animal} is great!"
Input:    keys = ["animal"]
Input:    values = ["dog"]
Expected: "I like dog. dog is great!"
```

**Case 2**

```
Input:    text = "Hello {name}, welcome to {place}!"
Input:    keys = ["name", "place"]
Input:    values = ["Alice", "Wonderland"]
Expected: "Hello Alice, welcome to Wonderland!"
```

**Case 3**

```
Input:    text = "No variables here."
Input:    keys = []
Input:    values = []
Expected: "No variables here."
```

**Case 4**

```
Input:    text = "{a}{b}{c}"
Input:    keys = ["a", "b", "c"]
Input:    values = ["X", "Y", "Z"]
Expected: "XYZ"
```

**Case 5**

```
Input:    text = "{greeting} world {end}"
Input:    keys = ["greeting", "end"]
Input:    values = ["Hello", "!"]
Expected: "Hello world !"
```

**Case 6**

```
Input:    text = "{msg}"
Input:    keys = ["msg"]
Input:    values = ["done"]
Expected: "done"
```

**Case 7**

```
Input:    text = "A{x}B"
Input:    keys = ["x"]
Input:    values = [""]
Expected: "AB"
```
