# House Robber III

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/house-robber-iii/discuss/79330/Step-by-step-tackling-of-the-problem> |

## Problem

The thief has found himself a new place for his thievery again. There is only one entrance to this area, called the "root." Besides the root, each house has one and only one parent house. After a tour, the smart thief realized that "all houses in this place forms a binary tree". It will automatically contact the police if two directly-linked houses were broken into on the same night.

Determine the maximum amount of money the thief can rob tonight without alerting the police.

Example 1:

```text
     3
    / \
   2   3
    \   \
     3   1
```

Maximum amount of money the thief can rob = 3 + 3 + 1 = 7.

Example 2:

```text
     3
    / \
   4   5
  / \   \
 1   3   1
```

Maximum amount of money the thief can rob = 4 + 5 = 9.

https://leetcode.com/problems/house-robber-iii/discuss/79330/Step-by-step-tackling-of-the-problem

## 推荐算法

**后序遍历，每棵子树返回选根和不选根的两种收益**

空树的两种收益都记为 0。选当前节点时，两个直接相连的子节点都不能选，但孙节点不受这个选择限制。不选当前节点时，左右子树互不相邻，可以各自取较好的方案。先处理两个孩子，再合并它们的结果，每个节点只计算一次。

有 n 个节点、树高为 h 时，时间 O(n)，额外空间 O(h)，包括递归栈和沿途保留的子树结果。

## 伪代码

```text
求子树收益(节点)：
    若节点为空，返回 (选根 0, 不选根 0)
    左 ← 求子树收益(左孩子)
    右 ← 求子树收益(右孩子)
    选根 ← 节点金额 + 左的不选根收益 + 右的不选根收益
    不选根 ← 左的两项较大值 + 右的两项较大值
    返回 (选根, 不选根)
计算整棵树的两项收益，返回其中较大值
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;

	TreeNode(int key) {
		this.key = key;
	}
}

class Solution {
	private record Gain(long take, long skip) {
		long best() {
			return Math.max(take, skip);
		}
	}

	public int rob(TreeNode root) {
		return Math.toIntExact(solve(root).best());
	}

	private Gain solve(TreeNode node) {
		if (node == null) return new Gain(0, 0);
		Gain left = solve(node.left);
		Gain right = solve(node.right);
		long take = node.key + left.skip() + right.skip();
		long skip = left.best() + right.best();
		return new Gain(take, skip);
	}
}
```

## 原有笔记与解法

### 原始笔记

easier for understanding

### 原始代码（仅供对照）

```java
public class Solution {
    public int rob(TreeNode root) {
        return robSub(root, new HashMap<>());
    }
  
    private int robSub(TreeNode root, Map<TreeNode, Integer> map) {
        if (root == null) return 0;
        if (map.containsKey(root)) return map.get(root);
        
        int val = 0;
        
        if (root.left != null) {
            val += robSub(root.left.left, map) + robSub(root.left.right, map);
        }
        
        if (root.right != null) {
            val += robSub(root.right.left, map) + robSub(root.right.right, map);
        }
        
        val = Math.max(val + root.key, robSub(root.left, map) + robSub(root.right, map));
        map.put(root, val);
        
        return val;
    }
  }
```
