# Cycle Node In Linked List

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 2 - Medium |

## Problem

Check if a given linked list has a cycle. Return the node where the cycle starts. Return null if there is no cycle.

## 推荐算法

**先在环里相遇，再同步走到入口**

第一次相遇只证明有环。快指针比慢指针多走的路恰好等于慢指针走过的路，也等于若干整圈。因此从相遇点再走一段“表头到入口”的距离，正好落在入口。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
从表头起，慢指针每轮走一步，快指针走两步
如果快指针遇到链尾，返回空
当两者第一次相遇：
    另设一个指针从表头出发
    它和相遇点的慢指针每次各走一步，直到指向同一个节点
    返回该节点，它就是环的入口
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
    public ListNode cycleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                ListNode start = head;
                while (start != slow) {
                    start = start.next;
                    slow = slow.next;
                }
                return start;
            }
        }
        return null;
    }
}
```

## 原有笔记与解法

### 原始笔记

To understand this solution, you just need to ask yourself these question. Assume the distance from head to the start of the loop is x1 the distance from the start of the loop to the point fast and slow meet is x2 the distance from the point fast and slow meet to the start of the loop is x3 What is the distance fast moved? What is the distance slow moved? And their relationship?

x1 + x2 + x3 + x2 x1 + x2 x1 + x2 + x3 + x2 = 2 (x1 + x2) Thus x1 = x3

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode cycleNode(ListNode head) {
      // write your solution here
        if(head == null || head.next == null) return null;
    
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode slow = dummy;
        ListNode fast = dummy;
    
        while(fast != null && fast.next != null){
          slow = slow.next;
          fast = fast.next.next;
          if(fast == slow) {
            ListNode again = dummy;
            while(again != slow){
              again = again.next;
              slow = slow.next;
            }
            return again;
          };
        }
      return null;
    }
  }
```
