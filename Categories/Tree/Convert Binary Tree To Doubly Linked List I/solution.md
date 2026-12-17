# Convert Binary Tree To Doubly Linked List I

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given a binary tree, convert it to a doubly linked list in place (use the left pointer as previous, use the right pointer as next). The values in the nodes of the doubly linked list should follow the in-order traversal sequence of the binary tree.

**Examples**

```text
    10
   /  \
  5    15
 /
```

- 2

```text
Output:  2 <-> 5 <-> 10 <-> 15
```

## 推荐算法

**按中序取出原节点，依次接到双向链表尾部**

中序遍历的上一个节点就是链表前驱，和键值大小无关。每次把当前节点的左指针改指前驱，同时把前驱的右指针改指当前节点。记住第一个节点作为头，头尾不相连。

时间 O(n)，中序栈空间 O(h)，h 是原树高度。链表复用原节点。

## 伪代码

```text
当前节点 ← 根，头和尾均为空，准备一个空栈
只要当前节点非空或栈不为空：
    沿左链压入所有非空节点
    弹出节点，先保存它原来的右孩子
    将该节点的左指针指向尾
    若没有尾，把它设为头，否则让原尾的右指针指向它
    尾 ← 该节点，当前节点 ← 保存的右孩子
若有尾，清空它的右指针；返回头
```

## Solution

```java
import java.util.*;

class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode toDoubleLinkedList(TreeNode root) {
		TreeNode head = null, tail = null, current = root;
		Deque<TreeNode> stack = new ArrayDeque<>();
		while (current != null || !stack.isEmpty()) {
			while (current != null) {
				stack.push(current);
				current = current.left;
			}
			TreeNode node = stack.pop();
			TreeNode next = node.right;
			node.left = tail;
			if (tail == null) head = node;
			else tail.right = node;
			tail = node;
			current = next;
		}
		if (tail != null) tail.right = null;
		return head;
	}
}
```

## 原有笔记与解法

### 原始笔记

需要深刻理解一下

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode toDoubleLinkedList(TreeNode root) {
      // Write your solution here.
      if(root == null) return root;
      root = helper(root);
      while(root.left != null) {
        root = root.left;
      }
      
      return root;
    }
  
    public TreeNode helper(TreeNode cur){
      if(cur == null) return cur;
  
      if(cur.left != null){
        TreeNode left = helper(cur.left);
        while(left.right != null){
          left = left.right;
        }
        left.right = cur;
        cur.left = left;
      }
  
      if(cur.right != null){
        TreeNode right = helper(cur.right);
        while(right.left != null){
          right = right.left;
        }
        right.left = cur;
        cur.right = right;
      }
      return cur;
    } 
  }

/**

dummy -> 1st   ->  2nd					root dfs
	    <-	     <-
   	               prev	
   */
Node prev = null;
public Node treeToDoublyList(Node root) {
	if (root == null) return null;
	Node dummy = new Node(0, null, null);
	prev = dummy;
	helper(root);
	//connect head and tail
	prev.right = dummy.right;
	dummy.right.left = prev;
	return dummy.right;
}

private void helper (Node cur) {
	if (cur == null) return;
	helper(cur.left);
	prev.right = cur;
	cur.left = prev;
	prev = cur;
	helper(cur.right);
}
```
