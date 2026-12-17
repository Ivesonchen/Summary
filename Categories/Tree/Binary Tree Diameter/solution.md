# Binary Tree Diameter

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given a binary tree in which each node contains an integer number. The diameter is defined as the longest distance from

one leaf node to another leaf node. The distance is the number of nodes on the path.

If there does not exist any such paths, return 0.

**Examples**

```text
    5
  /    \
2      11
     /    \
    6     14
```

- The diameter of this tree is 4 (2 → 5 → 11 → 14)

## 推荐算法

**后序同时计算到叶子的高度和两叶之间的最长路径**

这里按节点数计长，两个端点都必须是叶子。只有左右子树都非空，才能用左右高度加一组成经过当前节点的候选路径。传给父节点的高度只能沿一侧延伸，而子树里已经找到的直径也要保留。

时间 O(n)，递归栈和沿途保留的结果共占 O(h) 空间，h 是树高。

## 伪代码

```text
统计(节点)：
    空树返回 (高度 0, 直径 0)
    先统计左子树，再统计右子树，各得到一对高度和直径
    最长 ← 两侧直径中较大者
    若两侧高度都大于 0：
        最长 ← max(最长, 左高 + 1 + 右高)
    返回 (1 + max(左高, 右高), 最长)
返回根的直径，若找不到两片不同的叶子则为 0
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	private record Stats(int height, int diameter) {}

	public int diameter(TreeNode root) {
		return measure(root).diameter();
	}

	private Stats measure(TreeNode node) {
		if (node == null) return new Stats(0, 0);
		Stats left = measure(node.left);
		Stats right = measure(node.right);
		int best = Math.max(left.diameter(), right.diameter());
		if (left.height() > 0 && right.height() > 0) {
			best = Math.max(best, left.height() + 1 + right.height());
		}
		return new Stats(1 + Math.max(left.height(), right.height()), best);
	}
}
```

## 原有笔记与解法

### 原始笔记

leaf node  到 leaf node

### 原始代码（仅供对照）

```java
public class Solution {
    public int diameter(TreeNode root) {
      // Write your solution here
      int[] res = new int[1];
  
      if(root == null) return 0;
  
      helper(root, res);
  
      return res[0];
    }
  
    public int helper(TreeNode cur, int[] res) {
      if(cur == null) return 0;
  
      int left = helper(cur.left, res);
      int right = helper(cur.right, res);
  
      if(left != 0 && right != 0) {                 // 一定要排除cur是叶子节点的情况
        res[0] = Math.max(res[0], left + right + 1);   // 一直在每个有父节点的地方 比较左腿加右腿 + 1 的长度 
      }
      return Math.max(left, right)  + 1;
    }
}

  /**
   * res = leftSubTreeDepth + rightSubTreeDepth     through root node
   */
```
