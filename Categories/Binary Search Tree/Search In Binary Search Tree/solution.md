# Search In Binary Search Tree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 1 - Basic |

## Problem

Find the target key K in the given binary search tree, return the node that contains the key if K is found, otherwise return null.

**Assumptions**

- There are no duplicate keys in the binary search tree

## 推荐算法

**比较目标与当前键，每次只搜索一侧**

二叉搜索树的左子树都比根小，右子树都比根大。若目标更小，就能排除当前节点和整个右子树。目标更大时反过来。命中时返回树里的那个节点，而不是它的键值。

时间 O(h)，额外空间 O(1)。h 是树高，树退化成链时最多检查 n 个节点。

## 伪代码

```text
当前节点 ← 根
当前节点不为空时：
    若键等于目标，返回当前节点
    若目标更小，移到左孩子，否则移到右孩子
到达空位置还没命中，返回空
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode search(TreeNode root, int key) {
		TreeNode node = root;
		while (node != null) {
			if (node.key == key) return node;
			node = key < node.key ? node.left : node.right;
		}
		return null;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode search(TreeNode root, int key) {
      // Write your solution here
      if(root == null) return null;
  
      if(root.key < key){
        return search(root.right, key);
      } else if(root.key > key){
        return search(root.left, key);
      } else {
        return root;
      }
    }
}
```
