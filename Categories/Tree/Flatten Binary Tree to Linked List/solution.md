# Flatten Binary Tree to Linked List

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given a binary tree, flatten it to a linked list in-place.

For example, Given

```text
         1
        / \
       2   5
      / \   \
     3   4   6
```

The flattened tree should look like:

```text
   1
    \
     2
      \
       3
        \
         4
          \
           5
            \
             6
```

## 推荐算法

**按右、左、根的顺序，把原节点逐个接到链表头**

目标链表沿右指针依次经过根、左子树、右子树。反过来构造时，先把右子树接到已有后缀前，再把左子树接到右子树前。最后让根指向新链头并清空左指针，全程复用原节点。

时间 O(n)，递归栈空间 O(h)，h 是树高。原地改指针，输出没有新节点。

## 伪代码

```text
前接(节点, 后缀头)：
    若节点为空，直接返回后缀头
    右链头 ← 前接(右孩子, 后缀头)
    左链头 ← 前接(左孩子, 右链头)
    把当前节点的右指针指向左链头，左指针清空
    返回当前节点作为合并后的链头
返回前接(根, 空)
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode flatten(TreeNode root) {
		return prepend(root, null);
	}

	private TreeNode prepend(TreeNode node, TreeNode suffix) {
		if (node == null) return suffix;
		TreeNode right = prepend(node.right, suffix);
		TreeNode left = prepend(node.left, right);
		node.right = left;
		node.left = null;
		return node;
	}
}
```

## 原有笔记与解法

### 原始笔记

Post order concept

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode flatten(TreeNode root) {
      // Write your solution here
      if(root == null) return root;
  
      TreeNode newRoot = new TreeNode(-1);
      helper(root, newRoot);
  
      return newRoot.right;
    }
  
    public TreeNode helper(TreeNode cur, TreeNode newRoot){
      if(cur == null) return newRoot;
  
      newRoot.right = new TreeNode(cur.key);
      newRoot = newRoot.right;
      TreeNode temp = helper(cur.left, newRoot);
      return helper(cur.right, temp);
    }
  
}
    public TreeNode flatten(TreeNode root){
        helper(root, null);
        return root;
    }
    
    public TreeNode helper(TreeNode root, TreeNode pre){
        if(root == null) return pre;
    
        pre = helper(root.right, pre);
        pre = helper(root.left, pre);
        root.right = pre;
        root.left = null;
        pre = root;
        return pre;
    }

    /**
    1
   / \
  2   5
 / \   \
3   4   6
-----------        
pre = 5
cur = 4

    1
   / \
  2   \
 / \  |
3   4 |
     \|
      5
       \
        6
-----------        
pre = 4
cur = 3

    1
   / \
  2  |
 /|  | 
3 |  |
 \|  |
  4  |
   \ |
    5
     \
      6
-----------        
cur = 2
pre = 3

    1
   / \
  2   \
   \   \
    3   \
     \  |
      4 |
       \|
        5
         \
          6
-----------        
cur = 1
pre = 2

1
 \
  2
   \
    3
     \
      4
       \
        5
         \
          6
     */
```
