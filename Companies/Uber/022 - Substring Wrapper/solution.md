# Substring Wrapper

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/67882765e20f8f324213c29f/practice?questionId=67882811e20f8f324213c2a0 |

## Problem

Given a string `s` consisting of multiple words separated by spaces, and a list of strings `elements`, identify the first substring in each word of `s` that matches any string in `elements`. Once a match is found, wrap the substring in square brackets "[ ]".

**Note:**
- The matching is case-sensitive.
- If a word contains multiple potential matches, only the first match (based on the order in `elements`) should be wrapped.
- If no substrings from `elements` are found in a word, the word remains unchanged.

**Constraints:**
- 1 <= `s.length` <= `$$10^4$$`
- `s` consists of uppercase and lowercase English letters and spaces.
- 1 <= `elements.length` <= `$$10^3$$`
- 1 <= `elements[i].length` <= `$$10^3$$`
- `elements[i]` consists of uppercase and lowercase English letters.

**Example 1:**
> **Input:** s = "Uber Eat", elements = ["be", "a"]
> **Output:** "U[be]r E[a]t"
> **Explanation:**
> - In "Uber", the substring "be" is found starting at index 1. It is wrapped to become "U[be]r".
> - In "Eat", the substring "a" is found starting at index 1. It is wrapped to become "E[a]t".

**Example 2:**
> **Input:** s = "Basketball", elements = ["Basket","ball","a"]
> **Output:** "[Basket]ball"
> **Explanation:** Since the only word "Basketball" matches the substring "Basket" at index 0, "ball" and "a" won't wrap the same word again.

**Example 3:**
> **Input:** s = "Hello World", elements = ["Hi", "Earth"]
**Output:** "Hello World"

## 推荐算法

**逐词按候选列表的优先级查找首次出现的位置**

先决定选哪个候选，再决定它在词里的位置。即使排在后面的候选更靠近词首，也不能抢先加括号。找到列表中第一个命中的候选后就结束这个词的查找，避免重复包裹。

设原文长 n，候选数 m，最长候选长 L。按朴素子串比较计，最坏时间 O(nmL)，分词和拼接空间 O(n)。

## 伪代码

```text
按空格拆分原文，保留首尾及连续空格产生的空段
逐段依次尝试列表里的候选，区分大小写
    查找当前候选在本段中最靠左的位置，找不到就试下一个
    命中时依次写出前缀、方括号包住的候选和后缀，停止查找本段
    若整个列表都没命中，写出原段
各段之间保留一个空格，返回拼接的字符串
```

## Solution

```java
import java.util.*;

class Solution {
    public String wrapSubstrings(String s, List<String> elements) {
        StringBuilder result = new StringBuilder();
        for (String word : s.split(" ", -1)) {
            boolean matched = false;
            for (String part : elements) {
                int start = word.indexOf(part);
                if (start < 0) continue;
                result.append(word, 0, start).append('[').append(part).append(']')
                      .append(word, start + part.length(), word.length());
                matched = true;
                break;
            }
            if (!matched) result.append(word);
            result.append(' ');
        }
        result.setLength(result.length() - 1);
        return result.toString();
    }
}
```

## Signature

```java
public String wrapSubstrings(String s, List<String> elements)
```

## Test cases

**Case 1**

```
Input:    s = "Uber Eat"
Input:    elements = ["be", "a"]
Expected: "U[be]r E[a]t"
```

**Case 2**

```
Input:    s = "Basketball"
Input:    elements = ["Basket", "ball", "a"]
Expected: "[Basket]ball"
```

**Case 3**

```
Input:    s = "Hello World"
Input:    elements = ["Hi", "Earth"]
Expected: "Hello World"
```

**Case 4**

```
Input:    s = "Programming Challenge"
Input:    elements = ["Pro", "Gram"]
Expected: "[Pro]gramming Challenge"
```

**Case 5**

```
Input:    s = "Apple apricot"
Input:    elements = ["ap", "Ap"]
Expected: "[Ap]ple [ap]ricot"
```

**Case 6**

```
Input:    s = "test testing tested"
Input:    elements = ["test"]
Expected: "[test] [test]ing [test]ed"
```
