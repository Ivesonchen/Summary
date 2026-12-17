# Insert In Sorted Linked List

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Insert a value in a sorted linked list.

**Examples**

```text
L = null, insert 1, return 1 -> null
L = 1 -> 3 -> 5 -> null, insert 2, return 1 -> 2 -> 3 -> 5 -> null
L = 1 -> 3 -> 5 -> null, insert 3, return 1 -> 3 -> 3 -> 5 -> null
L = 2 -> 3 -> null, insert 1, return 1 -> 2 -> 3 -> null
```

## 推荐算法

**找到第一个更大值之前的空隙**

链表已经排好序。只要后继不大于待插入值，就可以继续向右。最后停下的位置可以是表头之前、两个节点之间或表尾之后，临时头节点让三种情况共用一次插入。

时间 O(n)，除新节点外额外空间 O(1)。

## 伪代码

```text
设置临时头，前驱从这里开始
当前驱还有后继且后继的值不大于新值时，向右移动前驱
创建新节点，先把它连到前驱原来的后继
让前驱改为指向新节点，返回临时头的后继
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
    public ListNode insert(ListNode head, int value) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null && prev.next.value <= value) prev = prev.next;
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
    public ListNode insert(ListNode head, int value) {
      // Write your solution here
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
  
      ListNode cur = head;
      ListNode pre = dummy;
      // pre cur 卡住应该插入位置的两边
  
      while(true){
        if(cur == null) break;
        if(cur.value > value) break;
        else {
          pre = cur;
          cur = cur.next;
        }
      }
  
      ListNode newNode = new ListNode(value);
      pre.next = newNode;
      newNode.next = cur;
  
      return dummy.next;
    }
  }
```
