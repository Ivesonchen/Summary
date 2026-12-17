# Evaluate String Expression

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | STACK |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/67872156e20f8f324213c296/practice?questionId=67872240e20f8f324213c297 |

## Problem

*(This question is a variation of the LeetCode question [224. Basic Calculator](https://leetcode.com/problems/basic-calculator/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Implement a function to evaluate a string expression containing nested `"add"` and `"sub"` functions. The `"add"` function adds its arguments, while the `"sub"` function subtracts the second argument from the first. Parse the expression and compute the correct integer result.

Note that the expression may include negative integers and spaces.

**Constraints:**
- The input expression consists of only `"add"`, `"sub"` functions, integers, parentheses `"()"`, commas `","`, and spaces.
- The expression is always valid.
- The numbers in the expression are all integers and in the range of [-10<sup>5</sup>, 10<sup>5</sup>].

**Example 1:**
> **Input:** "add(add(1,3), sub(1,3))"
**Output:** 2
**Explanation:** It computes (1 + 3) + (1 - 3) = 2.

**Example 2:**
> **Input:** "sub(1,3)"
**Output:** -2

**Example 3:**
> **Input:** "add(-1, 3)"
**Output:** 2

## 推荐算法

**用栈在右括号处计算最内层的加减函数**

遇到右括号时，内层函数都已经变成一个数。找到配对的左括号和它前面的函数名，就能算出这一层。减法不能交换参数，出栈时先拿到的是第二个数，应当用第一个数减去它。

表达式长 n。按整数运算为常数时间计，每个词元只入栈和出栈常数次，时间 O(n)，栈空间 O(n)。

## 伪代码

```text
从左到右读表达式，忽略空白和逗号
    把连续字母读成函数名，把负号和紧随的数字读成带符号整数
    函数名、整数和左括号依次入栈
    遇到右括号时，取出直到最近左括号为止的参数，并取出函数名
        用临时栈恢复参数顺序，add 求和，二元 sub 用第一项减第二项
        将本次计算的结果压回原栈，供外层使用
读完后返回栈中最后一个整数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int evaluate(String expression) {
        Stack<String> stack = new Stack<>();
        int i = 0;
        int n = expression.length();

        while (i < n) {
            char c = expression.charAt(i);

            if (Character.isWhitespace(c) || c == ',') {
                // Skip spaces and commas
                i++;
            } else if (Character.isLetter(c)) {
                // Parse function name
                StringBuilder sb = new StringBuilder();
                while (i < n && Character.isLetter(expression.charAt(i))) {
                    sb.append(expression.charAt(i));
                    i++;
                }
                stack.push(sb.toString());
            } else if (c == '(') {
                stack.push("(");
                i++;
            } else if (c == ')') {
                // Pop arguments and function, compute result, push back to stack
                Stack<String> tempStack = new Stack<>();
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    tempStack.push(stack.pop());
                }
                // Pop the '('
                if (!stack.isEmpty() && stack.peek().equals("(")) {
                    stack.pop();
                }

                // Get the function name
                String function = "";
                if (!stack.isEmpty()) {
                    function = stack.pop();
                }

                // Collect arguments
                Stack<Integer> args = new Stack<>();
                while (!tempStack.isEmpty()) {
                    args.push(Integer.parseInt(tempStack.pop()));
                }

                int result = 0;
                if (function.equals("add")) {
                    result = 0;
                    while (!args.isEmpty()) {
                        result += args.pop();
                    }
                } else if (function.equals("sub")) {
                    if (!args.isEmpty()) {
                        result -= args.pop();
                        while (!args.isEmpty()) {
                            result += args.pop();
                        }
                    }
                }
                // Push the result back to the stack
                stack.push(String.valueOf(result));
                i++;
            } else if (Character.isDigit(c) || c == '-') {
                // Parse number (handle negative numbers)
                StringBuilder sb = new StringBuilder();
                if (c == '-') {
                    sb.append(c);
                    i++;
                }
                while (i < n && Character.isDigit(expression.charAt(i))) {
                    sb.append(expression.charAt(i));
                    i++;
                }
                stack.push(sb.toString());
            } else {
                // Invalid character, skip
                i++;
            }
        }

        // The final result should be on the top of the stack
        return Integer.parseInt(stack.pop());
    }
}
```

## Signature

```java
public int evaluate(String expression)
```

## Test cases

**Case 1**

```
Input:    expression = "add(add(1,3), sub(1,3))"
Expected: 2
```

**Case 2**

```
Input:    expression = "sub(1,3)"
Expected: -2
```

**Case 3**

```
Input:    expression = "add(-1, 3)"
Expected: 2
```

**Case 4**

```
Input:    expression = "sub(add(5, sub(-2, -3)), add(-1,4))"
Expected: 3
```

**Case 5**

```
Input:    expression = " add(  add( -10 , sub(20, 5) ), sub( -5, add(3,2) ) ) "
Expected: -5
```
