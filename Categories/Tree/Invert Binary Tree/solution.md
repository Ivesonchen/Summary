# Invert Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 1 - Basic |

## Problem

Invert a binary tree.

```text
     4
   /   \
  2     7
 / \   / \
1   3 6   9
```

to

```text
     4
   /   \
  7     2
 / \   / \
9   6 3   1
```

## 推荐算法

**先翻转两棵子树，再交换它们的根**

每个节点都要交换左右方向。先保存原左子树翻转后的根，等原右子树也翻转好，再交叉接回。只改孩子指针，节点的值和整棵树的根都不变。

时间 O(n)，递归栈空间 O(h)，h 是树高。原地修改，不创建新节点。

## 伪代码

```text
翻转(节点)：
    若为空，返回空
    左 ← 翻转原左孩子得到的根
    右 ← 翻转原右孩子得到的根
    把右接到当前节点左边，把左接到右边
    返回当前节点
返回翻转(根)
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode invertTree(TreeNode root) {
		if (root == null) return null;
		TreeNode left = invertTree(root.left);
		TreeNode right = invertTree(root.right);
		root.left = right;
		root.right = left;
		return root;
	}
}
```

## 原有笔记与解法

### 原始笔记

DFS

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode invertTree(TreeNode root) {
      // Write your solution here
      if(root == null) return root;
  
      helper(root);
  
      return root;
    }
  
    public void helper(TreeNode cur){
      if(cur == null) return;
      invertTree(cur.left);
      invertTree(cur.right);
  
      TreeNode temp = cur.left;
      cur.left = cur.right;
      cur.right = temp;
    }
  }
//DFS
  class Solution {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return root;
        }
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
        
        return root;
    }
}
  /*
Thoughts:
Use a queue to keep track of nodes. Keep swapping until the queue is processed.
*/
public class Solution {
    public void invertBinaryTree(TreeNode root) {
        if (root == null) {
            return root;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()) {
            TreeNode node = queue.poll();
            TreeNode temp = node.left;
            node.left = node.right;
            node.right = temp;
            if (node.left != null) {
                queue.offer(node.left);
            }
            if (node.right != null) {
                queue.offer(node.right);
            }
        }
    }
}

 /**
  * 
#### DFS
- 简单处理swap
- recursively swap children

#### BFS
- BFS with Queue
- 每次process一个node, swap children; 然后把child加进queue里面
- 直到queue process完
  */
```
