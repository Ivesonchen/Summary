# Add Two Numbers

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

You are given two linked lists representing two non-negative numbers. The digits are stored in reverse order and each of their nodes contain a single digit. Add the two numbers and return it as a linked list.

**Example**

```text
Input: (2 -> 4 -> 3) + (5 -> 6 -> 4)

Output: 7 -> 0 -> 8
```

## 推荐算法

**低位在前，逐位相加并把进位传向后面**

两条链都是从个位开始，读取顺序正好就是竖式加法的计算顺序。短链用完后视为补零。两条链都用完时也要检查进位，否则 99 加 1 会少一个最高位。

时间 O(max(m, n))，除结果链外额外空间 O(1)。

## 伪代码

```text
准备一条结果链，进位从 0 开始
只要任一输入还有数字，或者存在进位：
    本位和 ← 上一位的进位
    对每条未用完的链，加上当前数字并向后移动
    把本位和的个位追加到结果末尾
    本位和除以 10 的整数部分留给下一位
返回结果链的第一个数字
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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0), tail = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.value;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.value;
                l2 = l2.next;
            }
            tail.next = new ListNode(sum % 10);
            tail = tail.next;
            carry = sum / 10;
        }
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始笔记

这个是往 l1 上累加

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
      // Write your solution here
          if(l1 == null) return l2;
          if(l2 == null) return l1;
  
          ListNode cur1 = l1;
          ListNode pre1 = new ListNode(-1);
          pre1.next = cur1;
          
          ListNode cur2 = l2;
  
          int carry = 0;
  
          while(cur1 != null && cur2 != null){
            int sum = cur1.value + cur2.value + carry;
  
            cur1.value = sum % 10;
            carry = sum / 10;
            pre1 = cur1;
            cur1 = cur1.next;
            cur2 = cur2.next;
          }
  
          while(cur1 != null){
            int sum = cur1.value + carry;
  
            cur1.value = sum % 10;
            carry = sum / 10;
            pre1 = cur1;
            cur1 = cur1.next;
          }
  
          while(cur2 != null){
            int sum = cur2.value + carry;
  
            carry = sum / 10;
            pre1.next = new ListNode(sum % 10);
              
            cur2 = cur2.next;
            pre1 = pre1.next;
          }
  
          if(carry >= 1) pre1.next = new ListNode(carry);
  
          return l1;
    }
  }
// 这个是构建新的linkedlist 来存储结果
      public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        
        ListNode cur1 = l1, cur2 = l2, cur = dummy;
        int sum = 0;
        
        //新建一个linkedlist    三个指针在扫描  然后去处理进位的事情。
        while(cur1 != null || cur2 != null){
            if(cur1 != null){
                sum += cur1.val;
                cur1 = cur1.next;
            }
            
            if(cur2 != null){
                sum += cur2.val;
                cur2 = cur2.next;
            }
            
            
            cur.next = new ListNode(sum % 10);
            sum = sum / 10;
            cur = cur.next;
        }
        
        if(sum == 1){
            cur.next = new ListNode(sum);
        }
        return dummy.next;
    }
```
