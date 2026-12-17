# Maximum Path Sum Binary Tree I

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given a binary tree in which each node contains an integer number. Find the maximum possible sum from one leaf node to another leaf node. If there is no such path available, return Integer.MIN_VALUE(Java)/INT_MIN (C++).

**Examples**

```text
  -15
  /   \
2      11
     /    \
    6     14
```

- The maximum path sum is 6 + 11 + 14 = 31.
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

**只在左右都有叶子可达时合并两条路径**

孩子传回的是从孩子出发、必须走到某片叶子的最大和，即使为负也要保留。左右孩子都在时，两段相加再加当前值，才构成一条叶到叶路径。只有一侧时只能沿这一侧向上延伸，不能用空分支的 0 替换它。

时间 O(n)，递归栈空间 O(h)，h 是树高。用 long 累加，存在合法路径时假设最终答案能用 int 表示。

## 伪代码

```text
最佳叶间和 ← 未找到
到叶子(节点)：
    空节点返回 0，叶子返回自身的值
    左和、右和 ← 分别递归求两个孩子到叶子的最大和
    若只有一个孩子，返回当前值 + 该孩子的和
    用左和 + 当前值 + 右和更新最佳叶间和
    只向父节点返回当前值 + max(左和, 右和)
计算到叶子(根)
若未找到两叶路径，返回 Integer.MIN_VALUE，否则返回最佳叶间和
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
		long[] best = {Long.MIN_VALUE};
		toLeaf(root, best);
		return best[0] == Long.MIN_VALUE ? Integer.MIN_VALUE : Math.toIntExact(best[0]);
	}

	private long toLeaf(TreeNode node, long[] best) {
		if (node == null) return 0;
		if (node.left == null && node.right == null) return node.key;
		long left = toLeaf(node.left, best);
		long right = toLeaf(node.right, best);
		if (node.left == null) return node.key + right;
		if (node.right == null) return node.key + left;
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
      int[] res = new int[1];
      res[0] = Integer.MIN_VALUE;
      helper(root, res);
  
      return res[0];
    }
  
    public int helper(TreeNode cur, int[] counter){                 // 注意 counter 地址变量 的正确使用
        if(cur == null) return 0;
  
        int left = helper(cur.left, counter);                       // counter
        int right = helper(cur.right, counter);
  
        if(cur.left != null && cur.right != null){
          int sum = left + right + cur.key;
          counter[0] = Math.max(counter[0], sum);                   // counter
          return Math.max(left, right) + cur.key;                   // 要注意比较left right， 取较大者
        }
  
      return cur.left == null ? right + cur.key : left + cur.key;   // 注意这里 不能以 0 计算 缺失的分支
    }
}
```
