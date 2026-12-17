# Remove Nth Node From End of List

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 2 - Medium |

## Problem

Given a linked list, remove the nth node from the end of list and return its head.

**Assumptions**

- If n is not valid, you do not need to do anything to the original list.
- Try to do this in one pass.

**Examples**

```text
Given linked list: 1->2->3->4->5, and n = 2.

After removing the second node from the end, the linked list becomes 1->2->3->5.
```

## 推荐算法

**固定 n 步间距，找到待删节点的前驱**

从临时头出发，先让快指针领先 n 步。当它停在最后一个节点时，慢指针后面恰好还有 n 个节点，所以只需跳过慢指针的后继。间距无法建立就不要修改原链。

链长为 L。时间 O(L)，额外空间 O(1)。

## 伪代码

```text
若 n 不为正，返回原表头
快慢指针都从临时头出发
快指针先走 n 步，若中途走到空位置，返回原表头
两者同步前进，直到快指针停在最后一个节点
让慢指针跳过它的直接后继，返回新的表头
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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (n <= 0) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = dummy, slow = dummy;
        for (int i = 0; i < n; i++) {
            fast = fast.next;
            if (fast == null) return head;
        }
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始笔记

maintaining 间隔为 n 的 两个node指针 然后 向后同时移动 当头指针撞到尾的时候 slow指针就是该删的位置

### 原始代码（仅供对照）

```java
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        
        if(head == null) return head;
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode slow = dummy, fast = dummy;
        
        for(int i = 0; i < n; i++){
            fast = fast.next;
        }
        
        while(fast.next != null){
            fast = fast.next;
            slow = slow.next;
        }
        
        slow.next = slow.next.next;//一步删除
        
        return dummy.next;
    }
    // 设置两个指针  用一个for循环来设定探测窗口宽度 然后把窗口推到最后 就得到想要删除节点的位置了
}

// O(N) 额外空间 map
public class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
      // Write your solution here
      HashMap<Integer, ListNode> map = new HashMap<>();
  
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
      ListNode cur = dummy;
      int counter = 0;
  
      while(cur != null){
        map.put(counter, cur);
        counter++;
        cur = cur.next;
      }
      map.put(counter, null);
  
      int pos = counter - n;
      if(pos < 1) return head;
  
      ListNode pre = map.get(pos - 1);
      pre.next = pre.next.next;
  
      return dummy.next;
    }
  }
```
