# Merge Two Sorted Linked Lists

| Field | Value |
| --- | --- |
| Category | LinkedList |
| Group | 1 - Basic |

## Problem

Merge two sorted lists into one large sorted list.

**Examples**

```text
L1 = 1 -> 4 -> 6 -> null, L2 = 2 -> 5 -> null, merge L1 and L2 to 1 -> 2 -> 4 -> 5 -> 6 -> null
L1 = null, L2 = 1 -> 2 -> null, merge L1 and L2 to 1 -> 2 -> null
L1 = null, L2 = null, merge L1 and L2 to null
```

## 推荐算法

**归并两条有序链，始终取较小的头节点**

每条链最小的剩余元素一定是它的头节点，所以只比较两个头就能决定下一位。相等时先取第一条链。任一链用完，另一条链整体已经排好序。

时间 O(m + n)，额外空间 O(1)，复用两条链的节点。

## 伪代码

```text
用临时头节点建立一条空结果链
当两条链都还有节点：
    比较两个头，把较小的那个接到结果末尾，相等时先取第一条
    只让被选中的链前进一步，然后更新结果尾指针
把尚未用完的链整段接到结果末尾
返回临时头节点的后继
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
    public ListNode merge(ListNode one, ListNode two) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (one != null && two != null) {
            if (one.value <= two.value) {
                tail.next = one;
                one = one.next;
            } else {
                tail.next = two;
                two = two.next;
            }
            tail = tail.next;
        }
        tail.next = one != null ? one : two;
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode merge(ListNode one, ListNode two) {
      // Write your solution here
      ListNode res = new ListNode(-1);
      ListNode cur = res;
  
      ListNode curOne = one;
      ListNode curTwo = two;
  
      while(curOne != null && curTwo != null){
        int valueOne = curOne.value;
        int valueTwo = curTwo.value;
  
        if(valueOne <= valueTwo){
          cur.next = curOne;
          curOne = curOne.next;
          cur = cur.next;
        } else {
          cur.next = curTwo;
          curTwo = curTwo.next;
          cur = cur.next;
        }
      }
  
      while(curOne != null){
        cur.next = curOne;
        curOne = curOne.next;
        cur = cur.next;
      }
      while(curTwo != null){
        cur.next = curTwo;
        curTwo = curTwo.next;
        cur = cur.next;
      }
  
      return res.next;
    }
  
    public ListNode merge(ListNode one, ListNode two){
      if(one == null) return two;
      if(two == null) return one;
  
      if(one.value <= two.value){
        one.next = merge(one.next, two);
        return one;
      } else {
        two.next = merge(one, two.next);
        return two;
      }
    }
  }
```
