# Odd Even Linked List

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

Given a singly linked list, group all odd nodes together followed by the even nodes. Please note here we are talking about the node number and not the value in the nodes.

You should try to do it in place. The program should run in O(1) space complexity and O(nodes) time complexity.

**Example**

```text
Given 1->2->3->4->5->NULL,
return 1->3->5->2->4->NULL.
```

**Note**

- The relative order inside both the even and odd groups should remain as it was in the input.
- The first node is considered odd, the second node even and so on ...

## 推荐算法

**按原位置的奇偶拆链，再首尾相接**

判断的是位置，不是数值。奇数位和偶数位在原链中交替出现，同一组的下一个节点恰好隔一个位置。记住偶数链的起点，才能在拆分结束后重新接回。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
空链直接返回
奇数尾从第一个节点开始，偶数尾从第二个开始，记住偶数头
只要偶数尾后还有节点：
    把下一个奇数位接到奇数尾，移动奇数尾
    把它后面的偶数位接到偶数尾，移动偶数尾
把偶数头接到奇数尾之后，返回原表头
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
    public ListNode oddEvenList(ListNode head) {
        if (head == null) return null;
        ListNode odd = head, even = head.next;
        ListNode evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }
}
```

## 原有笔记与解法

### 原始笔记

two pointer to link all odd node and all even node, in the end combine them together 这样的 也算是inplace 的做法了

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode oddEvenList(ListNode head) {
      // Write your solution here
      if(head == null || head.next == null) return head;
      ListNode odd = head, even = head.next, evenHead = head.next;
      
      while(even != null && even.next != null){
        odd.next = odd.next.next;
        even.next = even.next.next;
        odd = odd.next;
        even = even.next;
      }
  
      odd.next = evenHead;
  
      return head;
    }
  }
```
