# Reverse Linked List In Pairs

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Reverse pairs of elements in a singly-linked list.

**Examples**

```text
L = null, after reverse is null
L = 1 -> null, after reverse is 1 -> null
L = 1 -> 2 -> null, after reverse is 2 -> 1 -> null
L = 1 -> 2 -> 3 -> null, after reverse is 2 -> 1 -> 3 -> null
```

## 推荐算法

**用前驱定位每一对，原地交换节点**

每轮把「前驱 → A → B → 后段」改成「前驱 → B → A → 后段」。添加一个临时头节点，第一对与后续各对便能用完全相同的接法。落单的末节点不用动。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
在表头之前接一个临时头节点，让它担任前驱
只要前驱后还有完整的一对 A、B：
    让 A 接到 B 原来的后继
    让 B 接到 A，再让前驱接到 B
    将前驱移到这一对的新尾 A
返回临时头节点之后的链表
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
    public ListNode reverseInPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode before = dummy;
        while (before.next != null && before.next.next != null) {
            ListNode a = before.next;
            ListNode b = a.next;
            a.next = b.next;
            b.next = a;
            before.next = b;
            before = a;
        }
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode reverseInPairs(ListNode head) {
      // Write your solution here
      if(head == null || head.next == null) return head;
  
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
  
      ListNode pre = dummy;
      ListNode cur = head;
  
  
      while(cur != null && cur.next != null){
        ListNode first = cur;
        ListNode second = cur.next;
  
        first.next = second.next;
  
        second.next = first;
  
        pre.next = second;
        
        pre = first;
        cur = first.next;
      }
      return dummy.next;
    }
  }
```
