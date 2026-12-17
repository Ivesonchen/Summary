# Longest Valid Parentheses

| Field | Value |
| --- | --- |
| Category | String |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/longest-valid-parentheses/solution/> |

## Problem

Given a string containing just the characters '(' and ')', find the length of the longest valid (well-formed) parentheses substring.

**Example**

- ")()())", where the longest valid parentheses substring is "()()", which has length = 4.

## 推荐算法

**用下标栈记录不能跨过的边界**

栈底是最近一个无法配对的右括号位置，初始为 −1。它上面是未配对的左括号位置。一个右括号配对后，新的栈顶就是当前合法子串左边紧邻的下标。用两个下标相减，既能合并相邻的合法段，又不会跨过失配位置。

串长为 n。每个下标至多进栈和出栈各一次，时间 O(n)，额外空间 O(n)。

## 伪代码

```text
把边界 −1 压栈，最长长度 ← 0
从左到右检查每个位置 i：
    若为左括号，压入 i，继续下一轮
    若为右括号，先弹出一个下标
    若栈已空，说明没有左括号可配，把 i 压栈作为新边界
    否则用 i − 当前栈顶更新最长长度
返回最长长度
```

## Solution

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int longestValidParentheses(String input) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        int best = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '(') {
                stack.push(i);
                continue;
            }
            stack.pop();
            if (stack.isEmpty()) stack.push(i);
            else best = Math.max(best, i - stack.peek());
        }
        return best;
    }
}
```

## 原有笔记与解法

### 原始笔记

start 用来处理 stack 为空时 左挡板的值

### 原始代码（仅供对照）

```java
public class Solution {
    public int longestValidParentheses(String input) {
      // Write your solution here
  
      Stack<Integer> stack = new Stack<>();
  
      int maxLen = 0, start = -1;
  
        for(int i = 0; i < input.length(); i++){
            if (input.charAt(i) == '(') {
                stack.push(i);
            } else {
                if (stack.isEmpty()) {
                    //  leading ')' 右括号  只有出现不匹配的右括号的时候 start 才更新
                    start = i;
                } else {
                    stack.pop();
        
                    if(stack.isEmpty()){
                        maxLen = Math.max(maxLen, i - start);
                    } else {
                        maxLen = Math.max(maxLen, i - stack.peek());
                    }
                }
            }
        }
      
      return maxLen;
    }
}

  //Dynamic Programming, One Pass
// Longest Valid Parenthese
// 两遍扫描，时间复杂度O(n)，空间复杂度O(1)
class Solution {
    public int longestValidParentheses(final String s) {
        int result = 0, depth = 0, start = -1;
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == '(') {
                ++depth;
            } else {
                --depth;
                if (depth < 0) {
                    start = i;
                    depth = 0;
                } else if (depth == 0) {
                    result = Math.max(result, i - start);
                }
            }
        }

        depth = 0;
        start = s.length();
        for (int i = s.length() - 1; i >= 0; --i) {
            if (s.charAt(i) == ')') {
                ++depth;
            } else {
                --depth;
                if (depth < 0) {
                    start = i;
                    depth = 0;
                } else if (depth == 0) {
                    result = Math.max(result, start - i);
                }
            }
        }
        return result;
    }
}
```
