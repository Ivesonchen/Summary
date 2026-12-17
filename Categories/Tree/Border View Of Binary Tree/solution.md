# Border View Of Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |

## Problem

Given a binary tree, return its border view. The border view is defined as follow: first get all the border nodes at left side(from root and always go to the left subtree unless the left subtree does not exist until reach a leaf node), then get all the leaf nodes(from left to right), at last get all the border nodes at right side(similar to left border but from bottom to top), the list of border view should not contain duplicate nodes. Note that for the given root, if it has no left sub-tree or right sub-tree, it is considered the left border/right border, but this rule applies to only the input tree not any sub-tree of it.

Example 1:

```text
           1
        /    \
       2      3
      / \    /  \
     4   5   6  7
      \          \
       9           8
          \
            11

the border view = [1, 2, 4, 9, 11, 5, 8, 7, 3]
```

1, 2, 4, 9, 11 are the left border, 11, 5, 8, 7 are the leaf nodes, 7, 3, 1 are the right border.

Example 2:

```text
           1
            \
              3
             /  \
           4   5
            \
            6

the border view = [1 6 5 3]

In this case, the left border contains only one node [1], because the root doesn't have a left child.
```

Example 3:

```text
                  1
                /   \
              2      3
               \        \
                4       5
                /
               6

the border view = [1, 2, 4, 6, 5, 3]

In this case, the left border contains [1, 2, 4, 6].
```

## 推荐算法

**依次收集根、左边界、全部叶子和倒序的右边界**

根只记一次。左边界从根的左孩子出发，若根缺左孩子就跳过这段，不能从根转到右边补。进入左子树后才允许缺左走右，右边界同理。两段边界都跳过叶子，叶子统一从左到右记录，不会重复同一节点。

时间 O(n)，递归栈空间 O(h)，结果占 O(b)。h 是树高，b 是边界节点数。

## 伪代码

```text
若树为空，返回空列表，否则先记录根
从根的左孩子开始，只要当前节点存在且不是叶子：
    记录当前值，然后优先走左孩子，没有时走右孩子
分别遍历根的左、右子树，遇叶子就记录，内部节点先遍历左边再遍历右边
收集右边界(节点)：
    若为空或为叶子，直接返回
    优先递归到右孩子，没有右孩子才递归到左孩子
    从孩子返回后再记录当前值
从根的右孩子收集右边界，返回记录的列表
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
	public List<Integer> borderView(TreeNode root) {
		List<Integer> border = new ArrayList<>();
		if (root == null) return border;
		border.add(root.key);
		TreeNode node = root.left;
		while (node != null && !leaf(node)) {
			border.add(node.key);
			node = node.left != null ? node.left : node.right;
		}
		leaves(root.left, border);
		leaves(root.right, border);
		rightBoundary(root.right, border);
		return border;
	}

	private boolean leaf(TreeNode node) {
		return node.left == null && node.right == null;
	}

	private void leaves(TreeNode node, List<Integer> border) {
		if (node == null) return;
		if (leaf(node)) {
			border.add(node.key);
			return;
		}
		leaves(node.left, border);
		leaves(node.right, border);
	}

	private void rightBoundary(TreeNode node, List<Integer> border) {
		if (node == null || leaf(node)) return;
		rightBoundary(node.right != null ? node.right : node.left, border);
		border.add(node.key);
	}
}
```

## 原有笔记与解法

### 原始笔记

muti DFS

### 原始代码（仅供对照）

```java
public class Solution {
    List<Integer> res = new ArrayList<>();
  
    public List<Integer> borderView(TreeNode root) {
      // Write your solution here
      if(root == null) return res;
      res.add(root.key);
      printBoundaryLeft(root.left);
      printLeaves(root.left);
      printLeaves(root.right);
      printBoundaryRight(root.right);
      return res;
    }
  
    public void printBoundaryLeft(TreeNode cur){
      if(cur == null) return;
      if(cur.left != null){
        // to ensure top down order, print the node 
        // before calling itself for left subtree 
        res.add(cur.key);
        printBoundaryLeft(cur.left);
      } else if(cur.right != null){
        res.add(cur.key);
        printBoundaryLeft(cur.right);
      }
      // do nothing if it is a leaf node, this way we avoid 
      // duplicates in output 
    }
  
    public void printBoundaryRight(TreeNode cur){
      if(cur == null) return;
      if(cur.right != null){
              // to ensure bottom up order, first call for right 
              // subtree, then print this node 
        printBoundaryRight(cur.right);
        res.add(cur.key);
      } else if(cur.left != null){
        printBoundaryRight(cur.left);
        res.add(cur.key);
      }
      // do nothing if it is a leaf node, this way we avoid 
      // duplicates in output 
    }
  
    public void printLeaves(TreeNode cur){
      if(cur == null) return;
      
      printLeaves(cur.left);
      if(cur.left == null && cur.right == null) res.add(cur.key);
      printLeaves(cur.right);
    }
  }
```
