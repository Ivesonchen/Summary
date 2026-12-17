# Reverse Nodes in k-Group

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

Given a linked list, reverse the nodes of a linked list k at a time and return its modified list. If the number of nodes is not a multiple of k then left-out nodes in the end should remain as it is. You may not alter the values in the nodes, only nodes itself may be changed.

**Example**

```text
Given this linked list: 1->2->3->4->5

For k = 2, you should return: 2->1->4->3->5

For k = 3, you should return: 3->2->1->4->5
```

## 推荐算法

**先确认满 k 个节点，再反转这一段**

不能反转不足 k 个节点的尾段，所以先找组尾，找不到就结束。把下一组的起点当作反转的初始后继，本组原来的头就会直接接好下一组。

时间 O(n)，每组最多扫描两次。额外空间 O(1)。

## 伪代码

```text
若 k 不大于 1，直接返回原表
在表头前放一个前驱，反复处理它后面的一组：
    从前驱向后探 k 步；走不满就返回当前结果
    记住组头、组尾和下一组起点
    以「下一组起点」为已接好的后段
    从组头开始，依次把本组节点摘下并接到后段前面
    让前驱接到原组尾，原组头担任下一轮的前驱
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
    public ListNode reverseKGroup(ListNode head, int k) {
        if (k <= 1) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode before = dummy;
        while (true) {
            ListNode end = before;
            for (int i = 0; i < k; i++) {
                end = end.next;
                if (end == null) return dummy.next;
            }
            ListNode first = before.next;
            ListNode after = end.next;
            ListNode prev = after;
            ListNode cur = first;
            while (cur != after) {
                ListNode next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }
            before.next = end;
            before = first;
        }
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
      // Write your solution here
      if(head == null || head.next == null) return head;
  
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
  
      ListNode start = dummy;
      ListNode end = dummy;
      int counter = 0;
      
      while(end != null){
        while(end != null && counter < k){
          end = end.next;
          counter ++;
        }
  
        if(counter == k && end != null){
          ListNode next = end.next;
          ListNode h = start.next;
  
          end.next = null;
          start.next = reverse(h);
          h.next = next;
          counter = 0;
          start = h;
          end = h;
        }
        
      }
  
      return dummy.next;
    }
  
    private ListNode reverse(ListNode head){
      ListNode pre = null;
      ListNode cur = head;
  
      while(cur != null){
        ListNode next = cur.next;
        cur.next = pre;
  
        pre = cur;
        cur = next;
      }
      return pre;
    }
  }
```
