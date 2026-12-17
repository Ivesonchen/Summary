# Connect Right Pointer To Successor

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 3 - Hard |

## Problem

Connect the node whose right child is NULL to the successor node in in-order sequence.

**Examples**

```text
     11
    /  \
  2     29
```

- /  \  /  \

```text
1   7 15  40
          /
         35
```

- the added edges are:

```text
1.right = 2

7.right = 11

15.right = 29

35.right = 15
```

## 推荐算法

**向下传递整棵子树的中序后继，只补空右指针**

中序先走左子树，再访问根，最后走右子树。左子树之后一定是当前节点，右子树之后则沿用整棵子树的后继。只有原右孩子为空时才改指针，不再沿新指针递归。按题图，35 的中序后继是 40，题例末行写成了 15。

时间 O(n)，递归栈空间 O(h)，h 是原树高度。只修改原树的空右指针。

## 伪代码

```text
连接(节点, 子树之后的节点)：
    若节点为空，结束
    若右孩子为空，让右指针指向子树之后的节点
    否则保留原右孩子，递归连接(右孩子, 子树之后的节点)
    递归连接(左孩子, 当前节点)
执行连接(根, 空)，使中序最后一个节点的右指针仍为空
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public void connect(TreeNode root) {
		link(root, null);
	}

	private void link(TreeNode node, TreeNode after) {
		if (node == null) return;
		if (node.right == null) {
			node.right = after;
		} else {
			link(node.right, after);
		}
		link(node.left, node);
	}
}
```

## 原有笔记与解法

### 原始笔记

pre 代表了一个 可以被挂靠的 点 (means 它的 右节点为空)

### 原始代码（仅供对照）

```java
public class Solution {
    TreeNode pre = new TreeNode(-1);
  
    public void connect(TreeNode root) {
      // Write your solution here.
      if(root == null) return ;
  
      connect(root.left);
  
      if(pre != null) {
        pre.right = root;
        pre = null;
      }
      if(root.right == null) pre = root;
      
      connect(root.right);
    }
  }
```
