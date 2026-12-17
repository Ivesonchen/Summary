# Longest Ascending Path Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Determine the length of the longest ascending path in the binary tree. A valid path is a part of the path from root to any of the leaf nodes.

**Examples**

```text
        5
      /    \
    3        2
  /   \        \
1      0        11
the longest ascending path is 2 -> 11, length is 2.
```

- How is the binary tree represented?
- We use the level order traversal sequence with a special symbol "#" denoting the null node.
- For Example:

```text
The sequence [1, 2, 3, #, #, 4] represents the following binary tree:

    1
  /   \
 2     3
      /
    4
```

## 推荐算法

**向下传递到当前节点为止的严格递增长度**

路径可以从中途开始。孩子值只要大于父值就能接上，不要求恰好大 1。相等或变小时，从孩子重新计 1。左右孩子各自延伸同一段前缀，不能把两边的长度相加。

时间 O(n)，递归栈空间 O(h)，h 是树高。

## 伪代码

```text
若根为空，返回 0；否则从根开始，当前长度为 1
求最长(节点, 当前长度)：
    最佳 ← 当前长度
    依次处理非空的左、右孩子：
        若孩子值大于当前值，新长度 ← 当前长度 + 1，否则新长度 ← 1
        用求最长(孩子, 新长度)更新最佳
    向上返回最佳
返回根处求得的最长长度
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public int longest(TreeNode root) {
		return root == null ? 0 : longestFrom(root, 1);
	}

	private int longestFrom(TreeNode node, int length) {
		int best = length;
		for (TreeNode child : new TreeNode[] {node.left, node.right}) {
			if (child == null) continue;
			int next = child.key > node.key ? length + 1 : 1;
			best = Math.max(best, longestFrom(child, next));
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int longest(TreeNode root) {
      // Write your solution here
      if(root == null) return 0;
      int[] res = new int[1];
  
      helper(root, 1, res);
      
      return res[0];
    }
  
    public void helper(TreeNode cur, int counter, int[] res){
      if(cur == null) return;
  
      res[0] = Math.max(counter, res[0]);
  
      if(cur.left != null){
        if(cur.left.key <= cur.key) helper(cur.left, 1, res);
        else helper(cur.left, counter + 1, res);
      }
  
      if(cur.right != null){
        if(cur.right.key <= cur.key) helper(cur.right, 1, res);
        else helper(cur.right, counter + 1, res);
      }
    }
  }
```
