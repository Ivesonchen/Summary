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
