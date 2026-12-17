# Merge K Sorted Lists

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

Merge K sorted lists into one big sorted list in ascending order.

**Assumptions**

- ListOfLists is not null, and none of the lists is null.

## 推荐算法

**用最小堆做多路归并**

每条链只让第一个未使用的节点参加比较。堆顶就是全局最小值。取走堆顶后，只有它所在的那条链需要补上一个候选，不必重扫所有链。

k 条链共 N 个节点。时间 O(k + N log(k + 1))，额外空间 O(k)。

## 伪代码

```text
把每条非空链的表头放入最小堆，按节点值比较
建立空结果链，用尾指针记录追加位置
只要堆不为空：
    取走最小节点并追加到结果末尾
    若这个节点还有后继，就让后继代表该链重新入堆
返回去掉临时头节点的结果链
```

## Solution

```java
import java.util.*;

class ListNode {
    int value;
    ListNode next;

    ListNode(int value) {
        this.value = value;
    }
}

class Solution {
    public ListNode merge(List<ListNode> listOfLists) {
        PriorityQueue<ListNode> heads = new PriorityQueue<>(Comparator.comparingInt(n -> n.value));
        for (ListNode head : listOfLists) {
            if (head != null) heads.add(head);
        }
        ListNode dummy = new ListNode(0), tail = dummy;
        while (!heads.isEmpty()) {
            ListNode node = heads.remove();
            tail.next = node;
            tail = node;
            if (node.next != null) heads.add(node.next);
        }
        return dummy.next;
    }
}
```

## 原有笔记与解法

### 原始笔记

linkedList 自带 位置和数值信息

### 原始代码（仅供对照）

```java
public class Solution {
    public ListNode merge(List<ListNode> listOfLists) {
      // Write your solution here
      ListNode dummy = new ListNode(-1);
      ListNode res = dummy;
      PriorityQueue<ListNode> pq = new PriorityQueue<>(new Comparator<ListNode>(){
        public int compare(ListNode node1, ListNode node2){
          return node1.value - node2.value;
        }
      });
  
      for(int i = 0; i < listOfLists.size(); i++){
        pq.add(listOfLists.get(i));
      }
  
      while(!pq.isEmpty()){
        ListNode cur = pq.poll();
        if(cur.next != null) pq.add(cur.next);
        res.next = cur;
        res = res.next;
      }
  
  
      return dummy.next;
    }
  }
```
