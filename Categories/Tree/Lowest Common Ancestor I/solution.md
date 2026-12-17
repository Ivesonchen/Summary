# Lowest Common Ancestor I

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given two nodes in a binary tree, find their lowest common ancestor.

**Assumptions**

- There is no parent pointer for the nodes in the binary tree

- The given two nodes are guaranteed to be in the binary tree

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

## 推荐算法

**用左右子树传回的节点定位最近公共祖先**

题目保证两个目标都在树里，按节点本身比较，不靠键值。遇到目标时就能返回它，即使另一目标在其下方，它也正是答案。否则，两侧都有结果说明目标分居两边，只有一侧有结果就把那一侧的候选传上去。

时间 O(n)，递归栈空间 O(h)，h 是树高。

## 伪代码

```text
从根开始查找两个目标：
    若子树为空，返回空
    若当前节点就是任一目标，返回当前节点
    先查左子树，再查右子树，取得两侧的候选
    若两侧都不为空，返回当前分叉节点
    否则返回唯一非空的候选，两侧都空则返回空
根处返回的节点就是最近公共祖先
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode lowestCommonAncestor(TreeNode root, TreeNode one, TreeNode two) {
		if (root == null || root == one || root == two) return root;
		TreeNode left = lowestCommonAncestor(root.left, one, two);
		TreeNode right = lowestCommonAncestor(root.right, one, two);
		if (left != null && right != null) return root;
		return left != null ? left : right;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root,
        TreeNode one, TreeNode two) {
      // Write your solution here.
      if(root == null) return null;
      if(root.key == one.key || root.key == two.key) return root;
  
      TreeNode left = lowestCommonAncestor(root.left, one, two);
      TreeNode right = lowestCommonAncestor(root.right, one, two);
  
      if(left != null && right != null) return root;
      return left == null ? right : left;
    }
}

/**
 * Recursion 
 * 将找到的目标往上返回       不同的case  如果同时找到了 就返回 那个父节点
 * 
 * 从下向上传值
 */
```
