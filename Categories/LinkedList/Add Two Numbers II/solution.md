# Add Two Numbers II

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

You are given two non-empty linked lists representing two non-negative integers. The most significant digit comes first and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

Follow up: Could you solve it without reversing the input lists?

## 推荐算法

**高位在前，用两个栈从个位开始取数**

不能翻转原链时，先把数字压入栈。栈顶就是最后读到的个位。每次算出的新数字比之前的结果高一位，应该插在结果链头，而不是接到尾部。

时间 O(m + n)，额外空间 O(m + n)，两条输入链保持不变。

## 伪代码

```text
依次把两条链的数字分别压入两个栈
结果头 ← 空，进位 ← 0
只要任一栈不空或还有进位：
    取两边栈顶数字，空栈按 0 处理，连同进位一起相加
    用和的个位创建节点，插到结果头之前
    把和的十位作为下一轮进位
返回高位在前的结果链
```

## Solution

```java
import java.util.*;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Deque<Integer> a = new ArrayDeque<>(), b = new ArrayDeque<>();
        for (; l1 != null; l1 = l1.next) a.push(l1.val);
        for (; l2 != null; l2 = l2.next) b.push(l2.val);
        ListNode head = null;
        int carry = 0;
        while (!a.isEmpty() || !b.isEmpty() || carry != 0) {
            int sum = carry;
            if (!a.isEmpty()) sum += a.pop();
            if (!b.isEmpty()) sum += b.pop();
            ListNode digit = new ListNode(sum % 10);
            digit.next = head;
            head = digit;
            carry = sum / 10;
        }
        return head;
    }
}
```

## 原有笔记与解法

### 原始笔记

方式1. reverse 两个链表之后 就变成了 add two numbers 1 的计算方式 方式2. 用stack 在第一遍遍历的时候 把值存进stack

### 原始代码（仅供对照）

```java
class Solution {
   public ListNode addTwoNumbers (ListNode l1, ListNode l2) {
     Stack<Integer> s1 = new Stack<Integer>();
     Stack<Integer> s2 = new Stack<Integer>();

     while(l1 != null) {
       s1.push(l1.val);
       l1 = l1.next;
     }

     while(l2 != null) {
       s2.push(l2.val);
       l2 = l2.next;
     }

     int sum = 0;
     ListNode list = new ListNode(0);
     while(!s1.empty() || !s2.empty()) {
       if(!s1.empty()) sum += s1.pop();
       if(!s2.empty()) sum += s2.pop();

       list.val = sum % 10;
       ListNode head = new ListNode(sum / 10);
       head.next = list;
       list = head;
       sum /= 10;
     }

     return list.val == 0 ? list.next : list;
   }
 }
```
