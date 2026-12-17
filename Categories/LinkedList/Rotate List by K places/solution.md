# Rotate List by K places

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Given a list, rotate the list to the right by k places, where k is non-negative.

```text
Input: 1->2->3->4->5->NULL, k = 2

Output: 4->5->1->2->3->NULL

Input: 1->2->3->4->5->NULL, k = 12

Output: 4->5->1->2->3->NULL
```

## 推荐算法

**对长度取余，把末尾一段移到最前面**

向右旋转整整一圈不会改变链表。若长度为 L，真正要移动的是最后 k mod L 个节点。找到这段之前的节点作为新尾，只需重新接两条边。

时间 O(L)，额外空间 O(1)。

## 伪代码

```text
空表直接返回；否则找出原表尾并数出长度 L
移动量 ← k 对 L 取余；若为零就返回原链
从表头出发，找到第 L − 移动量 个节点作为新尾
记下新尾的后继作为新头，再断开新尾的链接
让原表尾接到原表头，返回新头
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
    public ListNode rotateKplace(ListNode head, int k) {
        if (head == null) return null;
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        int shift = k % length;
        if (shift == 0) return head;
        ListNode newTail = head;
        for (int i = 1; i < length - shift; i++) newTail = newTail.next;
        ListNode newHead = newTail.next;
        newTail.next = null;
        tail.next = head;
        return newHead;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode rotateKplace(ListNode head, int n) {
      // Write your solution here
      if(head == null || head.next == null) return head;
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
      ListNode cur = head;
      ListNode tail = dummy;
      int counter = 0;
  
      while(cur != null){
        tail = cur;
        cur = cur.next;
        counter ++;
      } // 
  
      int move = n % counter;
      
      if(move == 0) return head;
  
      ListNode now = dummy;
      int i = 0;
      while(i < counter - move){
        now = now.next;
        i++;
      }
      ListNode newHead = now.next;
      now.next = null;
      tail.next = dummy.next;
      dummy.next = newHead;
  
      return dummy.next;
    }
  }
```
