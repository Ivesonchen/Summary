# Delete Node At Index

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Delete the node at the given index for the given linked list.

**Examples**

```text
[1, 2, 3], delete at 1 --> [1, 3]

[1, 2, 3], delete at 4 --> [1, 2, 3]

[1, 2, 3], delete at 0 --> [2, 3]
```

## 推荐算法

**按下标定位前驱，让链接跨过目标节点**

删除下标 index 的节点时，需要修改的是 index − 1 的后继。把临时头放在下标 −1，删除第一个节点时也不用单独处理。删除与插入不同，前驱之后必须真的还有节点。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
下标为负时直接返回原表
从临时头朝后走 index 步，途中没有后继则保持原链
如果此时还有后继，让当前位置接到后继的下一位
返回临时头的后继，跳过的节点已不在链中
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
    public ListNode deleteNode(ListNode head, int index) {
        if (index < 0) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        for (int i = 0; i < index; i++) {
            if (prev.next == null) return head;
            prev = prev.next;
        }
        if (prev.next != null) prev.next = prev.next.next;
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
class ListNode {
  public int value;
  public ListNode next;
  public ListNode(int value) {
    this.value = value;
    next = null;
  }
}
```

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode deleteNode(ListNode head, int index) {
      // Write your solution here
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
      ListNode pre = dummy;
      ListNode cur = head;
  
      int i = 0;
      while(i < index){
        if(cur == null) break;
  
        pre = cur;
        cur = cur.next;
        i++;
      }
  
      if(cur == null) return head;
  
      pre.next = cur.next;
  
      return dummy.next;
    }
  }
```
