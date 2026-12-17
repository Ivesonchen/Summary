# MinStack

## Problem

实现支持压栈、弹栈、读取栈顶和查询最小值的栈。弹栈和查询时保证栈非空。

## 推荐算法

**把当前最小值随元素一起压栈**

弹出最小值以后，怎样立刻知道之前的最小值？每层保存两个数：新元素本身，以及从栈底到这一层的最小值。弹出一层时，旧答案自动回到栈顶，重复的最小值也不会丢失。

各操作时间 O(1)，存放 n 层的空间 O(n)。

## 伪代码

```text
开始时栈为空，每一层保存「当前值，至此为止的最小值」
压入 x：
    若是第一层，最小值就是 x
    否则取 x 与上一层最小值中较小的一个
    把 x 和刚算出的最小值一起压入
弹出时移除整层；查询时从栈顶读取所需的那一项
```

## Solution

```java
import java.util.*;

class MinStack {
    private record Entry(int value, int minimum) {}
    private final Deque<Entry> stack = new LinkedList<>();

    public void push(int val) {
        int minimum = stack.isEmpty() ? val : Math.min(val, stack.getFirst().minimum());
        stack.push(new Entry(val, minimum));
    }

    public void pop() {
        stack.pop();
    }

    public int top() {
        return stack.getFirst().value();
    }

    public int getMin() {
        return stack.getFirst().minimum();
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
