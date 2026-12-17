# Insertion Sort Linked List

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 3 - Hard |

## Problem

Given a singly-linked list, where each node contains an integer value, sort it in ascending order. The insertion sort algorithm should be used to solve this problem.

**Examples**

- null, is sorted to null

```text
1 -> null, is sorted to 1 -> null
1 -> 2 -> 3 -> null, is sorted to 1 -> 2 -> 3 -> null
4 -> 2 -> 6 -> -3 -> 5 -> null, is sorted to -3 -> 2 -> 4 -> 5 -> 6
```

## 推荐算法

**逐个插入已排序的前缀**

把每个未处理节点看成一张新拿到的牌。从已排好的链表头开始，找到第一个比它大的节点，插在前面。跨过等值节点后再插入，可以保持稳定性。

最坏时间 O(n²)，额外空间 O(1)。

## 伪代码

```text
先用临时头节点表示一条空的有序链
对原链的每个节点：
    先记住原来的后继，避免插入后丢失待排序部分
    从有序链的临时头出发，跳过所有不大于当前值的节点
    将当前节点插入这个空隙
    回到刚才保存的后继
返回有序链的第一个真实节点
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
    public ListNode insertionSort(ListNode head) {
        ListNode dummy = new ListNode(0);
        while (head != null) {
            ListNode next = head.next;
            ListNode prev = dummy;
            while (prev.next != null && prev.next.value <= head.value) {
                prev = prev.next;
            }
            head.next = prev.next;
            prev.next = head;
            head = next;
        }
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始笔记

insertion sort 的基本原理  从 dummy 节点开始往后找 不超过 cur 位置 寻找合适的 位置(要比对 value) 确定 start 的位置

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode insertionSort(ListNode head) {
      // Write your solution here
      if(head == null || head.next == null) return head;
  
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
      ListNode cur = head.next;
      ListNode pre = head;
      ListNode start = dummy;
  
      while(cur != null){
        
        while(start.next != cur && start.next != null && start.next.value < cur.value){
          start = start.next;
        }
        // found position
        boolean flag = false;                                   // special case 【5，3，4，6，1，2，7】当走到6的位置时 此时 start.next 新值的插入 会影响 pre的正确指向 
                                                                // 所以要 有一个flag 值 但凡是出现这种 会影响pre的指向的 就单独处理 (pre = pre.next)
        if(start.next == cur){
          flag = true;
        }
        ListNode nextNode = cur.next;
        pre.next = nextNode;
        cur.next = start.next;
        start.next = cur;
        start = dummy;
        if(flag) pre = pre.next;
        
        cur = nextNode;
      }
  
      return dummy.next;
    }
  }
```
