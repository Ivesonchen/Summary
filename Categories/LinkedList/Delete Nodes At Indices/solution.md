# Delete Nodes At Indices

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Given a linked list and an sorted array of integers as the indices in the list. Delete all the nodes at the indices in the original list.

**Examples**

```text
1 -> 2 -> 3 -> 4 -> NULL, indices = {0, 3, 5}, after deletion the list is 2 -> 3 -> NULL.
```

**Assumptions**

- the given indices array is not null and it is guaranteed to contain non-negative integers sorted in ascending order.

## 推荐算法

**同步扫描原链位置和有序下标表**

删除操作会让后续节点在新链里的位置提前，但题目使用原链下标。让原位置每轮都加一，只有保留节点时才向前移动结果尾，就不会把第二次删除的位置算错。

原链长 n、下标数 m。时间 O(n + m)，额外空间 O(1)。

## 伪代码

```text
临时头指向原链，原位置和待删下标的游标都从 0 开始
当还有节点且仍有待删下标时：
    若原位置命中待删下标，绕过当前节点并跳过所有相同的下标
    否则保留当前节点，把前驱移到它上面
    无论删不删，原位置都加一
返回临时头的后继，忽略超出原链长度的下标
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
    public ListNode deleteNodes(ListNode head, int[] indices) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        int j = 0;
        for (int i = 0; prev.next != null && j < indices.length; i++) {
            if (indices[j] == i) {
                prev.next = prev.next.next;
                while (j < indices.length && indices[j] == i) j++;
            } else {
                prev = prev.next;
            }
        }
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始笔记

be careful with when to move the pointer which is pointing to the indeices, and also checking if it out of bounds

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode deleteNodes(ListNode head, int[] indices) {
      // Write your solution here
      if(indices.length == 0) return head;
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
  
      ListNode pre = dummy;
      ListNode cur = head;
  
      int i = 0, j = 0;
      // cur 指 linkedlist 的 node 位置
      // i 指 linkedlist 的 序列号位置
      // j 指 indeces 数组 的 序列号位置
  
      while(cur != null){
  
        if (j < indices.length && i == indices[j]){
          pre.next = cur.next; // 删除位置 i 上的一个节点
          cur = cur.next;
          i ++;
          j ++;
        } else {
          // pre cur i 往后移一步
          pre = cur;
          cur = cur.next;
          i ++;
        }
      }
  
      return dummy.next;
    }
  }
```
