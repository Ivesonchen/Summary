# Nested String with Brackets Parsing

| Field | Value |
| --- | --- |
| Company | Figma |
| Difficulty | EASY |
| Topics | STACK |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/figma/coding-questions/69d1807617b72775cc49c007/practice?questionId=69d1807e17b72775cc49c008 |

## Problem

*This question is a variation of the LeetCode question [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A text `s` string may contain parentheses, commas, and lowercase letters. A string is considered **well-formed** when:
- every opening parenthesis has a matching closing parenthesis,
- every closing parenthesis has a matching opening parenthesis,
- the parentheses are **properly nested**,
- no prefix of the string contains more closing parentheses than opening parentheses.

Return `true` if the parentheses in `s` are well-formed, otherwise, return `false`.

**Constraints:**
- The length of `s` is between 1 and `$$10^4$$`.
- `s` contains only `'('`, `')'`, `','`, and lowercase English letters

**Example 1:**
> **Input:** s = "(a,b,c)"
> **Output:** true
> **Explanation:** The string contains one valid pair of parentheses, and the opening parenthesis is closed in the correct order.

**Example 2:**
> **Input:** s = "(a)"
> **Output:** true

**Example 3:**
> **Input:** s = "(((a)b)c)"
> **Output:** true

## 推荐算法

**用一个计数器记录尚未闭合的左括号数**

只有圆括号一种类型，无须保存每个左括号的位置。若某个前缀中右括号更多，多出的右括号就没有先前的左括号可配。即使总数相等也不能补救，必须当场判错。

设文本有 n 个字符。一次扫描时间 O(n)，只需一个计数器，额外空间 O(1)。

## 伪代码

```text
把未闭合数设为零
从左到右读取字符
    遇到左括号就加一，遇到右括号就减一，字母和逗号不影响计数
    若计数变成负数，立即返回假
扫描结束时，仅在计数为零时返回真
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public boolean isWellFormed(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                count++;
            } else if (c == ')') {
                count--;
                if (count < 0) {
                    return false;
                }
            }
        }

        return count == 0;
    }
}
```

## Signature

```java
public boolean isWellFormed(String s)
```

## Test cases

**Case 1**

```
Input:    s = "(a,b,c)"
Expected: true
```

**Case 2**

```
Input:    s = "(a)"
Expected: true
```

**Case 3**

```
Input:    s = "(((a)b)c)"
Expected: true
```

**Case 4**

```
Input:    s = "(a)(b)(c)"
Expected: true
```

**Case 5**

```
Input:    s = "(a,b,c"
Expected: false
```

**Case 6**

```
Input:    s = ")(a)"
Expected: false
```

**Case 7**

```
Input:    s = "abc"
Expected: true
```

**Case 8**

```
Input:    s = "(a,())(b,c))"
Expected: false
```
