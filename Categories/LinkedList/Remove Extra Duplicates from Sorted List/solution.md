# Remove Extra Duplicates from Sorted List

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

Given a sorted linked list, delete all nodes that have duplicate numbers, leaving only distinct numbers from the original list.

```text
Input:  1->2->3->3->4->4->5

Output: 1->2->5

Input:  1->1->1
```

Output: NULL

## 推荐算法

**先看完整个等值段，只保留长度为一的段**

这题要求重复值一个也不留。只有看到这一段的末尾，才能决定能否保留段首。让前驱停在确认无重复的最后一个节点，整段删除时只改一条链接。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
用临时头连接原链，把它当作最后一个已保留节点
只要后面还有一段：
    记下段首，向后找到最后一个相同值的节点
    若段首也是段尾，就保留它并移动前驱
    否则把前驱直接接到段尾之后，整段都不保留
返回临时头的后继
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
    public ListNode removeDup(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null) {
            ListNode end = prev.next;
            while (end.next != null && end.next.value == end.value) end = end.next;
            if (prev.next == end) prev = end;
            else prev.next = end.next;
        }
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
        #   1   2   3   3   4   4   5
       pre cur
        循环寻找 next 然后 使用pre 连接 停下来的 next指针
```

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode removeDup(ListNode head) {
      // Write your solution here
      if(head == null || head.next == null) return head;
  
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
  
      ListNode pre = dummy;
      ListNode cur = head;
  
      while(cur != null){
        ListNode next = cur.next;
        if(next == null) break;
        if(cur.value != next.value){
          pre = pre.next;
          cur = cur.next;
        } else {
          while(next != null && cur.value == next.value){
            next = next.next;
          }
          pre.next = next;
          cur = next;
        }
  
      }
      return dummy.next;
    }
  }
```
