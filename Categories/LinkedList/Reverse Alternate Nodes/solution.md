# Reverse Alternate Nodes

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

Given a linked list, reverse alternate nodes and append at the end.

**Examples**

```text
Input List:    1 -> 2 -> 3 -> 4 -> 5 -> 6

Output List: 1 -> 3 -> 5 -> 6 -> 4 -> 2

Input List:    1 -> 2 -> 3 -> 4 -> 5

Output List: 1 -> 3 -> 5 -> 4 -> 2
```

## 推荐算法

**保留奇数位，倒序收集偶数位**

题目只要求反转第 2、4、6 等位置的节点。沿原链表保留奇数位，把每个新遇到的偶数位插到另一条链的最前端。最后接一次就能得到所需顺序。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若链表为空，返回空
停在第一个奇数位，偶数链先置空
只要当前奇数位后面还有节点：
    摘下它后面的偶数位，原链跳过这个节点
    把摘下的节点接到偶数链最前面
    若没有下一个奇数位就停止，否则移到下一个奇数位
将反转后的偶数链接到最后一个奇数位，返回原表头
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
    public ListNode reverseAlternate(ListNode head) {
        if (head == null) return null;
        ListNode odd = head;
        ListNode reversed = null;
        while (odd.next != null) {
            ListNode even = odd.next;
            odd.next = even.next;
            even.next = reversed;
            reversed = even;
            if (odd.next == null) break;
            odd = odd.next;
        }
        odd.next = reversed;
        return head;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode reverseAlternate(ListNode head) {
      // Write your solution here
      if(head == null || head.next == null) return head;
      ListNode first = head, second = head.next, secondHead = head.next;
  
      while(second != null && second.next != null){
        first.next = first.next.next;
        second.next = second.next.next;
  
        first = first.next;
        second = second.next;
      }
      ListNode reversed = reverseList(secondHead);
      first.next = reversed;
      
      return head;
    }
  
    private ListNode reverseList(ListNode head){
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
  }
```
