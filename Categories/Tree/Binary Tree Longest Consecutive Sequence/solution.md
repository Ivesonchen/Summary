# Binary Tree Longest Consecutive Sequence

| Field | Value |
| --- | --- |
| Category | Tree |

## Problem

Given a binary tree, find the length of the longest consecutive sequence path.

The path refers to any sequence of nodes from some starting node to any node in the tree along the parent-child connections. The longest consecutive path need to be from parent to child (cannot be the reverse).

For example,

```text
   1
    \
     3
    / \
   2   4
        \
         5
```

Longest consecutive sequence path is 3-4-5, so return 3.

```text
   2
    \
     3
    /
   2
  /
```

1 Longest consecutive sequence path is 2-3,not3-2-1, so return 2.

## 推荐算法

**后序分别计算从当前节点起步的连续长度和子树最长长度**

只能从父走向子，且每步恰好增加 1。孩子子树里最长的一段可能从更深处开始，父节点只能接上从孩子本身起步的那一段。用 long 比较相邻值，防止最大整数加一后误接最小整数。

时间 O(n)，递归栈和沿途的长度记录占 O(h) 空间，h 是树高。

## 伪代码

```text
统计(节点)：
    若为空，返回 (起步长度 0, 最长长度 0)
    先取左右孩子各自的统计结果，当前起步长度设为 1
    若左孩子值等于当前值加一，用 1 + 左起步长度更新当前起步长度
    若右孩子也满足条件，同样取较长的一条，不把两侧相加
    最长长度 ← max(当前起步长度, 左最长长度, 右最长长度)
    返回 (当前起步长度, 最长长度)
返回根的最长长度
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	private record Run(int start, int best) {}

	public int longestConsecutive(TreeNode root) {
		return measure(root).best();
	}

	private Run measure(TreeNode node) {
		if (node == null) return new Run(0, 0);
		Run left = measure(node.left);
		Run right = measure(node.right);
		long next = (long) node.key + 1;
		int start = 1;
		if (node.left != null && node.left.key == next) start = 1 + left.start();
		if (node.right != null && node.right.key == next) {
			start = Math.max(start, 1 + right.start());
		}
		return new Run(start, Math.max(start, Math.max(left.best(), right.best())));
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
Top - Down  recursion    pass counter and update global max value accordingly
```

### 原始代码（仅供对照）

```java
public class Solution {
    int length = 0;
    public int longestConsecutive(TreeNode root) {
      // Write your solution here
      helper(root, 1);
  
      return length;
    }
  
    public void helper(TreeNode cur, int counter) {
      if(cur == null) return;
  
      length = Math.max(length, counter);
  
      if(cur.left != null) {
        if(cur.left.key == cur.key + 1) helper(cur.left, counter + 1);
        else helper(cur.left, 1);
      }
  
      if(cur.right != null) {
        if(cur.right.key == cur.key + 1) helper(cur.right, counter + 1);
        else helper(cur.right, 1);
      }
    }
}
```
