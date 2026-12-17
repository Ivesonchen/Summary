# StackSorting

| Field | Value |
| --- | --- |
| Category | Homeless |

## Problem

Given a stack, sort it in non-decreasing order

## 推荐算法

**用辅助栈做插入排序**

目标是让原栈每次弹出的值从小到大。先让辅助栈从底到顶递增。插入新值之前，把比它大的值移回原栈让出位置。最后整栈倒回来，最小值就位于原栈顶。

最坏时间 O(n²)，辅助栈空间 O(n)。

## 伪代码

```text
准备一个空辅助栈，栈顶保存已排部分的最大值
只要原栈还有元素：
    弹出一个待插入的值 x
    把辅助栈顶所有大于 x 的元素逐个移回原栈
    将 x 放在辅助栈顶
把辅助栈全部倒回原栈，使原栈从顶到底非递减
```

## Solution

```java
import java.util.*;

class Solution {
    public static void stackSorting(Stack<Integer> stack) {
        Stack<Integer> sorted = new Stack<>();
        while (!stack.empty()) {
            int x = stack.pop();
            while (!sorted.empty() && sorted.peek() > x) {
                stack.push(sorted.pop());
            }
            sorted.push(x);
        }
        while (!sorted.empty()) stack.push(sorted.pop());
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public static void stackSorting(Stack<Integer> stack) {
 Stack<Integer> t = new Stack<>();
  while(!stack.isEmpty()) {
        int item = stack.pop();
        while(!t.isEmpty() && t.peek() > item) stack.push(t.pop());
        t.push(item);   
  }   
  while(!t.isEmpty()) stack.push(t.pop());
}
```
