# Delete In Binary Search Tree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 1 - Basic |

## Problem

Delete the target key K in the given binary search tree if the binary search tree contains K. Return the root of the binary search tree.

Find your own way to delete the node from the binary search tree, after deletion the binary search tree's property should be maintained.

**Assumptions**

- There are no duplicate keys in the binary search tree

- The smallest larger node is first candidate after deletion

## 推荐算法

**递归返回删除后的子树根，双孩子节点用中序后继替代**

只有一个孩子时，孩子可以直接接替原位置。两侧都非空时，题目优先选较大键中最小的那个，也就是右子树最左节点。先从右子树删除它并保留它原来的右孩子，再把它接到原根的位置，避免同一节点出现两次。

时间 O(h)，递归栈空间 O(h)，h 是树高。只移动原节点，不新建节点。

## 伪代码

```text
删除(根, 目标)：
    若根为空，返回空
    若目标更小，左孩子 ← 删除(左孩子, 目标)，返回根
    若目标更大，右孩子 ← 删除(右孩子, 目标)，返回根
    已命中：若左侧为空，返回右孩子；若右侧为空，返回左孩子
    从右孩子不断向左，找到后继
    剩余右树 ← 删除(右孩子, 后继的键)
    将原左树和剩余右树分别接到后继的左右两边
    返回后继作为新的子树根
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode deleteTree(TreeNode root, int key) {
		if (root == null) return null;
		if (key < root.key) {
			root.left = deleteTree(root.left, key);
			return root;
		}
		if (key > root.key) {
			root.right = deleteTree(root.right, key);
			return root;
		}
		if (root.left == null) return root.right;
		if (root.right == null) return root.left;
		TreeNode successor = root.right;
		while (successor.left != null) successor = successor.left;
		TreeNode right = deleteTree(root.right, successor.key);
		successor.left = root.left;
		successor.right = right;
		return successor;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode deleteTree(TreeNode root, int key) {
      if (root == null) {
        return null;
      }
      
      if (root.key < key) {
        root.right = deleteTree(root.right, key);
      }
      else if (root.key > key) {
        root.left = deleteTree(root.left, key);
      }
      else {
        if (root.left == null && root.right == null) {
          return null;
        }
        else if (root.left == null || root.right == null) {
          return root.left == null ? root.right : root.left;
        }
        else {
          TreeNode smallest = findSmallest(root.right);
          root.key = smallest.key;
          root.right = deleteTree(root.right, smallest.key);
        }
      }
      return root;
    }
    
    private TreeNode findSmallest(TreeNode root) {
      while (root.left != null) {
        root = root.left;
      }
      return root;
    }
  }

  public TreeNode deleteNode(TreeNode root, int key) {
    if (root == null) return null;
    
    if (root.val > key) {
        root.left = deleteNode(root.left, key);
    } else if (root.val < key) {
        root.right = deleteNode(root.right, key);
    } else {
        if (root.left == null) return root.right;
        if (root.right == null) return root.left;
        
        TreeNode rightSmallest = root.right;
        while (rightSmallest.left != null) rightSmallest = rightSmallest.left;
        rightSmallest.left = root.left;
        return root.right;
    }
    return root;
}
```
