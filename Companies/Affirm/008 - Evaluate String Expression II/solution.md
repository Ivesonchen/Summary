# Evaluate String Expression II

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/678d3ddc8c349080cddc5f5d/practice?questionId=678d3e738c349080cddc5f5e |

## Problem

*(This question is a variation of the LeetCode question [224. Basic Calculator](https://leetcode.com/problems/basic-calculator/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a string that represents a mathematical expression composed of spaces, numbers, and parentheses `"(
` and `")"`, and the operations `"add"` and `"mul"`. Evaluate the expression and compute the expression result.

The expression follows these rules:
- The input expression is always valid and consists only of numbers, `"("`, `")"`, `"add"`, `"mul"`, and space.
- An expression can be enclosed in parentheses and start with an operation (`"add"` or `"mul"`), followed by one or more sub-expressions separated by spaces.
- `"add"` denotes the addition of all subsequent sub-expressions.
- `"mul"` denotes multiplication of all subsequent sub-expressions.

**Constraints:**
- All numbers are non-negative integers;
- The operations are either `"add"` or `"mul"`.

**Example 1:**
> **Input:** expr = "( add 1 2 ( mul 3 4 5 ) 6 )"
**Output:** 69
**Explanation:** It computes 1 + 2 + (3 * 4 * 5) + 6 = 69

**Example 2:**
> **Input:** expr = "( mul ( add 1 2 ) ( mul 3 4 ) ( add 5 6 ) )"
**Output:** 396

**Example 3:**
> **Input:** expr = "( mul ( mul 2 3 ) ( add 1 ( mul 4 5 ) ) )"
**Output:** 126

## 推荐算法

**递归解析一个完整表达式，子式只向上交回一个数**

数字可以直接求值，括号里则可能再套括号。让每层只负责读完自己的表达式，子层返回后游标自然停在下一个操作数。加法从 0 开始，乘法从 1 开始，无需预先知道这一层有几个数。

表达式长 n、嵌套深度 h。时间 O(n)，分词空间 O(n)，递归栈空间 O(h)。

## 伪代码

```text
把括号与数字分开，建立从左到右只前进的读词游标
求一个表达式时先读一个词：
    若它是数字，直接返回数值
    若它是左括号，再读操作名，并初始化该运算的累积值
    遇到配对的右括号前，反复递归求出下一项并累加或累乘
    读过右括号，返回本层累积值
最外层的返回值就是整个表达式的结果
```

## Solution

```java
import java.util.*;

class Solution {
    public int evalStrExpression(String expr) {
        String spaced = expr.replace("(", " ( ").replace(")", " ) ").trim();
        Deque<String> tokens = new ArrayDeque<>(Arrays.asList(spaced.split("\\s+")));
        return evaluate(tokens);
    }

    private int evaluate(Deque<String> tokens) {
        String token = tokens.removeFirst();
        if (!token.equals("(")) return Integer.parseInt(token);
        boolean add = tokens.removeFirst().equals("add");
        int total = add ? 0 : 1;
        while (!")".equals(tokens.getFirst())) {
            int value = evaluate(tokens);
            total = add ? total + value : total * value;
        }
        tokens.removeFirst();
        return total;
    }
}
```

## Signature

```java
public int evalStrExpression(String expr)
```

## Test cases

**Case 1**

```
Input:    expr = "( add 1 2 ( mul 3 4 5 ) 6 )"
Expected: 69
```

**Case 2**

```
Input:    expr = "( mul ( add 1 2 ) ( mul 3 4 ) ( add 5 6 ) )"
Expected: 396
```

**Case 3**

```
Input:    expr = "( mul ( mul 2 3 ) ( add 1 ( mul 4 5 ) ) )"
Expected: 126
```

**Case 4**

```
Input:    expr = "(add 1 1 1)"
Expected: 3
```

**Case 5**

```
Input:    expr = "( add ( add 1 ( mul 2 3 ) ) ( mul ( add 4 5 ) ( add 6 7 ) ) )"
Expected: 124
```
