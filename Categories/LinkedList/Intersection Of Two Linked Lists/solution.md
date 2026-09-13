# Intersection Of Two Linked Lists

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

Given the heads of two singly linked lists headA and headB, return the node at which the two lists intersect. If the two linked lists have no intersection, return null. The lists must retain their original structure.

```text
Example: A = [4,1,8,4,5], B = [5,6,1,8,4,5] -> the node with value 8
```

思路：双指针"走完自己的路再走对方的路"。 指针 a 走 A 再走 B，指针 b 走 B 再走 A，两者走过的总长度都是 lenA + lenB， 所以一定会在同一步到达相交节点；若不相交，则同时走到 null 并退出。 不需要先算长度、也不需要额外空间。

Time  O(m + n) Space O(1)

## Solution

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
