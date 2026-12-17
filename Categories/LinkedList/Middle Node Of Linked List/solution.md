# Middle Node Of Linked List

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 2 - Medium |

## Problem

Find the middle node of a given linked list.

**Examples**

```text
L = null, return null
L = 1 -> null, return 1
L = 1 -> 2 -> null, return 1
L = 1 -> 2 -> 3 -> null, return 2
L = 1 -> 2 -> 3 -> 4 -> null, return 2
```

## 推荐算法

**快慢指针，偶数长度取左中点**

每当快指针还能完整走两步，慢指针才走一步。这样有四个节点时，快指针到第三个节点就停下，慢指针正好落在第二个，而不是第三个。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
空表没有中点，返回空
慢指针和快指针都从表头出发
只要快指针前方还有两个节点：
    慢指针走一步，快指针走两步
返回慢指针所在的节点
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
    public ListNode middleNode(ListNode head) {
        if (head == null) return null;
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode middleNode(ListNode head) {
      // Write your solution here
      if(head == null) return head;
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
      ListNode slow = dummy;
      ListNode fast = dummy;
  
      while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
      }
  
      return slow;
    }
  }
```
