# Evaluate Reverse Polish Notation

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

Evaluate an arithmetic expression in Reverse Polish Notation (postfix). Valid operators are "+", "-", "*", "/". Division truncates toward zero.

```text
Example: ["2","1","+","3","*"] -> 9   ((2 + 1) * 3)
         ["4","13","5","/","+"] -> 6  (4 + (13 / 5))
```

## 推荐算法

**用栈保存尚未合并的表达式结果**

后缀表达式把运算符写在两个操作数之后。遇到运算符时，最近算出的两项就是它需要的输入。先弹出的是右操作数，顺序颠倒会算错减法和除法。完整匹配运算符，才能把负数识别为数字。

设输入共 L 个字符、n 个记号。时间 O(L)，栈空间 O(n)。

## 伪代码

```text
准备空栈，按给定顺序读取记号
    如果是整数，把它压栈，继续读取
    如果是运算符，先弹出右操作数，再弹出左操作数
    计算「左 操作符 右」，除法向零取整
    将计算结果压回栈顶，作为后续运算的一个数
返回最后留在栈里的数
```

## Solution

```java
import java.util.*;

class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> values = new ArrayDeque<>();
        for (String token : tokens) {
            if (token.length() != 1 || "+-*/".indexOf(token.charAt(0)) < 0) {
                values.push(Integer.parseInt(token));
                continue;
            }
            int right = values.pop(), left = values.pop();
            int result = switch (token) {
                case "+" -> left + right;
                case "-" -> left - right;
                case "*" -> left * right;
                case "/" -> left / right;
                default -> throw new IllegalArgumentException(token);
            };
            values.push(result);
        }
        return values.pop();
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：逆波兰式天生适合用栈求值。 遇到数字就压栈；遇到运算符就弹出两个操作数计算后把结果压回去。 注意顺序：先弹出的是右操作数，后弹出的是左操作数（减法和除法不满足交换律）。 扫完之后栈里只剩一个数，就是答案。

Time  O(n) Space O(n)

### 原始代码（仅供对照）

```java
public class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> operandStack = new ArrayDeque<>();

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int rightOperand = operandStack.pop();
                int leftOperand = operandStack.pop();

                switch (token) {
                    case "+": operandStack.push(leftOperand + rightOperand); break;
                    case "-": operandStack.push(leftOperand - rightOperand); break;
                    case "*": operandStack.push(leftOperand * rightOperand); break;
                    default:  operandStack.push(leftOperand / rightOperand); break;
                }
            } else {
                operandStack.push(Integer.parseInt(token));
            }
        }

        return operandStack.pop();
    }
}
```
