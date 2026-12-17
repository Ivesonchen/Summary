# Deep Copy Linked List With Random Pointer

| Field | Value |
| --- | --- |
| Category | LinkedList |

## Problem

Each of the nodes in the linked list has another pointer pointing to a random node in the list or null. Make a deep copy of the original list.

## 推荐算法

**先复制节点，再通过原节点的身份还原两种链接**

随机指针可能指向还没走到的节点，也可能指向自己。先为每个原节点分配唯一副本，再翻译每一条边。按节点身份查找而非按数值查找，值相同的两个节点就不会合并。

平均时间 O(n)，映射表额外空间 O(n)，不修改原链。

## 伪代码

```text
建立「原节点 → 新节点」的空表
沿 next 遍历原链，为每个节点创建只含相同值的副本并登记
再次沿原链遍历每个节点：
    把副本的 next 设为原后继对应的副本
    把副本的 random 设为原随机目标对应的副本
    原链接为空时，查表结果也为空
返回原表头对应的副本
```

## Solution

```java
import java.util.*;

class RandomListNode {
    int value;
    RandomListNode next, random;

    RandomListNode(int value) {
        this.value = value;
    }
}

class Solution {
    public RandomListNode copy(RandomListNode head) {
        Map<RandomListNode, RandomListNode> copies = new IdentityHashMap<>();
        for (RandomListNode p = head; p != null; p = p.next) {
            copies.put(p, new RandomListNode(p.value));
        }
        for (RandomListNode p = head; p != null; p = p.next) {
            RandomListNode clone = copies.get(p);
            clone.next = copies.get(p.next);
            clone.random = copies.get(p.random);
        }
        return copies.get(head);
    }
}
```

## 原有笔记与解法

### 原始笔记

第一遍循环 生成所有的节点(地址) 并且和 原节点关联起来

### 原始代码（仅供对照）

```java
public class Solution {
    public RandomListNode copy(RandomListNode head) {
      // Write your solution here.
      HashMap<RandomListNode, RandomListNode> map = new HashMap<>();
  
      RandomListNode cur = head;
      while(cur != null){
        map.put(cur, new RandomListNode(cur.value));
        cur = cur.next;
      } // key 是老node  value 是 新节点
      cur = head;
  
      while(cur != null){
        map.get(cur).next = map.get(cur.next);// 然后循环遍历 把 右边的节点按照左边的节点复制
        map.get(cur).random = map.get(cur.random); // 这个后面的get 就利用到了之前map的里生成新node的意义
        cur = cur.next;
      }
  
      return map.get(head);
    }
  }
```
