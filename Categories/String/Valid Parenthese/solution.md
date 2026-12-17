# Valid Parenthese

| Field | Value |
| --- | --- |
| Category | String |
| Group | 2 - Medium |

## Problem

```text
Given a string containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.
```

The brackets must close in the correct order.

**Examples**

```text
"()" and "()[]{}", "[{()}()]" are all valid but "(]" and "([)]" are not.
```

## 推荐算法

**遇到左括号就把期望的右括号压栈**

最后打开的括号必须最先闭合。栈顶直接存下一次允许出现的右括号，读到右括号时只需与栈顶比较。即使每类括号的数量相同，交叉闭合也会在第一次顺序不符时被发现。

串长为 n，最大嵌套深度为 h。时间 O(n)，额外空间 O(h + 1)，最坏为 O(n)。

## 伪代码

```text
若输入为 null，返回真
准备一个空栈
依次读取每个括号：
    若是左括号，把与它配对的右括号压栈
    若是右括号，栈空或弹出的括号与它不同就返回假
返回栈是否为空
```

## Solution

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public boolean isValid(String s) {
        if (s == null) return true;
        Deque<Character> expected = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') expected.push(')');
            else if (c == '[') expected.push(']');
            else if (c == '{') expected.push('}');
            else if (expected.isEmpty() || expected.pop() != c) return false;
        }
        return expected.isEmpty();
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public boolean isValid(String s) {
        if(s == null || s.length() == 0) return true;
        //  把相反的符号入栈  然后依次pop
        Stack<Character> stack = new Stack<>();
        
        for(Character ch : s.toCharArray()){
            if (ch == '(') {
                stack.push(')');
            } else if (ch == '{') {
                stack.push('}');
            } else if (ch == '[') {
                stack.push(']');
            } else {
                if(stack.isEmpty() || stack.pop() != ch){
                    return false;
                }
            }
        }
        return stack.isEmpty(); //如果到最后还是不为空 也是不能通过的
    }
}
```
