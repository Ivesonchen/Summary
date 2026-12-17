# Stack With Two Queues

## Problem

用两个先进先出的队列实现后进先出的栈。支持 push、pop、top 和 isEmpty。栈为空时 pop 与 top 返回 null。

## 推荐算法

**压栈时重排队列，让最新元素排在最前**

队列只能从队头取元素。每次压栈时，先把新值放入空队列，再把旧队列整体接在其后。这样新值成为队头，旧元素之间的次序不变，读取和弹出都很直接。

压栈时间 O(n)，其余操作时间 O(1)，空间 O(n)。

## 伪代码

```text
准备主队列和空的辅助队列，主队列的头代表栈顶
压入 x 时：
    先把 x 放入辅助队列
    再按出队顺序，把主队列的所有旧元素接到 x 后面
    交换两个队列的角色
弹出时取走主队头，查看时只读主队头，判空只看主队列
```

## Solution

```java
import java.util.*;

class StackWithTwoQueues {
    private Queue<Integer> active = new LinkedList<>();
    private Queue<Integer> spare = new LinkedList<>();

    public void push(int value) {
        spare.offer(value);
        while (!active.isEmpty()) spare.offer(active.remove());
        Queue<Integer> old = active;
        active = spare;
        spare = old;
    }

    public Integer pop() { return active.poll(); }
    public Integer top() { return active.peek(); }
    public boolean isEmpty() { return active.isEmpty(); }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
