# Reverse LinkedList

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Iterative

给定一个单链表的表头，原地反转所有节点之间的链接，返回新的表头。例如 `1 → 2 → 3` 变成 `3 → 2 → 1`。空链表反转后仍为空。

## 推荐算法

**逐个摘下节点，接到新链表的最前面**

把链表分成已经反转的前缀和还没处理的后缀。每轮只移动两段的分界。改动当前节点的指向之前，先记住后缀的入口，否则就找不到剩下的节点了。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
已反转的链表 ← 空，当前节点 ← 原表头
只要当前节点存在：
    记下它原来的后继，作为下一轮的起点
    让当前节点指向已反转的链表
    把当前节点作为新的表头
    从刚才记下的后继继续
返回已反转的表头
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
    public ListNode ReverseLinkedList(ListNode head) {
        ListNode reversed = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = reversed;
            reversed = head;
            head = next;
        }
        return reversed;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public ListNode ReverseLinkedList(ListNode head){
    if(head == null || head.next == null){
        return head;
    }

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

//Recursive
public ListNode ReverseLinkedList(ListNode head){
    if(head == null || head.next == null){      // 这个head == null 的判断 纯是为了 排除 一串 null 的 LinkedList 的情况
        return head;
    }

    ListNode newHead = ReverseLinkedList(head.next);

    head.next.next = head;  // 建立 新的向前的指针
    head.next = null;       // 断掉 原向后的指针

    return newHead;         // 深入理解一下这个newHead  是不是就是 head指针 走到最后 的那次 执行 ReverseLinkedList() 函数的返回值   一直是同一个值 没有变过
                            // newHead值穿透了 N 多层 给到了最后的结果
}
```
