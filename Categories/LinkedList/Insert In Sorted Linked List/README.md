# Insert In Sorted Linked List

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Insert a value in a sorted linked list.

**Examples**

```text
L = null, insert 1, return 1 -> null
L = 1 -> 3 -> 5 -> null, insert 2, return 1 -> 2 -> 3 -> 5 -> null
L = 1 -> 3 -> 5 -> null, insert 3, return 1 -> 3 -> 3 -> 5 -> null
L = 2 -> 3 -> null, insert 1, return 1 -> 2 -> 3 -> null
```

## Approach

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

## Solution

```java
public class Solution {
    public ListNode insert(ListNode head, int value) {
      // Write your solution here
      ListNode dummy = new ListNode(-1);
      dummy.next = head;
  
      ListNode cur = head;
      ListNode pre = dummy;
      // pre cur 卡住应该插入位置的两边
  
      while(true){
        if(cur == null) break;
        if(cur.value > value) break;
        else {
          pre = cur;
          cur = cur.next;
        }
      }
  
      ListNode newNode = new ListNode(value);
      pre.next = newNode;
      newNode.next = cur;
  
      return dummy.next;
    }
  }
```
