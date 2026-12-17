# Check If Linked List Is Palindrome

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

Given a linked list, check whether it is a palindrome.

**Examples**

```text
Input:   1 -> 2 -> 3 -> 2 -> 1 -> null
```

- output: true.

```text
Input:   1 -> 2 -> 3 -> null
```

- output: false.

- Requirements:

- Space complexity must be O(1)

## 推荐算法

**反转后半段，比较两端后恢复原链**

要在常数空间内同时从两端比较，可以临时反转后半段。只比较后半段的长度，奇数长度时自动跳过中间节点。即使发现不相等，也要先恢复链表再返回。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
空链和单节点都是回文
用快慢指针找出前半段末尾，把它之后的链原地反转
一边从原表头出发，另一边从反转段的表头出发
只要反转段还有节点：
    两端值不相等时记录失败并停止比较
    否则两边同时向前移动
再次反转后半段并接回原处，返回比较结果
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
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = reverse(slow.next);
        ListNode a = head, b = second;
        boolean equal = true;
        while (b != null) {
            if (a.value != b.value) {
                equal = false;
                break;
            }
            a = a.next;
            b = b.next;
        }
        slow.next = reverse(second);
        return equal;
    }

    private ListNode reverse(ListNode node) {
        ListNode prev = null;
        while (node != null) {
            ListNode next = node.next;
            node.next = prev;
            prev = node;
            node = next;
        }
        return prev;
    }
}
```

## 原有笔记与解法

### 原始笔记

因为不能使用额外空间 所以只能锁定正确的比对位置 来依次比对 就要用到 findMid 和 reverseList

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isPalindrome(ListNode head) {
      // Write your solution here
      if(head == null || head.next == null) return true;
  
      ListNode mid = findMid(head);
  
      ListNode second = reverseList(mid.next);
  
      ListNode cur1 = head;
      ListNode cur2 = second;
  
      while(cur1 != null && cur2 != null){
        if(cur1.value != cur2.value) return false;
  
        cur1 = cur1.next;
        cur2 = cur2.next;
      }
  
      return true;
    }
  
    private ListNode reverseList(ListNode head){
      if(head == null || head.next == null) return head;
  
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
  
    private ListNode findMid(ListNode head){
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
