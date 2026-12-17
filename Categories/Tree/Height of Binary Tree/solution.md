# Height of Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 1 - Basic |

## Problem

Find the height of binary tree.

**Examples**

```text
        5
      /    \
    3        8
  /   \        \
1      4        11
```

- The height of above binary tree is 3.

## 推荐算法

**后序计算从当前节点到最深叶子的节点数**

最长的向下路径只能走进一棵子树。取左右孩子传回的较大高度，再算上当前节点。空树高度为 0，因此叶子高度是 1，符合题目按层数计高的约定。

时间 O(n)，递归栈空间 O(h)。n 是节点数，h 是树高，单链时 h 等于 n。

## 伪代码

```text
求高度(节点)：
    若节点为空，返回 0
    左高 ← 求高度(左孩子)
    右高 ← 求高度(右孩子)
    向父节点返回 1 + max(左高, 右高)
返回求高度(根)
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public int findHeight(TreeNode root) {
		if (root == null) return 0;
		int left = findHeight(root.left);
		int right = findHeight(root.right);
		return 1 + Math.max(left, right);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int findHeight(TreeNode root) {
      // Write your solution here
      if(root == null) {return 0;}
  
      return 1 + Math.max(findHeight(root.left), findHeight(root.right));
    }
}

  /** 
   * 经典 recursion
   * 
   * the max tree height between left and right sub tree + 1
  */
```
