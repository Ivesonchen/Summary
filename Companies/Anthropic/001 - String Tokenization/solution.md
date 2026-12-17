# String Tokenization

| Field | Value |
| --- | --- |
| Company | Anthropic |
| Difficulty | MEDIUM |
| Topics | TRIE |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/anthropic/coding-questions/6941b6aeb9d646bec48c68b7/practice?questionId=6941b7e8b9d646bec48c68bc |

## Problem

You are given a text string `text` and an array `dictionary`, where each element in `dictionary` is a string in the format `"<key>:<id>"`. Here, `key` represents a token string and `id` represents its corresponding identifier.

Your task is to implement a function that segments `text` into a sequence of tokens according to the rules below and returns a list of strings.

The tokenization process must follow these rules:

- **Longest Match Priority**: At each position in `text`, consider all dictionary keys that start at the current index and select the **longest** possible matching key. If multiple keys match, the **longest** one must be chosen.

- **Greedy Consumption**: Once a token is selected, consume all characters of that token and continue processing from the next unconsumed position in `text`.

- **Literal Preservation**: If no dictionary key matches starting at the current position, the single character at that position must be emitted as a literal token.

- **Output Format**: If a segment matches a dictionary key, output its corresponding `id`. If a segment does not match any dictionary key, output the character itself as a string.

Your implementation should correctly handle all such cases and produce a deterministic token sequence based on the rules above.

**Constraints:**

* `$$1$$` ≤ `text.length` ≤ `$$10^9$$`
* `$$0$$` ≤ `dictionary.length` ≤ `$$10^9$$`
* All tokens in `dictionary` are unique.

**Example 1:**

> **Input:** text = "applepiepear", dictionary = ["app:10", "apple:20", "pie:30"]
> **Output:** ["20", "30", "p", "e", "a", "r"]
> **Explanation:** At the start, "apple" is matched instead of the shorter "app". Then "pie" is matched. The remaining characters do not match any token and are kept as literals.

**Example 2:**

> **Input:** text = "acdebe", dictionary = ["a:1", "b:2", "cd:3"]
> **Output:** ["1", "3", "e", "2", "e"]

**Example 3:**

> **Input:** text = "programmingprogrampropro", dictionary = ["pro:1", "program:2", "programming:3", "gram:4", "ming:5", "pr:6", "og:7"]
> **Output:** ["3", "2", "1", "1"]

## 推荐算法

**用前缀树记住当前位置能匹配的最长词**

沿前缀树走得更深不代表一定能组成词。每遇到带编号的节点就记下编号和结束位置，后面走不通时退回最后一个完整词。只有一个完整词都没遇到时，才原样输出当前字符。

字典总字符数 D，文本长 n，最长键长 L，输出项数 r。哈希查边按平均常数时间计，时间 O(D + n(1 + min(n, L)))，含输出的空间 O(D + r)。

## 伪代码

```text
用第一个冒号把词典项分成键和编号，跳过没有冒号的项
逐字把键插入前缀树，在末节点保存编号
从文本第一个尚未消费的位置开始
    沿树向后试读，直到没有对应的边或读到文本末尾
        每遇到一个完整词，就更新最佳编号和词尾后的下标
    若有匹配，输出最佳编号并从该词尾后继续
    否则输出原字符，只向前走一个位置
返回按顺序得到的词元列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Trie {
    Map<Character, Trie> children;
    String id;

    Trie() {
        children = new HashMap<>();
        id = null;
    }
}

class Solution {
    public List<String> tokenize(String text, List<String> dictionary) {
        Trie root = buildTrie(dictionary);
        List<String> result = new ArrayList<>();

        int i = 0;
        while (i < text.length()) {
            // Try to find longest match starting at position i
            Trie node = root;
            String bestId = null;
            int bestEnd = i;

            int j = i;
            while (j < text.length()) {
                char c = text.charAt(j);
                if (!node.children.containsKey(c)) {
                    break;
                }
                node = node.children.get(c);
                j = j + 1;

                // Track the last terminal node we've seen
                if (node.id != null) {
                    bestId = node.id;
                    bestEnd = j;
                }
            }

            if (bestId != null) {
                result.add(bestId);
                i = bestEnd;
            } else {
                // No match found, emit literal character
                result.add(String.valueOf(text.charAt(i)));
                i = i + 1;
            }
        }

        return result;
    }

    private Trie buildTrie(List<String> dictionary) {
        Trie root = new Trie();

        for (String entry : dictionary) {
            int colonIndex = entry.indexOf(':');
            if (colonIndex == -1) {
                continue;
            }

            String key = entry.substring(0, colonIndex);
            String val = entry.substring(colonIndex + 1);

            Trie node = root;
            for (int i = 0; i < key.length(); i++) {
                char c = key.charAt(i);
                if (!node.children.containsKey(c)) {
                    node.children.put(c, new Trie());
                }
                node = node.children.get(c);
            }
            // Last wins if duplicate keys
            node.id = val;
        }

        return root;
    }
}
```

## Signature

```java
public List<String> tokenize(String text, List<String> dictionary)
```

## Test cases

**Case 1**

```
Input:    text = "applepiepear"
Input:    dictionary = ["app:10", "apple:20", "pie:30"]
Expected: ["20", "30", "p", "e", "a", "r"]
```

**Case 2**

```
Input:    text = "acdebe"
Input:    dictionary = ["a:1", "b:2", "cd:3"]
Expected: ["1", "3", "e", "2", "e"]
```

**Case 3**

```
Input:    text = "programmingprogrampropro"
Input:    dictionary = ["pro:1", "program:2", "programming:3", "gram:4", "ming:5", "pr:6", "og:7"]
Expected: ["3", "2", "1", "1"]
```

**Case 4**

```
Input:    text = "helloworldhelloxyzworld"
Input:    dictionary = ["hello:100", "world:200", "hel:50", "lo:51", "wor:52", "ld:53"]
Expected: ["100", "200", "100", "x", "y", "z", "200"]
```

**Case 5**

```
Input:    text = "abcabcdabcdeabcdef"
Input:    dictionary = ["a:1", "ab:2", "abc:3", "abcd:4", "abcde:5", "abcdef:6", "bc:7", "cd:8", "de:9", "ef:10"]
Expected: ["3", "4", "5", "6"]
```

**Case 6**

```
Input:    text = ""
Input:    dictionary = ["a:1", "b:2"]
Expected: []
```

**Case 7**

```
Input:    text = "abc"
Input:    dictionary = []
Expected: ["a", "b", "c"]
```

**Case 8**

```
Input:    text = "thetheatertheme"
Input:    dictionary = ["the:1", "theater:2", "theme:3", "heat:4", "at:5", "er:6", "he:7"]
Expected: ["1", "2", "3"]
```
