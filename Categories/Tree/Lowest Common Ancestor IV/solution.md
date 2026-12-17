# Lowest Common Ancestor IV

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given K nodes in a binary tree, find their lowest common ancestor.

**Assumptions**

- K >= 2

- There is no parent pointer for the nodes in the binary tree
- The given K nodes are guaranteed to be in the binary tree

**Examples**

```text
        5
      /   \
     9     12
   /  \      \
  2    3      14
```

- The lowest common ancestor of 2, 3, 14 is 5

- The lowest common ancestor of 2, 3, 9 is 9

## 推荐算法

**把 K 个目标放进集合，每棵子树只传回一个代表节点**

代表节点是这棵子树中所有目标的最近公共祖先。如果当前节点本身在目标集合里，它就是该子树的代表，不用再找它的后代。否则，两个非空代表要在当前节点汇合。题目保证全部目标都在树中，所以根处的代表覆盖所有目标。

用哈希集合按对象身份查找，平均时间 O(n + K)。集合占 O(K) 空间，递归栈占 O(h)，h 是树高。

## 伪代码

```text
把所有目标节点按引用放入集合
求代表(节点)：
    若为空，返回空，表示该处没有目标
    若当前节点在集合中，返回它
    左代表 ← 求代表(左孩子)，右代表 ← 求代表(右孩子)
    若左右都有代表，返回当前节点
    否则把存在的代表向上传递，若都没有就传空
返回求代表(根)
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
	public TreeNode lowestCommonAncestor(TreeNode root, List<TreeNode> nodes) {
		Set<TreeNode> targets = Collections.newSetFromMap(new IdentityHashMap<>());
		targets.addAll(nodes);
		return representative(root, targets);
	}

	private TreeNode representative(TreeNode node, Set<TreeNode> targets) {
		if (node == null || targets.contains(node)) return node;
		TreeNode left = representative(node.left, targets);
		TreeNode right = representative(node.right, targets);
		if (left != null && right != null) return node;
		return left != null ? left : right;
	}
}
```

## 原有笔记与解法

### 原始笔记

O(Log(nk))

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, List<TreeNode> nodes) {
      // Write your solution here.
      if(root == null) return root;
  
      for(TreeNode cur : nodes){
        if(root.key == cur.key) return root;
      }
  
      TreeNode left = lowestCommonAncestor(root.left, nodes);
      TreeNode right = lowestCommonAncestor(root.right, nodes);
  
      if(left != null && right != null) return root;
  
      return left == null ? right : left;
    }
  }
```
