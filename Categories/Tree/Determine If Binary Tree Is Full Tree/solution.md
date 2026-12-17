# Determine If Binary Tree Is Full Tree

| Field | Value |
| --- | --- |
| Category | Tree |

## Problem

Determine if a given binary tree is full.

A full binary tree is defined as a binary tree in which all nodes have either zero or two child nodes. Conversely, there is no node in a full binary tree, which has one child node.

If the root is null, return false.

## 推荐算法

**逐个检查节点的孩子数是否为零或二**

本题只限制每个节点的孩子数，不要求叶子在同一层。叶子本身满足条件。内部节点必须同时拥有左右孩子，而且两棵子树也要满足条件。题目单独规定空树返回假。

时间 O(n)，递归栈空间 O(h)，h 是树高。

## 伪代码

```text
判断(节点)：
    如果节点为空，返回假
    如果左右孩子都为空，返回真
    如果只有一个孩子，返回假
    先判断左子树，若不满足就返回假
    返回判断右子树的结果
从根开始判断并返回结果
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public boolean isFull(TreeNode root) {
		if (root == null) return false;
		if (root.left == null && root.right == null) return true;
		if (root.left == null || root.right == null) return false;
		return isFull(root.left) && isFull(root.right);
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
Recursion    感悟 make sure 你的返回值 cover了 所有可能出现的情况  true or false 的 情况
```

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isFull(TreeNode root) {
      // Write your solution here
      if(root == null) return false;
      if(root.left == null && root.right == null) return true;
      
      return isFull(root.left) && isFull(root.right);
    }
}
```
