# Maximum Path Sum Binary Tree II

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given a binary tree in which each node contains an integer number. Find the maximum possible sum from any node to any node (the start node and the end node can be the same).

**Assumptions**

- The root of the given binary tree is not null

**Examples**

```text
   -1
  /    \
2      11
     /    \
    6    -14
one example of paths could be -14 -> 11 -> -1 -> 2
```

- another example could be the node 11 itself
- The maximum path sum in the above binary tree is 6 + 11 + (-1) + 2 = 18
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

**用两侧正贡献更新任意端点的最大和，只向上传一侧**

路径可以停在当前节点，负贡献就不必接入。以当前节点为路径最高点时可以同时接左右两侧，但向父节点延伸时只能保留一侧，否则路径会分叉。候选和总包含当前值，所以全是负数时仍会选出最大的单个节点。

时间 O(n)，递归栈空间 O(h)，h 是树高。中间和用 long，最终结果按题目接口用 int 表示。

## 伪代码

```text
若树为空，返回 0；否则将最佳和初始化为根值
贡献(节点)：
    空节点返回 0
    左 ← max(0, 贡献(左孩子))
    右 ← max(0, 贡献(右孩子))
    用左 + 当前值 + 右更新全树最佳和
    返回当前值 + max(左, 右)，供父节点延伸
求出根的贡献后，返回全树最佳和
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
		long[] best = {root.key};
		gain(root, best);
		return Math.toIntExact(best[0]);
	}

	private long gain(TreeNode node, long[] best) {
		if (node == null) return 0;
		long left = Math.max(0, gain(node.left, best));
		long right = Math.max(0, gain(node.right, best));
		best[0] = Math.max(best[0], left + node.key + right);
		return node.key + Math.max(left, right);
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
      int[] res = new int[]{Integer.MIN_VALUE};
      helper(root, res);
  
      return res[0];
    }
  
    public int helper(TreeNode cur, int[] res){
      if(cur == null) return 0;
  
      int left = helper(cur.left, res);
      int right = helper(cur.right, res);
  
      int leftMax = Math.max(left, 0);              // 可以这样取 是因为不要求是 Leaf node
      int rightMax = Math.max(right, 0);
  
      res[0] = Math.max(res[0], leftMax + rightMax + cur.key);
  
      return Math.max(leftMax, rightMax) + cur.key;
    }
}
```
