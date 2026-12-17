# Binary Tree Path Sum To Target I

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given a binary tree and a target sum, determine if the tree has a root-to-leaf path such that adding up all the values along the path equals the given target.

**Example**

- Given the below binary tree and target = 16,

```text
              5
             / \
            4   8
           /   / \
          1    3  4
         /  \      \
        7    2      1
```

- return true, as there exist a root-to-leaf path 5-8-3 which sum is 16.

## 推荐算法

**沿根到叶子的路径递减目标值**

每走到一个节点，就从剩余目标中扣掉它的值。必须到叶子时才检查余额是否为 0，否则会把停在内部节点的前缀也算进去。节点可能为负，余额变负不能提前放弃。

最坏时间 O(n)，递归栈空间 O(h)。h 是树高，剩余目标用 long 保存。

## 伪代码

```text
检查(节点, 还需要的和)：
    若节点为空，返回假
    剩余 ← 还需要的和 − 当前节点值
    若为叶子，返回剩余是否等于 0
    用剩余检查左子树，若成功就返回真
    否则用同一个剩余检查右子树，返回它的结果
返回检查(根, target)
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public boolean exist(TreeNode root, int target) {
		return matches(root, target);
	}

	private boolean matches(TreeNode node, long remaining) {
		if (node == null) return false;
		remaining -= node.key;
		if (node.left == null && node.right == null) return remaining == 0;
		return matches(node.left, remaining) || matches(node.right, remaining);
	}
}
```

## 原有笔记与解法

### 原始笔记

需要深刻理解 recursion 的写法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean exist(TreeNode root, int target) {
      // Write your solution here
      if(root == null) return false;
  
      if(root.left == null && root.right == null && target - root.key == 0) return true;
  
      return exist(root.left, target - root.key) || exist(root.right, target - root.key);
    }
}
```
