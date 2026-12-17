# Simplify Expression

| Field | Value |
| --- | --- |
| Company | Oracle |
| Difficulty | HARD |
| Topics | RECURSION, STRING |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/oracle/coding-questions/677b078878175fce2ecdfc0d/practice?questionId=677b092f78175fce2ecdfc0e |

## Problem

Given an algebraic expression containing variables, parentheses, addition (`"+"`), and subtraction (`"-"`) operators, simplify the expression by removing all unnecessary parentheses and correctly adjusting the signs of the terms. The simplified expression should maintain the correct order of operations and accurately represent the original expression's value.

**Constraints:**
- 1 <= `expression.length` <= `$$10^5$$`
- The expression consists of lowercase English letters, `"+"`, `"-"`, `"("`, `")"`, and no other characters.

**Example 1:**
> **Input:** "a-(b+c)"
> **Output:** "a-b-c"
> **Explanation:** Removing the parentheses and distributing the negative sign results in "a-b-c".

**Example 2:**
> **Input:** "a-(-b-c)"
**Output:** "a+b+c"

**Example 3:**
> **Input:** "(x+y)-z"
**Output:** "x+y-z"

## 推荐算法

**用符号栈展开括号，按首次出现顺序合并同类项**

一个变量的实际符号由括号外有多少次取反和变量前的正负号共同决定。两次取反互相抵消。栈顶只需记录当前是否要整体取反，再把每次出现的贡献加到变量的系数上。

表达式长 n，最大嵌套深度 h，不同变量数 d 至多为 26。时间 O(n)，辅助空间 O(h + d)，另需保存结果字符串。

## 伪代码

```text
栈底设为不取反，当前符号设为正，准备按插入顺序保存系数的表
从左到右读入表达式
    遇到加减号，记为下一项的符号
    遇到左括号，若前面是减号就把栈顶取反后压栈，否则复制栈顶，再重置符号为正
    遇到右括号，弹出本层符号环境
    遇到变量，若当前为负和栈顶取反只有一个成立，系数减一，否则加一，然后重置符号
按变量首次出现顺序输出非零项，省略首项的正号和绝对值为 1 的系数数字
若所有项都抵消，返回字符串「0」
```

## Solution

```java
import java.util.*;
import java.math.*;

public class Solution {
    public String simplifyExpression(String expr) {
        // Stack to track sign contexts:
        //   false -> no flip (like "+"),
        //   true  -> flipped (like "-").
        Deque<Boolean> stack = new ArrayDeque<>();
        stack.push(false);  // start in a "no flip" context

        // Map from variable -> accumulated integer coefficient
        // Use a LinkedHashMap if you want to preserve first appearance order of variables.
        Map<Character, Integer> coeffMap = new LinkedHashMap<>();

        // Keep track of the last operator we saw; default is '+' for the very first term
        char currentSign = '+';

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (isVariable(c)) {
                // Determine effective sign:
                //   if stack.top() == true, we flip signs
                //   XOR with (currentSign == '-')
                //   => if exactly one is true => negative; else => positive
                boolean flippedContext = stack.peek();
                boolean isMinus = (currentSign == '-');
                boolean effectiveMinus = (flippedContext ^ isMinus);

                int coeff = effectiveMinus ? -1 : +1;
                coeffMap.put(c, coeffMap.getOrDefault(c, 0) + coeff);

                // Reset to '+' after using it
                currentSign = '+';

            } else if (c == '+' || c == '-') {
                // Update the currentSign
                currentSign = c;

            } else if (c == '(') {
                // If we're about to enter parentheses under a '-', flip the context
                if (currentSign == '-') {
                    stack.push(!stack.peek());
                } else {
                    // currentSign == '+'
                    stack.push(stack.peek());
                }
                // Reset sign after encountering '('
                currentSign = '+';

            } else if (c == ')') {
                // Leaving the parenthesis, pop the context
                stack.pop();
            }
            // Ignore any other characters (by the problem statement, none should appear)
        }

        // Build the final simplified expression from the accumulated coefficients
        StringBuilder sb = new StringBuilder();
        boolean firstTerm = true;
        for (Map.Entry<Character, Integer> entry : coeffMap.entrySet()) {
            char var = entry.getKey();
            int coeff = entry.getValue();
            if (coeff == 0) {
                continue; // skip terms that canceled out
            }

            if (firstTerm) {
                // For the very first nonzero term, handle sign carefully
                if (coeff == -1) {
                    sb.append('-').append(var);
                } else if (coeff == 1) {
                    sb.append(var);
                } else {
                    // e.g., +2, +3, etc.
                    sb.append(coeff).append(var);
                }
                firstTerm = false;
            } else {
                // Subsequent terms
                if (coeff == 1) {
                    sb.append('+').append(var);
                } else if (coeff == -1) {
                    sb.append('-').append(var);
                } else if (coeff > 1) {
                    sb.append('+').append(coeff).append(var);
                } else { // coeff < -1
                    // e.g. -2, -3, etc.
                    sb.append(coeff).append(var);
                }
            }
        }

        // If everything canceled out, return "0" or an empty string depending on your preference
        if (sb.length() == 0) {
            return "0";
        }

        return sb.toString();
    }

    private boolean isVariable(char c) {
        return (c >= 'a' && c <= 'z');
    }
}
```

## Signature

```java
public String simplifyExpression(String expr)
```

## Test cases

**Case 1**

```
Input:    expr = "a-(b+c)"
Expected: "a-b-c"
```

**Case 2**

```
Input:    expr = "a-(-b-c)"
Expected: "a+b+c"
```

**Case 3**

```
Input:    expr = "(x+y)-z"
Expected: "x+y-z"
```

**Case 4**

```
Input:    expr = "-a-(-b-c)"
Expected: "-a+b+c"
```

**Case 5**

```
Input:    expr = "x-(y-(z-(a+b)))"
Expected: "x-y+z-a-b"
```
