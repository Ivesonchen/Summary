# Longest Valid Parentheses

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | HARD |
| Topics | STACK |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/6789bea411318cc872dd83ed/practice?questionId=6789c01711318cc872dd83ee |

## Problem

Given a string containing three types of brackets: curly brackets `{}`, square brackets `[]`, and parentheses `()`. The nesting rules are as follows:

- `{}` can contain `{}`, `[]` and `()`.
- `[]` can contain `[]` and `()`.
- `()` can only contain `()`.

Determine the length of the **longest** valid substring that adheres to these nesting rules.

**Constraints:**
- The input string consists only of the characters `{`, `}`, `[`, `]`, `(`, and `)`.
- The length of the input string is between 1 and 10<sup>5</sup>.

**Example 1:**
> **Input:** input = "[[[**{(())}**]"
**Output:** 6
**Explanation:** The longest valid substring is "{(())}", which has a length of 6.

**Example 2:**
> **Input:** input = "[[**{}\[\]**([{}])"
**Output:** 4

**Example 3:**
> **Input:** input = "))[[{{"
**Output:** 0

## 推荐算法

**用带嵌套等级的下标栈维护最长合法后缀**

花括号、方括号、圆括号的包容等级依次降低，内层级别不能更高。遇到违规的左括号时，旧栈顶不能再作为合法外层，但它后面已配好的片段仍可与新片段相接。错配的右括号则必须完全跳过。

字符串长度 n。每个括号最多入栈、离栈各一次，时间 O(n)，栈空间 O(n)。

## 伪代码

```text
将花、方、圆三类括号的等级设为 3、2、1，候选起点和最长长度均设为 0
从左到右处理下标 i 的括号
    若为左括号
        若它的等级高于栈顶，把候选起点移到旧栈顶下标后一位，再清栈
        将该左括号的下标和等级压栈
    若为右括号且栈为空或类型不配，清栈并把候选起点移到 i + 1
    若右括号与栈顶配对，弹出栈顶
        若栈空，合法后缀从候选起点开始，否则从新栈顶下标后一位开始
        用这个后缀到 i 的长度更新最长值
返回最长合法子串长度
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int getMaxValidLength(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        Map<Character, Integer> bracketWeights = new HashMap<>();
        bracketWeights.put('{', 3);
        bracketWeights.put('[', 2);
        bracketWeights.put('(', 1);
        bracketWeights.put('}', -3);
        bracketWeights.put(']', -2);
        bracketWeights.put(')', -1);

        int maxValidLength = 0, start = 0;
        Stack<int[]> stack = new Stack<>(); // Store the [index, weight] pair of opening brackets

        for (int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);
            int currentWeight = bracketWeights.getOrDefault(currentChar, 0);

            if (currentWeight < 0) {
                // Check if the stack is not empty and the top of the stack has a matching opening bracket
                if (!stack.isEmpty() && stack.peek()[1] == -currentWeight) {
                    stack.pop();

                    if (stack.isEmpty()) {
                        maxValidLength = Math.max(maxValidLength, i - start + 1);
                    } else {
                        maxValidLength = Math.max(maxValidLength, i - stack.peek()[0]);
                    }
                } else {
                    // If there's a mismatch or stack is empty, reset the stack and move the start to the next character
                    stack.clear();
                    start = i + 1;
                }
            } else if (currentWeight > 0) {
                if (!stack.isEmpty() && stack.peek()[1] < currentWeight) {
                    // Invalid nesting detected, so restart right after the conflicting opening bracket.
                    start = stack.peek()[0] + 1;
                    stack.clear();
                }
                stack.push(new int[] {i, currentWeight});
            }
        }

        return maxValidLength;
    }
}
```

## Signature

```java
public int getMaxValidLength(String input)
```

## Test cases

**Case 1**

```
Input:    input = "[[[{(())}]"
Expected: 6
```

**Case 2**

```
Input:    input = "[[{}[]([{}])"
Expected: 4
```

**Case 3**

```
Input:    input = "))[[{{"
Expected: 0
```

**Case 4**

```
Input:    input = "[{}{()}))"
Expected: 6
```

**Case 5**

```
Input:    input = "()[]{}[][({]"
Expected: 8
```

**Case 6**

```
Input:    input = "({[]})"
Expected: 4
```

**Case 7**

```
Input:    input = "(()[])"
Expected: 4
```
