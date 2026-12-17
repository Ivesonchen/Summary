# ReOrder Linked List

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

```text
Reorder the given singly-linked list N1 -> N2 -> N3 -> N4 -> … -> Nn -> null to be N1- > Nn -> N2 -> Nn-1 -> N3 -> Nn-2 -> … -> null
```

**Examples**

```text
L = null, is reordered to null
L = 1 -> null, is reordered to 1 -> null
L = 1 -> 2 -> 3 -> 4 -> null, is reordered to 1 -> 4 -> 2 -> 3 -> null
L = 1 -> 2 -> 3 -> null, is reordred to 1 -> 3 -> 2 -> null
```

## 推荐算法

**找中点、反转后半段、交替合并**

目标顺序是从两端轮流取一个节点。单链表无法从尾部倒着走，所以先把后半段反转成可顺序读取的链。奇数长度时把中间节点留在前半段，最后它自然落在末尾。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若不足两个节点，直接返回
用快慢指针找出前半段的尾节点，断开两段
逐个摘下后半段的节点并头插，得到从尾到中的顺序
在后半段还有节点时：
    暂存两段各自的下一个节点
    把后半段的首节点插到前半段当前节点之后
    从两段各自暂存的位置继续
返回原表头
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
    public ListNode reorder(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode cur = slow.next, back = null;
        slow.next = null;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = back;
            back = cur;
            cur = next;
        }
        ListNode front = head;
        while (back != null) {
            ListNode a = front.next, b = back.next;
            front.next = back;
            back.next = a;
            front = a;
            back = b;
        }
        return head;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
findMid()  reverse(mid.next) mergeTwoLinkedList()   注意要把mid.next = null    前后两个链要断开
```

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode reorder(ListNode head) {
      // Write your solution here
  
      if(head == null || head.next == null) return head;
  
      ListNode mid = findMid(head);
      ListNode second = reverseList(mid.next);
      mid.next = null;
  
      ListNode dummy = new ListNode(-1);
      ListNode cur = dummy;
      ListNode cur1 = head;
      ListNode cur2 = second;
  
      while(cur1 != null && cur2 != null){
        ListNode next1 = cur1.next;
        ListNode next2 = cur2.next;
  
        cur.next = cur1;
        cur1.next = cur2;
  
        cur = cur2;
        cur1 = next1;
        cur2 = next2;
      }
  
      if(cur1 != null) cur.next = cur1;
  
      return dummy.next;
    }
  
    private ListNode reverseList(ListNode head){
      if(head == null || head.next == null) return head;
  
      ListNode cur = head;
      ListNode pre = null;
  
      while(cur != null){
        ListNode next = cur.next;
  
        cur.next = pre;
        pre = cur;
        cur = next;
      }
  
      return pre;
    }
  
    private ListNode findMid(ListNode head){
      ListNode slow = new ListNode(-1);
  
      slow.next = head;
      ListNode fast = slow;
  
      while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
      }
  
      return slow;
    }
  }
```
