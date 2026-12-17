# Partition Linked List

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Given a linked list and a target value T, partition it such that all nodes less than T are listed before the nodes larger than or equal to target value T. The original relative order of the nodes in each of the two partitions should be preserved.

**Examples**

```text
L = 2 -> 4 -> 3 -> 5 -> 1 -> null, T = 3, is partitioned to 2 -> 1 -> 4 -> 3 -> 5 -> null
```

## 推荐算法

**稳定分区，用两条链按顺序接收节点**

原题要求同一组内保持原顺序，因此不能把小值一律插到表头。给小于目标值和不小于目标值的组各留一个尾指针，读到谁就把谁追加到对应组。

时间 O(n)，额外空间 O(1)，不复制原节点。

## 伪代码

```text
为小值组和大值组各准备一个临时头和尾指针
依次检查原链中的每个节点：
    小于 target 就追加到小值组，否则追加到大值组
    只更新收到这个节点的那一组的尾指针
断开大值组尾部残留的旧链接，避免形成环
把大值组接到小值组末尾，返回合并结果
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
    public ListNode partition(ListNode head, int target) {
        ListNode small = new ListNode(0), large = new ListNode(0);
        ListNode a = small, b = large;
        for (ListNode cur = head; cur != null; cur = cur.next) {
            if (cur.value < target) {
                a.next = cur;
                a = cur;
            } else {
                b.next = cur;
                b = cur;
            }
        }
        b.next = null;
        a.next = large.next;
        return small.next;
    }
}
```

## 原有笔记与解法

### 原始笔记

small 链条

```text
large 链条   然后 连起来
```

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode partition(ListNode head, int target) {
      // Write your solution here
      if(head == null) return head;
  
      ListNode fakeHeadSmall = new ListNode(-1);
      ListNode fakeHeadLarge = new ListNode(-1);
      ListNode smallTail = fakeHeadSmall;
      ListNode largeTail = fakeHeadLarge;
      ListNode current = head;
  
      while(current != null){
        if(current.value < target){
          smallTail.next = current;
          smallTail = current;
        } else {
          largeTail.next = current;
          largeTail = current;
        }
        current = current.next;
      }
      largeTail.next = null;
      smallTail.next = fakeHeadLarge.next;
  
      return fakeHeadSmall.next;
    }
}
```
