# Prefix to Postfix

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | EASY |
| Topics | STACK |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/678069276fee41e51af73ddd/practice?questionId=67806bd26fee41e51af73dde |

## Problem

Given a string prefix expression, convert it to the corresponding postfix expression.
- A **prefix expression** is one where the operator precedes its operands. For example, "*+AB-CD" corresponds to the infix expression "(A+B) * (C-D)".
- A **postfix expression** is one where the operator follows its operands. For example, "AB+CD-*" corresponds to the same infix expression "(A+B) * (C-D)".

Assume the input only contains single-digit numbers, single uppercase letters, and operators (`+`, `-`, `*`, `/`). The input will always be a valid prefix expression.

**Constraints:**
- The length of the prefix expression will be between 1 and 100.
- The expression contains only single-digit numbers, uppercase letters, and the operators `+`, `-`, `*`, `/`.

**Example 1:**
> **Input:** "+12"
**Output:** "12+"
**Explanation:** The prefix expression "+12" equals to infix expression "1+2", which can be converted to the postfix expression "12+".

**Example 2:**
> **Input:** "-\*345"
**Output:** "34\*5-"
**Explanation:** The prefix expression "-\*345" equals to infix expression "3\*4-5", which can be converted to the postfix expression "34\*5-".

**Example 3:**
> **Input:** "\*+AB-CD"
**Output:** "AB+CD-\*"
**Explanation:** The prefix expression "\*+AB-CD" equals to infix expression "(A+B)\*(C-D)", which can be converted to the postfix expression "AB+CD-\*".

## 推荐算法

**从右向左扫描，把完整子表达式压入栈**

前缀表达式的运算符写在两个操作数前面。反向扫描后，遇到运算符时两个操作数都已经转成了后缀片段。先弹出的是左操作数，减法和除法尤其不能颠倒。

输入长 n。片段拼接需要复制字符，深度偏斜时最坏时间 O(n²)，同时保存的片段与逆序串共占 O(n) 空间。

## 伪代码

```text
把前缀表达式倒过来读，准备空栈
遇到字母或数字，把它作为一个完整片段入栈
遇到二元运算符：
    先弹出左片段，再弹出右片段
    按「左片段、右片段、运算符」拼接，把新片段压回去
读完后返回栈里唯一的片段
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String prefixToPostfix(String prefix) {
        Stack<String> stack = new Stack<>();
        prefix = new StringBuilder(prefix).reverse().toString();
        for (int i = 0; i < prefix.length(); i++) {
            char ch = prefix.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                stack.push(String.valueOf(ch));
            } else {
                String a = stack.pop();
                String b = stack.pop();
                stack.push(a + b + ch);
            }
        }
        return stack.pop();
    }
}
```

## Signature

```java
public String prefixToPostfix(String prefix)
```

## Test cases

**Case 1**

```
Input:    prefix = "+12"
Expected: "12+"
```

**Case 2**

```
Input:    prefix = "-*345"
Expected: "34*5-"
```

**Case 3**

```
Input:    prefix = "*+AB-CD"
Expected: "AB+CD-*"
```

**Case 4**

```
Input:    prefix = "*-+6789"
Expected: "67+8-9*"
```

**Case 5**

```
Input:    prefix = "+*-/12345"
Expected: "12/3-4*5+"
```
