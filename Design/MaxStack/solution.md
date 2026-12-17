# MaxStack

## Problem

实现 MaxStack。top 读取最后压入的值，peekMax 和原接口 peek 读取最大值，popMax 删除最靠近栈顶的最大值。查询和删除时栈非空。

## 推荐算法

**双向链表保存栈序，有序映射定位最大值**

普通弹栈找最近压入的元素，删除最大值则要跳到栈中间。用链表记录压栈顺序，再用按数值排序的索引保存每个值对应的节点栈。最大键下最上面的节点，就是离栈顶最近的最大值。

有 d 种不同值时，top 时间 O(1)，其余操作时间 O(log(d + 1))，空间 O(n)。

## 伪代码

```text
用两个哨兵标出栈底与栈顶；另建「数值 → 该值的节点栈」有序表
压入 x：把新节点插到栈顶，并压入 x 对应的节点栈
查栈顶时读取尾哨兵之前的值，查最大值时读取有序表的最大键
普通弹出选栈顶的值，弹出最大值则选最大键
对选中的值：
    取走它的节点栈中最新的节点，空桶从索引中移除
    让这个节点的前后邻居直接相连，返回被删的值
```

## Solution

```java
import java.util.*;

class MaxStack {
    private static class Node {
        final int value;
        Node prev, next;
        Node(int value) { this.value = value; }
    }

    private final Node first = new Node(0), last = new Node(0);
    private final TreeMap<Integer, Deque<Node>> byValue = new TreeMap<>();

    public MaxStack() {
        first.next = last;
        last.prev = first;
    }

    public void push(int x) {
        Node node = new Node(x);
        node.prev = last.prev;
        node.next = last;
        last.prev.next = node;
        last.prev = node;
        byValue.computeIfAbsent(x, key -> new LinkedList<>()).push(node);
    }

    public int top() { return last.prev.value; }
    public int peekMax() { return byValue.lastKey(); }
    public int peek() { return peekMax(); }
    public int pop() { return removeLast(top()); }
    public int popMax() { return removeLast(peekMax()); }

    private int removeLast(int value) {
        Deque<Node> bucket = byValue.get(value);
        Node node = bucket.pop();
        if (bucket.isEmpty()) byValue.remove(value);
        node.prev.next = node.next;
        node.next.prev = node.prev;
        return value;
    }
}
```

## 原有实现

[查看原始 Java 文件](./solution.java)
