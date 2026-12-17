# Reverse Binary Tree Upside Down

| Field | Value |
| --- | --- |
| Category | Tree |

## Problem

Given a binary tree where all the right nodes are leaf nodes, flip it upside down and turn it into a tree with left leaf nodes as the root.

**Examples**

```text
        1

      /    \

    2        5

  /   \

3      4
```

- is reversed to

```text
        3

      /    \

    2        4

  /   \

1      5
```

## 推荐算法

**反转最左侧的链，把父节点和原右兄弟分别接到左、右**

按题图，原来 2 的左孩子 3 成为新根，3 的左孩子是 2，右孩子是 4。沿左链下行前，先保存下一步要用的左孩子和右叶子，再把当前节点改接到上一层。若左链尽头不是叶子，就没有题设所需的新根，保留原树以免丢节点。

时间 O(h)，只沿左链走两遍，h 是树高。额外空间 O(1)，复用全部节点。

## 伪代码

```text
若树为空，返回空
沿左链找到尽头，若它还有右孩子，返回原根
当前 ← 根，原父节点和原右兄弟都设为空
当前不为空时：
    暂存当前的左孩子和右孩子
    当前的左指针改指原父节点，右指针改指原右兄弟
    下一轮的原父节点 ← 当前，原右兄弟 ← 暂存的右孩子
    当前 ← 暂存的左孩子
返回最后处理的节点作为新根
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode reverse(TreeNode root) {
		if (root == null) return null;
		TreeNode end = root;
		while (end.left != null) end = end.left;
		if (end.right != null) return root;

		TreeNode current = root, parent = null, sibling = null;
		while (current != null) {
			TreeNode left = current.left;
			TreeNode right = current.right;
			current.left = parent;
			current.right = sibling;
			parent = current;
			sibling = right;
			current = left;
		}
		return parent;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode reverse(TreeNode root) {
      // Write your solution here
      if(root == null || root.left == null) return root;
  
      TreeNode newRoot = reverse(root.left);
  
      root.left.left = root;
      root.left.right = root.right;
      root.left = null;
      root.right = null;
  
      return newRoot;
    }
}

public TreeNode upsideDownBinaryTree(TreeNode root) {
    TreeNode curr = root;
    TreeNode next = null;
    TreeNode temp = null;
    TreeNode prev = null;
    
    while(curr != null) {
        next = curr.left;
        
        // swapping nodes now, need temp to keep the previous right child
        curr.left = temp;
        temp = curr.right;
        curr.right = prev;
        
        prev = curr;
        curr = next;
    }
    return prev;
}  

/**
        1                             1

      /    \                   (new)/    \(delete)

    2        5      ---->        2    ->   5

  /   \                   (new)/    \ (delete) 

3      4                     3  ->   4
*/
```
