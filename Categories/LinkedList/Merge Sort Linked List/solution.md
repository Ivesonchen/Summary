# Merge Sort Linked List

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 3 - Hard |

## Problem

Given a singly-linked list, where each node contains an integer value, sort it in ascending order. The merge sort algorithm should be used to solve this problem.

**Examples**

- null, is sorted to null

```text
1 -> null, is sorted to 1 -> null
1 -> 2 -> 3 -> null, is sorted to 1 -> 2 -> 3 -> null
4 -> 2 -> 6 -> -3 -> 5 -> null, is sorted to -3 -> 2 -> 4 -> 5 -> 6
```

## 推荐算法

**从中间断开，递归排序后归并**

链表不方便随机访问，却能用改指针的方式合并有序段。先让快指针领先一步，确保长度为二时也能分成两个更小的问题。合并时值相同先取左边，保持等值节点的相对顺序。

时间 O(n log n)，额外空间 O(log n)，来自递归栈。

## 伪代码

```text
若链表不足两个节点，直接返回
用快慢指针找到左半段末尾，记下右半段起点后断开
分别递归排序左右两半
只要两边都非空，反复把较小的头节点接到结果链的末尾
某一边为空时接上另一边的剩余部分，返回合并后的表头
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
    public ListNode mergeSort(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode right = slow.next;
        slow.next = null;
        return merge(mergeSort(head), mergeSort(right));
    }

    private ListNode merge(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (a != null && b != null) {
            if (a.value <= b.value) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = a == null ? b : a;
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode mergeSort(ListNode head) {
      // Write your solution here
      if(head == null || head.next == null) return head;
  
      ListNode mid = findMid(head);
  
      ListNode right = mid.next;
      mid.next = null;
  
      ListNode newLeft = mergeSort(head);
      ListNode newRight = mergeSort(right);
  
      return merge(newLeft, newRight);
    }
  
    public ListNode merge(ListNode left, ListNode right){
      ListNode res = new ListNode(-1);
      ListNode r = res;
      while(left != null && right != null){
        if(left.value < right.value){
          res.next = left;
          left = left.next;
        } else {
          res.next = right;
          right = right.next;
        }
        res = res.next;
      }
  
      while(left != null){
        res.next = left;
        left = left.next;
        res = res.next;
      }  //
      /**
       * if(left != null) res.next = left;
       */
  
      while(right != null){
        res.next = right;
        right = right.next;
        res = res.next;
      }
      return r.next;
    }
  
    public ListNode findMid(ListNode head){
      if(head == null) return head;
      ListNode slow = new ListNode(-1);
      slow.next = head;
      ListNode fast = slow;
  
      while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
      }
  
      return slow;
    }
  }
```
