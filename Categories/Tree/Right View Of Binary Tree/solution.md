# Right View Of Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 3 - Hard |

## Problem

Given a Binary Tree, return the right view of it. Right view of a Binary Tree is list of nodes visible when tree is visited from Right side, the order of the nodes in the list should be from top to bottom level of the original tree.

**Examples**

```text
           1
        /    \
       2      3
      / \    /  \
     4   5   6  7
    /            \
    9             8

  /  \
```

- 10  11

```text
the right view =  [1, 3, 7, 8, 11]
```

## 推荐算法

**先往右走，每个深度只记录第一个节点**

同一深度上，右子树的节点都在左子树的节点右边。先遍历右子树，就能在第一次到达某个深度时看到最右的节点。如果右边较浅，左边更深的节点仍有机会进入结果。

时间 O(n)，递归栈空间 O(h)，视图也占 O(h)，h 是树高。

## 伪代码

```text
视图 ← 空列表
访问(节点, 深度)：
    若节点为空，返回
    若深度等于视图长度，说明该层首次出现，追加节点值
    先访问(右孩子, 深度 + 1)
    再访问(左孩子, 深度 + 1)
从深度 0 访问根，返回自顶向下的视图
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
	public List<Integer> rightView(TreeNode root) {
		List<Integer> view = new ArrayList<>();
		visit(root, 0, view);
		return view;
	}

	private void visit(TreeNode node, int depth, List<Integer> view) {
		if (node == null) return;
		if (depth == view.size()) view.add(node.key);
		visit(node.right, depth + 1, view);
		visit(node.left, depth + 1, view);
	}
}
```

## 原有笔记与解法

### 原始笔记

Tao-Lu  BFS

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> rightView(TreeNode root) {
      // Write your solution here
      // bfs
      List<Integer> res = new ArrayList<>();
      if(root == null) return res;
  
      Queue<TreeNode> queue = new LinkedList<>();
      queue.offer(root);
  
      while(!queue.isEmpty()){
        int size = queue.size();
  
        for(int i = 0; i < size; i++){
          TreeNode cur = queue.poll();
          if(i == size - 1) res.add(cur.key);
  
          if(cur.left != null) queue.offer(cur.left);
          if(cur.right != null) queue.offer(cur.right);
        }
      }
  
      return res;
    }
  }
```
