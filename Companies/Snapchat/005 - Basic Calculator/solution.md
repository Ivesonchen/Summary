# Basic Calculator

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | STACK |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/692cf0591abcca80b1122341/practice?questionId=692d0f861abcca80b112238f |

## Problem

*(This question is a variation of the LeetCode question [772. Basic Calculator III](https://leetcode.com/problems/basic-calculator-iii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are implementing a calculator that evaluates a mathematical expression given as a string `s`.
The expression can contain **positive** and **negative** integers, the operators addition (`'+'`), subtraction (`'-'`), multiplication (`'*'`), division (`'/'`), as well as parentheses `'('` and `')'`.

The calculator must follow these requirements:
- **Division must truncate toward zero.** For example, `"5/2"` evaluates to 2, and `"-7/3"` evaluates to `-2`.
- **Negative numbers** may appear as operands and as results, such as in `"2*(-3)"`, `"-4/2"`, or `"-(3+2)"`.
- Parentheses can be used to change the standard precedence of operations.

Return the final integer result after evaluating `s`.

**Constraints:**

- 1 ≤ `s.length` ≤ 10<sup>5</sup>
- `s` consists of digits, operators `'+'`, `'-'`, `'*'`, `'/'`, parentheses `'('`, `')'`.
- The expression in `s` is always valid.
- You cannot use any built-in library functions that directly evaluate expressions.

**Example 1:**
> **Input:** s = "10+(-2)\*3"
> **Output:** 4
> **Explanation:** According to operator precedence, multiplication is performed before addition. First, evaluate the multiplication part: (-2) * 3 = -6. Then, add the result to the remaining number: 10 + (-6) = 4

**Example 2:**
> **Input:** s = "6/(-2)"
> **Output:** -3

**Example 3:**
> **Input:** s = "-2+8/2"
> **Output:** 2

## 推荐算法

**用数值栈和运算符栈处理括号、优先级与一元负号**

开头、左括号或运算符之后还在等一个数，此时的减号表示取负，可以作用于整个括号。遇到二元运算时先结算同层不低于它的运算，就能保持乘除优先、同级从左到右。用显式栈避免深层括号耗尽递归栈。

设表达式长 n。扫描和出入栈时间 O(n)，两个栈至多保存 O(n) 项。中间值用大整数，另计各次数字转换和运算的时间，以及保留各数所需的位数空间。

## 伪代码

```text
准备两个空栈，开头处于等待操作数的状态
从左到右读取表达式
    等待操作数时，正号略过，负号记作待取负，左括号记作本层起点
    读到数字就读完整个整数，压入数值栈
    读到右括号就结算到对应的左括号，并去掉这对括号
    一个数或括号整体就绪时，依次执行紧邻的待取负操作
    读到二元运算符时，先结算同层优先级不低于它的运算，再压入新符号并等待操作数
每次结算先取右值再取左值，按左值、运算符、右值计算，除法向零截断，结果压回数值栈
结算所有剩余运算，按 int 接口返回最终整数
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

public class Solution {
    public int calculate(String s) {
        Deque<BigInteger> values = new ArrayDeque<>();
        Deque<Character> ops = new ArrayDeque<>();
        boolean expectValue = true;
        int i = 0;
        while (i < s.length()) {
            char ch = s.charAt(i++);
            if (expectValue && (ch == '-' || ch == '+')) {
                if (ch == '-') {
                    ops.push('~');
                }
                continue;
            }
            if (ch == '(') {
                ops.push(ch);
                continue;
            }
            if (Character.isDigit(ch)) {
                int start = i - 1;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    i++;
                }
                values.push(new BigInteger(s.substring(start, i)));
            } else if (ch == ')') {
                while (ops.peek() != '(') {
                    apply(values, ops.pop());
                }
                ops.pop();
            } else {
                while (!ops.isEmpty() && ops.peek() != '(' && priority(ops.peek()) >= priority(ch)) {
                    apply(values, ops.pop());
                }
                ops.push(ch);
                expectValue = true;
                continue;
            }
            while (!ops.isEmpty() && ops.peek() == '~') {
                ops.pop();
                values.push(values.pop().negate());
            }
            expectValue = false;
        }
        while (!ops.isEmpty()) {
            apply(values, ops.pop());
        }
        return values.pop().intValueExact();
    }

    private int priority(char op) {
        return op == '*' || op == '/' ? 2 : 1;
    }

    private void apply(Deque<BigInteger> values, char op) {
        BigInteger right = values.pop(), left = values.pop();
        values.push(switch (op) {
            case '+' -> left.add(right);
            case '-' -> left.subtract(right);
            case '*' -> left.multiply(right);
            case '/' -> left.divide(right);
            default -> throw new IllegalArgumentException("Unexpected operator");
        });
    }
}
```

## Signature

```java
public int calculate(String s)
```

## Test cases

**Case 1**

```
Input:    s = "10+(-2)*3"
Expected: 4
```

**Case 2**

```
Input:    s = "6/(-2)"
Expected: -3
```

**Case 3**

```
Input:    s = "-2+8/2"
Expected: 2
```

**Case 4**

```
Input:    s = "-10+3"
Expected: -7
```

**Case 5**

```
Input:    s = "2*(-5+5*2)/3+(6/2+(-8))"
Expected: -2
```

**Case 6**

```
Input:    s = "-(3+(-2-1)*4)"
Expected: 9
```

**Case 7**

```
Input:    s = "2*(-3)+4"
Expected: -2
```

**Case 8**

```
Input:    s = "(1+(4+5+2)-3)+(6+(-8))"
Expected: 7
```
