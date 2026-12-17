# Check If Linked List Has A Cycle

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 2 - Medium |

## Problem

Check if a given linked list has a cycle. Return true if it does, otherwise return false.

**Assumption**

- You can assume there is no duplicate value appear in the linked list.

## 推荐算法

**Floyd 判环，用两种速度寻找相遇点**

没有环时，走得快的指针一定会到达末尾。有环时，两者进入环后，每轮相对距离缩短一格，最终会指向同一个节点。比较节点本身，不比较数值。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
让快慢两个指针同时从头出发
只要快指针和它的后继都存在：
    慢指针前进一格，快指针前进两格
    移动之后若两者指向同一节点，返回真
快指针走到了尽头，返回假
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
    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean hasCycle(ListNode head) {
      // write your solution here
      if(head == null || head.next == null) return false;
  
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
      ListNode slow = dummy;
      ListNode fast = dummy;
  
      while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
        if(fast == slow) return true;
      }
      return false;
    }
  }
```
