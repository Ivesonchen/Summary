# Queue With Two Stacks

## Problem

只用两个栈实现先进先出的队列。支持 offer、poll、peek、size 和 isEmpty，空队列的 poll 与 peek 返回 null。

## 推荐算法

**两个栈分工，只在需要时倒序**

入栈顺序与出队顺序相反。把输入栈一次倒入输出栈，最早来的元素就会到达顶部。只在输出栈空时转移，后来的元素就不会插到早先的元素前面。

入队、出队和查询队首的均摊时间 O(1)，单次转移最坏 O(n)。空间 O(n)。

## 伪代码

```text
入队时，把新值压入输入栈
需要查看或取走队首时：
    若输出栈为空，把输入栈中的元素逐个弹出并压入输出栈
    若仍为空，说明队列中没有元素，返回空
    查看只读栈顶，出队则移除并返回栈顶
总长度等于两栈长度之和，长度为零时队列为空
```

## Solution

```java
import java.util.*;

class QueueWithTwoStacks {
    private final Deque<Integer> in = new ArrayDeque<>();
    private final Deque<Integer> out = new ArrayDeque<>();

    public void offer(int value) { in.push(value); }

    private void prepareFront() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) out.push(in.pop());
        }
    }

    public Integer poll() {
        prepareFront();
        return out.pollFirst();
    }

    public Integer peek() {
        prepareFront();
        return out.peekFirst();
    }

    public int size() { return in.size() + out.size(); }
    public boolean isEmpty() { return size() == 0; }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
