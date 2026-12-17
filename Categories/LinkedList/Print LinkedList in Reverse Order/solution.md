# Print LinkedList in Reverse Order

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

// This is the ImmutableListNode's API interface. // You should not implement it, or speculate about its implementation.

```text
interface ImmutableListNode {
    public void printValue(); // print the value of this node.
    public ImmutableListNode getNext(); // return the next node.
};
```

## 推荐算法

**用栈保存只读节点，按相反顺序调用打印接口**

节点不允许改动，也没有读取数值的接口。保存节点引用而不复制内容，最后访问的节点就能最先打印。用显式栈还能避免很长的链引发递归栈溢出。

时间 O(n)，额外空间 O(n)。

## 伪代码

```text
准备一个空栈，从表头出发
沿 getNext 向后，把遇到的每个节点压入栈
栈顶此时是原链的最后一个节点
只要栈里还有节点，取出栈顶并调用它的 printValue
```

## Solution

```java
import java.util.*;

interface ImmutableListNode {
    void printValue();
    ImmutableListNode getNext();
}

class Solution {
    public void printLinkedListInReverse(ImmutableListNode head) {
        Deque<ImmutableListNode> stack = new ArrayDeque<>();
        while (head != null) {
            stack.push(head);
            head = head.getNext();
        }
        while (!stack.isEmpty()) stack.pop().printValue();
    }
}
```

## 原有笔记与解法

### 原始笔记

Recursive

### 原始代码（仅供对照）

```java
class Solution {
    public void printLinkedListInReverse(ImmutableListNode head) {
        if(head.getNext() != null){
            printLinkedListInReverse(head.getNext());
        }
        
        head.printValue();
    }
}

//Stack
class Solution {
    public void printLinkedListInReverse(ImmutableListNode head) {
        Stack<ImmutableListNode> stack = new Stack<>();
        while (head != null) {
            stack.push(head);
            head = head.getNext();
        }
        while (!stack.isEmpty()) {
            stack.pop().printValue();
        }
    }
}

//Follow Up - Constant space complexity (Time: O(n^2))
class Solution {
    public void printLinkedListInReverse(ImmutableListNode head) {
        int numNodesCount = getNumNodesCount(head);
        for (int i = numNodesCount; i >= 1; i--) {
            printNthNode(head, i);
        }
    }
    
    private void printNthNode(ImmutableListNode head, int index) {
        ImmutableListNode node = head;
        for (int i = 0; i < index - 1; i++) {
            node = node.getNext();
        }
        node.printValue();
    }
    
    private int getNumNodesCount(ImmutableListNode head) {
        int count = 0;
        ImmutableListNode node = head;
        while (node != null) {
            count++;
            node = node.getNext();
        }
        return count;
    }
}
//Follow Up - Linear time complexity and less than linear space complexity
//Idea - Split the list to sqrt(n) equal-size small list. Print each part in reverse order.
class Solution {
    public void printLinkedListInReverse(ImmutableListNode head) {
        // Time: O(n)
        int numNodesCount = getNumNodesCount(head);
        
        // Time: O(n) Space: O(sqrt(n))
        int step = (int)Math.sqrt(numNodesCount) + 1;
        Stack<ImmutableListNode> headNodes = new Stack<>();
        addNodeWithStep(head, step, headNodes);
        
        // Time: O(n) Space: O(sqrt(n))
        printEachHeadNodesInReverseOrder(headNodes);
    }
    
    private int getNumNodesCount(ImmutableListNode head) {
        int count = 0;
        ImmutableListNode node = head;
        while (node != null) {
            count++;
            node = node.getNext();
        }
        return count;
    }
    
    private void addNodeWithStep(ImmutableListNode head, int step, Stack<ImmutableListNode> headNodes) {
        ImmutableListNode node = head;
        int i = 0;
        while (node != null) {
            if (i % step == 0) {
                headNodes.push(node);
            }
            node = node.getNext();
            i++;
        }
    }
    
    private void printEachHeadNodesInReverseOrder(Stack<ImmutableListNode> headNodes) {
        ImmutableListNode startNode = null;
        ImmutableListNode endNode = null;
        ImmutableListNode tempNode = null;
        
        while (!headNodes.isEmpty()) {
            endNode = startNode;
            startNode = headNodes.pop();
            tempNode = startNode;
            
            Stack<ImmutableListNode> stack = new Stack<>();
            while (tempNode != endNode) {
                stack.push(tempNode);
                tempNode = tempNode.getNext();
            }
            
            while (!stack.isEmpty()) {
                stack.pop().printValue();
            }
        }
    }
}
```
