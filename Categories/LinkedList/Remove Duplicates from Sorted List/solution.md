# Remove Duplicates from Sorted List

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 2 - Medium |

## Problem

Given a sorted linked list, delete all duplicates such that each element appear only once.

```text
Input: 1->1->2

Output: 1->2
```

## 推荐算法

**把有序链中的每个等值段压缩为一个节点**

有序意味着相同的值一定挨在一起。每段保留第一次出现的节点，只要它的后继仍然同值，就跳过后继。遇到不同值才开始处理下一段。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
从第一个节点开始，把它作为当前值的代表
只要代表和它的后继都存在：
    如果两者同值，绕过后继，保留代表
    否则移动到下一个节点，让它代表新的值
返回原表头，每个值只剩一个节点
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
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.value == cur.next.value) cur.next = cur.next.next;
            else cur = cur.next;
        }
        return head;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
Tao-Lu     双指针 循环寻找 duplicate 区间
```

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode removeDup(ListNode head) {
      // Write your solution here
  
      if(head == null || head.next == null) return head;
  
      ListNode cur = head;
  
      while(cur != null){
        ListNode next = cur.next;
  
        if(next == null) break;
  
        if(cur.value != next.value){
          cur = cur.next;
        } else {
          while(next != null && next.value == cur.value){
            next = next.next;
          }
          cur.next = next;
          cur = cur.next;
        }
      }
      return head;
    }
  }
```
