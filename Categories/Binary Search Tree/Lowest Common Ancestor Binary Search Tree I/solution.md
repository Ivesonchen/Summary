# Lowest Common Ancestor Binary Search Tree I

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/solution/> |

## Problem

Given two keys in a binary search tree, find their lowest common ancestor.

**Assumptions**

- There is no parent pointer for the nodes in the binary search tree

- There are no duplicate keys in the binary search tree

- The given two nodes are guaranteed to be in the binary search tree

**Examples**

```text
        5

      /   \

     2     12

   /  \      \

  1    3      14
```

- The lowest common ancestor of 1 and 14 is 5

- The lowest common ancestor of 1 and 3 is 2 https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/solution/

## 推荐算法

**沿两个键共同的查找方向前进，遇到分叉就停**

题目保证两键存在。若当前键小于两者，两条搜索路径都向右；若大于两者，两条路径都向左。第一次遇到键落在两者闭区间内的节点，路径就在这里分开，或者其中一条在这里结束。这正是最近公共祖先。

时间 O(h)，额外空间 O(1)，h 是树高。

## 伪代码

```text
小键 ← min(p, q)，大键 ← max(p, q)
从根开始，当前节点非空时：
    若当前键小于小键，转向右孩子
    若当前键大于大键，转向左孩子
    否则返回当前节点，包括它等于某个目标的情况
走到空位置则返回空
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode lca(TreeNode root, int p, int q) {
		int low = Math.min(p, q);
		int high = Math.max(p, q);
		TreeNode node = root;
		while (node != null) {
			if (node.key < low) node = node.right;
			else if (node.key > high) node = node.left;
			else return node;
		}
		return null;
	}
}
```

## 原有笔记与解法

### 原始笔记

recursive

### 原始代码（仅供对照）

```java
public class Solution {
    //根据 bst 的 特点
    public TreeNode lca(TreeNode root, int p, int q) {
      if(root == null) return null;
  
      if(root.key < p && root.key < q){
        return lca(root.right, p, q);
      } else if(root.key > p && root.key > q){
        return lca(root.left, p, q);
      } else {
        return root;
      }
    }
}

//itrative
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        // Value of p
        int pVal = p.val;

        // Value of q;
        int qVal = q.val;

        // Start from the root node of the tree
        TreeNode node = root;

        // Traverse the tree
        while (node != null) {

            // Value of ancestor/parent node.
            int parentVal = node.val;

            if (pVal > parentVal && qVal > parentVal) {
                // If both p and q are greater than parent
                node = node.right;
            } else if (pVal < parentVal && qVal < parentVal) {
                // If both p and q are lesser than parent
                node = node.left;
            } else {
                // We have found the split point, i.e. the LCA node.
                return node;
            }
        }
        return null;
    }
}

// 传统LCA的做法 no need
public TreeNode lca(TreeNode root, int p, int q) {
    // Write your solution here
    if(root == null) return null;

    if(root.key == p || root.key == q) return root;

    TreeNode left = lca(root.left, p, q);
    TreeNode right = lca(root.right, p, q);

    if(left != null && right != null) return root;

    return left == null ? right : left;
  }
```
