# Distance Of Two Nodes In Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Find distance between two given keys of a Binary Tree, no parent pointers are given. Distance between two nodes is the minimum number of edges to be traversed to reach one node from other.

**Assumptions**

- There are no duplicate keys in the binary tree.
- The given two keys are guaranteed to be in the binary tree.
- The given two keys are different.

**Examples**

```text
    1

   /  \

  2    3
```

- / \  /  \

```text
4   5 6   7

       \

         8
```

- distance(4, 5) = 2 distance(4, 6) = 4

## 推荐算法

**先找最近公共祖先，再相加两段向下的边数**

两键互异且都存在。若两侧各找到一个键，当前节点就是两条路径的分叉点。若先遇到其中一键，另一个键可能就在它下方，此时这一段距离为 0。找到最近公共祖先后，两段路径只共用这个节点，不会重复计算边。

时间 O(n)，找祖先和两次求距离各至多遍历整棵树。递归栈空间 O(h)，h 是树高。

## 伪代码

```text
找祖先(节点)：
    若为空或键等于任一目标键，直接返回该节点
    分别向左右子树查找
    两侧都有结果就返回当前节点，否则传回非空结果，两侧都空则返回空
边数(节点, 键)：
    空树返回 −1，命中目标返回 0
    先向左找，若没找到再向右找
    若孩子返回 −1，仍返回 −1，否则把孩子给出的边数加一返回
若根为空，返回 0；否则令 a ← 找祖先(根)
返回 边数(a, k1) + 边数(a, k2)
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public int distance(TreeNode root, int k1, int k2) {
		if (root == null) return 0;
		TreeNode ancestor = lca(root, k1, k2);
		return edges(ancestor, k1) + edges(ancestor, k2);
	}

	private TreeNode lca(TreeNode node, int a, int b) {
		if (node == null || node.key == a || node.key == b) return node;
		TreeNode left = lca(node.left, a, b);
		TreeNode right = lca(node.right, a, b);
		if (left != null && right != null) return node;
		return left != null ? left : right;
	}

	private int edges(TreeNode node, int target) {
		if (node == null) return -1;
		if (node.key == target) return 0;
		int distance = edges(node.left, target);
		if (distance < 0) distance = edges(node.right, target);
		return distance < 0 ? -1 : distance + 1;
	}
}
```

## 原有笔记与解法

### 原始笔记

用LCA 得出合适的 root node

```text
    用Recurision 计算 distance
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int distance(TreeNode root, int k1, int k2) {
      // Write your solution here
      if(root == null) return 0;
  
      TreeNode lca = LCA(root, k1, k2);
      int dis1 = getDistance(lca, k1, 0);
      int dis2 = getDistance(lca, k2, 0);
  
      return dis1 + dis2;
    }
  
    //Tao-Lu 经典LCA 的 写法
    public TreeNode LCA(TreeNode cur, int k1, int k2) {
      if(cur == null || cur.key == k1 || cur.key == k2) return cur;
  
      TreeNode left = LCA(cur.left, k1, k2);
      TreeNode right = LCA(cur.right, k1, k2);
  
      if(left != null && right != null) return cur;
  
      return (left != null) ? left : right;
    }
  
    public int getDistance(TreeNode cur, int target, int counter) {
      if(cur == null) return -1;
      if(cur.key == target) return counter;
  
      int leftLen = getDistance(cur.left, target, counter + 1);
      int rightLen = getDistance(cur.right, target, counter + 1);
  
      return (leftLen == -1) ? rightLen : leftLen;                                                                                                                        
    }
  }
```
