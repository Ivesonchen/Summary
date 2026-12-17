# Intersection Of Two Linked Lists

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

Given the heads of two singly linked lists headA and headB, return the node at which the two lists intersect. If the two linked lists have no intersection, return null. The lists must retain their original structure.

```text
Example: A = [4,1,8,4,5], B = [5,6,1,8,4,5] -> the node with value 8
```

## 推荐算法

**交换起点，抵消两条链的长度差**

两个指针各走完自己的链后，再从对方的表头开始。这样双方都走过两条链的独有部分，会同时到达公共尾段的第一个节点。如果没有交点，它们会同时到达空位置。

两条链的长度为 m、n。时间 O(m + n)，额外空间 O(1)，不改动任何链接。

## 伪代码

```text
a 从 A 的表头出发，b 从 B 的表头出发
只要 a 和 b 还没有指向相同的位置：
    a 在链上就前进一步，已经走到空位置就转到 B 的表头
    b 在链上就前进一步，已经走到空位置就转到 A 的表头
返回相遇的节点；如果都是空，就没有交点
```

## Solution

```java
class ListNode {
    int value;
    ListNode next;

    ListNode(int value) {
        this.value = value;
    }
}

class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return a;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：双指针"走完自己的路再走对方的路"。 指针 a 走 A 再走 B，指针 b 走 B 再走 A，两者走过的总长度都是 lenA + lenB， 所以一定会在同一步到达相交节点；若不相交，则同时走到 null 并退出。 不需要先算长度、也不需要额外空间。

Time  O(m + n) Space O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }

        ListNode pointerA = headA;
        ListNode pointerB = headB;

        while (pointerA != pointerB) {
            pointerA = (pointerA == null) ? headB : pointerA.next;
            pointerB = (pointerB == null) ? headA : pointerB.next;
        }

        return pointerA;
    }
}
```
