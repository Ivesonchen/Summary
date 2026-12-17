# Remove Linked List Elements

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Remove all elements from a linked list of integers that have value val.

**Example**

```text
Given: 1 --> 2 --> 6 --> 3 --> 4 --> 5 --> 6, val = 6
Return: 1 --> 2 --> 3 --> 4 --> 5
```

## 推荐算法

**固定已保留部分的尾节点，逐个过滤后继**

要删除一个节点，真正需要改的是它前面的链接。用临时头统一处理删除表头的情况。遇到目标值时不要移动前驱，因为刚接上的新后继也可能要删。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
用临时头接上原链，前驱从临时头开始
只要前驱后仍有节点：
    若后继的值等于 val，让前驱直接接到下下个节点
    否则保留这个后继，把它作为新的前驱
返回临时头指向的第一个保留节点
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
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null) {
            if (prev.next.value == val) prev.next = prev.next.next;
            else prev = prev.next;
        }
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode removeElements(ListNode head, int val) {
      // Write your solution here
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
  
      ListNode pre = dummy;
      ListNode cur = head;
  
      while(cur != null){
        if(cur.value == val){
          pre.next = cur.next;
          cur = cur.next;
        } else {
          pre = cur;
          cur = cur.next;
        }
      }
  
      return dummy.next;
    }
  }
```
