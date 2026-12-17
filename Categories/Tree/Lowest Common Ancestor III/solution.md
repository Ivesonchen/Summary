# Lowest Common Ancestor III

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given two nodes in a binary tree, find their lowest common ancestor (the given two nodes are not guaranteed to be in the binary tree).

Return null If any of the nodes is not in the tree.

**Assumptions**

- There is no parent pointer for the nodes in the binary tree
- The given two nodes are not guaranteed to be in the binary tree

**Examples**

```text
        5
      /   \
     9     12
   /  \      \
  2    3      14
```

- The lowest common ancestor of 2 and 14 is 5
- The lowest common ancestor of 2 and 9 is 9
- The lowest common ancestor of 2 and 8 is null (8 is not in the tree)

## 推荐算法

**后序同时报告两个目标是否存在以及已找到的祖先**

这里不能遇到一个目标就停止，另一个目标可能在其下方，也可能根本不在树中。分别按引用记录两个目标是否出现。若孩子已经找齐两者，就保留孩子找到的更低祖先，否则在首次找齐时选当前节点。

时间 O(n)，递归栈和各层保留的查找结果共占 O(h) 空间，h 是树高。

## 伪代码

```text
查找(节点)：
    若为空，返回 (没见到甲, 没见到乙, 空)
    递归查找左右孩子，取回两份出现标记和祖先
    见到甲 ← 当前就是甲，或任一孩子见到甲
    见到乙 ← 当前就是乙，或任一孩子见到乙
    祖先 ← 左右孩子已确认的非空祖先，若都没有则为空
    若祖先为空且甲乙都已出现，祖先 ← 当前节点
    返回 (见到甲, 见到乙, 祖先)
返回查找(根)中的祖先，缺少任一目标时它仍为空
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	private record Found(boolean first, boolean second, TreeNode ancestor) {}

	public TreeNode lowestCommonAncestor(TreeNode root, TreeNode one, TreeNode two) {
		return find(root, one, two).ancestor();
	}

	private Found find(TreeNode node, TreeNode one, TreeNode two) {
		if (node == null) return new Found(false, false, null);
		Found left = find(node.left, one, two);
		Found right = find(node.right, one, two);
		boolean first = node == one || left.first() || right.first();
		boolean second = node == two || left.second() || right.second();
		TreeNode ancestor = left.ancestor() != null ? left.ancestor() : right.ancestor();
		if (ancestor == null && first && second) ancestor = node;
		return new Found(first, second, ancestor);
	}
}
```

## 原有笔记与解法

### 原始笔记

额外加一个 DFS检测 所有节点里面 有没有 target node

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode one, TreeNode two) {
      // write your solution here
      if(findNode(root, one) == false || findNode(root, two) == false) return null;
      
      return helper(root, one, two);
    }
  
    public boolean findNode(TreeNode root, TreeNode target){
      if(root == null || target == null) return false;
      if(root == target) return true;
  
      return findNode(root.left, target) || findNode(root.right, target);
    }
  
    public TreeNode helper(TreeNode root, TreeNode one, TreeNode two){
      if(root == null || root.key == one.key || root.key == two.key) return root;
  
      TreeNode left = helper(root.left, one, two);
      TreeNode right = helper(root.right, one, two);
  
      if(left != null && right != null) return root;
  
      return left == null ? right : left;
    }
}
```
