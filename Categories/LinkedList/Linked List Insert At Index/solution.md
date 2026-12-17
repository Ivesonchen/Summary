# Linked List Insert At Index

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Insert a new element at a specific index in the given linked list. The index is 0 based, and if the index is out of the list's scope, you do not need to do anything.

**Examples**

```text
1 -> 2 -> 3 -> null, insert 4 at index 3, --> 1 -> 2 -> 3 -> 4 -> null

1 -> 2 -> null, insert 4 at index 0, --> 4 -> 1 -> 2 -> null
```

## 推荐算法

**从下标 −1 的临时头走到插入点的前驱**

下标从 0 开始，所以从临时头走 index 步就到了要改动链接的位置。下标恰好等于链长时，前驱正是尾节点，允许追加。找不到前驱才是越界。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若下标是负数，保持原链不变
在原表前加临时头，从它向后走 index 步
    每一步都要有可走的节点，否则返回原表头
把新节点接在当前位置与原后继之间，即使原后继为空也能追加
返回临时头之后的链表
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
    public ListNode insert(ListNode head, int index, int value) {
        if (index < 0) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        for (int i = 0; i < index; i++) {
            if (prev.next == null) return head;
            prev = prev.next;
        }
        ListNode node = new ListNode(value);
        node.next = prev.next;
        prev.next = node;
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
class ListNode {
  public int value;
  public ListNode next;
  public ListNode(int value) {
    this.value = value;
    next = null;
  }
}
```

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode insert(ListNode head, int index, int value) {
      // Write your solution here
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
  
      ListNode cur = head;
      ListNode pre = dummy;
      boolean flag = false;
      for(int i = 0; i < index; i++){
        if(cur == null && i < index) {
          flag = true;
          break;
        }
        pre = cur;
        cur = cur.next;
      }
      if(flag) return head;
      ListNode newNode = new ListNode(value);
      pre.next = newNode;
      newNode.next = cur;
  
      return dummy.next;
    }
  }
```
