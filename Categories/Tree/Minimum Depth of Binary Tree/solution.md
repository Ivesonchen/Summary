# Minimum Depth of Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 1 - Basic |

## Problem

Given a binary tree, find its minimum depth. The minimum depth is the number of nodes along the shortest path from the root node down to the nearest leaf node.

**Example**

- Given the below binary tree

```text
             5
          /    \
        3        8
          \
            4
```

- minimum depth is 2,path is 5→8.

## 推荐算法

**逐层找第一个左右孩子都为空的节点**

按深度从小到大出队，第一个叶子一定离根最近。只有一个孩子的节点还不是叶子，不能把缺失的另一侧当成一条更短的路径。

最坏时间 O(n)，队列空间 O(w)，w 是一层最多的节点数。

## 伪代码

```text
若根为空，返回 0
根入队，深度 ← 1
队列非空时：
    记下当前队长，只取出这么多个节点：
        若取出的节点没有任何孩子，返回当前深度
        把非空的左孩子、右孩子依次入队
    深度加一，开始处理下一层
```

## Solution

```java
import java.util.*;

class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public int minDepth(TreeNode root) {
		if (root == null) return 0;
		Queue<TreeNode> queue = new ArrayDeque<>();
		queue.add(root);
		int depth = 1;
		while (!queue.isEmpty()) {
			int size = queue.size();
			for (int i = 0; i < size; i++) {
				TreeNode node = queue.remove();
				if (node.left == null && node.right == null) return depth;
				if (node.left != null) queue.add(node.left);
				if (node.right != null) queue.add(node.right);
			}
			depth++;
		}
		return 0;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
Tao-lu   Tree 的 BFS 写法
```

### 原始代码（仅供对照）

```java
class Solution {
    public int minDepth(TreeNode root) {
        if (root == null) return 0;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int level = 0;
        while (!queue.isEmpty()) {
            level++;
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node.left == null && node.right == null) return level; // reach the first leaf node
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }
        return level;
    }
}

public class Solution {
    public int minDepth(TreeNode root) {
      // Write your solution here
      if(root == null) return 0;
  
      int leftDepth = minDepth(root.left);
      int rightDepth = minDepth(root.right);
  
      if(leftDepth == 0 || rightDepth == 0) return leftDepth + rightDepth + 1;
      return Math.min(leftDepth, rightDepth) + 1;
    }
}

  /**
   * 
#### BFS
- Shortest path; minimum depth: 想到BFS, check level by level, BFS更能确保更快找到结果
- depth definition: reach to a leaf node, where node.left == null && node.right == null
- BFS using queue, track level.

#### DFS
- Divide and Conquery一个最小值. 
- 注意处理Leaf和null: null leaf 出现的时候, 就忽略这个leaf, 直接return算有leaf
- 另一种count的方法: 用Integer.MAX_VALUE代替 null leaf，这样可以避免错误counting. (不能直接recursive)
- 这个无论如何都要走所有node, 所以dfs应该比较适合.
*/
```
