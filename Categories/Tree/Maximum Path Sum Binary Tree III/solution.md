# Maximum Path Sum Binary Tree III

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given a binary tree in which each node contains an integer number. Find the maximum possible subpath sum(both the starting and ending node of the subpath should be on the same path from root to one of the leaf nodes, and the subpath is allowed to contain only one node).

**Assumptions**

- The root of given binary tree is not null

**Examples**

```text
   -5
  /   \
2      11
     /    \
    6     14
           /
        -3
```

- The maximum path sum is 11 + 14 = 25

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

**自顶向下维护恰好在当前节点结束的最大和**

两个端点必须在同一条根到叶子的路径上，不能把左右分支接在一起。若父节点传来的和为正，就延续这一段，否则从当前节点重新开始。递归返回时比较各处的终点，不能只看叶子。

时间 O(n)，递归栈空间 O(h)，h 是树高。沿途使用 long，假设最大和在 int 范围内。

## 伪代码

```text
若根为空，返回 0
搜索(节点, 以父节点结尾的最大和)：
    空子树没有合法终点，返回负无穷
    当前和 ← 节点值 + max(0, 以父节点结尾的最大和)
    把当前和分别传给左右孩子，得到两侧各自找到的最佳和
    返回当前和、左侧最佳和、右侧最佳和中的最大值
返回搜索(根, 0)
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public int maxPathSum(TreeNode root) {
		if (root == null) return 0;
		return Math.toIntExact(search(root, 0L));
	}

	private long search(TreeNode node, long previous) {
		if (node == null) return Long.MIN_VALUE;
		long endingHere = node.key + Math.max(0, previous);
		long left = search(node.left, endingHere);
		long right = search(node.right, endingHere);
		return Math.max(endingHere, Math.max(left, right));
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int maxPathSum(TreeNode root) {
      // Write your solution here
      if(root == null) return 0;
      int[] result = new int[]{Integer.MIN_VALUE};
  
      helper(root, 0, result);
  
      return result[0];
    }
  
    public void helper(TreeNode root, int pre, int[] result){
      if(root == null) return;
  
      if(pre <= 0) pre = root.key; // reset;
      else pre += root.key;
  
      result[0] = Math.max(result[0], pre);
      helper(root.left, pre, result);
      helper(root.right, pre, result);
    }
  }
```
