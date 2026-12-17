# Binary Tree Path Sum To Target II

| Field | Value |
| --- | --- |
| Category | Tree |

## Problem

Binary Tree Path Sum To Target II (Path Sum II)

Given the root of a binary tree and an integer target, return all root-to-leaf paths where the sum of the node values along the path equals target.

**Example**

```text
         5
        / \
       4   8
      /   / \
     11  13  4
    / \     / \
   7   2   5   1
  target = 22 -> [[5,4,11,2],[5,8,4,5]]
```

- 思路：DFS + 回溯。沿路径把节点值加入 currentPath 并从 target 中扣掉，
- 到达叶子节点时若剩余值恰好为 0，就把当前路径的一份拷贝加入结果。
- 递归返回前必须把自己从 currentPath 里移除（回溯），
- 否则兄弟分支会看到脏数据。

- Time  O(n^2) worst case - visiting n nodes, and copying a path costs O(n).
- Space O(h) for the recursion stack plus O(n) for the path buffer.

## 推荐算法

**深度优先遍历，在满足条件的叶子处复制路径**

左右分支可以共用一份当前路径，只要退出节点前删掉刚加入的值。结果里要放副本，否则回溯时已经找到的路径也会被改掉。先走左边，命中后仍要搜索其他分支。

设 L 为所有命中路径的节点数之和。时间 O(n + L)，路径和递归栈占 O(h) 辅助空间，输出占 O(L)，h 是树高。

## 伪代码

```text
结果和当前路径初始为空
收集(节点, 剩余)：
    若节点为空，结束本次搜索
    将节点值追加到当前路径，再从剩余中扣掉这个值
    若到达叶子且剩余为 0，把当前路径的副本加入结果
    若不是叶子，带着剩余先收集左子树，再收集右子树
    删除路径末尾的当前节点值，恢复父节点的路径
从根和 target 开始收集，返回结果
```

## Solution

```java
import java.util.*;

class TreeNode {
	int val;
	TreeNode left, right;
	TreeNode(int val) { this.val = val; }
}

class Solution {
	public List<List<Integer>> pathSum(TreeNode root, int target) {
		List<List<Integer>> paths = new ArrayList<>();
		collect(root, target, new ArrayList<>(), paths);
		return paths;
	}

	private void collect(TreeNode node, long remaining, List<Integer> path,
	                     List<List<Integer>> paths) {
		if (node == null) return;
		path.add(node.val);
		remaining -= node.val;
		if (node.left == null && node.right == null) {
			if (remaining == 0) paths.add(new ArrayList<>(path));
		} else {
			collect(node.left, remaining, path, paths);
			collect(node.right, remaining, path, paths);
		}
		path.remove(path.size() - 1);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int target) {
        List<List<Integer>> allPaths = new ArrayList<>();
        List<Integer> currentPath = new ArrayList<>();
        collectPaths(root, target, currentPath, allPaths);
        return allPaths;
    }

    private void collectPaths(TreeNode node, int remaining,
                              List<Integer> currentPath, List<List<Integer>> allPaths) {
        if (node == null) {
            return;
        }

        currentPath.add(node.val);
        remaining -= node.val;

        if (node.left == null && node.right == null && remaining == 0) {
            allPaths.add(new ArrayList<>(currentPath));
        } else {
            collectPaths(node.left, remaining, currentPath, allPaths);
            collectPaths(node.right, remaining, currentPath, allPaths);
        }

        currentPath.remove(currentPath.size() - 1);
    }
}
```
