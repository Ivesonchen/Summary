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

思路：逆波兰式天生适合用栈求值。 遇到数字就压栈；遇到运算符就弹出两个操作数计算后把结果压回去。 注意顺序：先弹出的是右操作数，后弹出的是左操作数（减法和除法不满足交换律）。 扫完之后栈里只剩一个数，就是答案。

Time  O(n) Space O(n)

## Solution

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
