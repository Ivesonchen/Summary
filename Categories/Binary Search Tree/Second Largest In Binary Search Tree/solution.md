# Second Largest In Binary Search Tree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 1 - Basic |

## Problem

Find the second largest key in the given binary search tree.

If there does not exist the second largest key, return Integer.MIN_VALUE.

**Assumptions**

- The given binary search tree is not null.

**Examples**

```text
    2

  /   \

 1     4

      /

    3
```

- the second largest key is 3.

## 推荐算法

**先找最右节点，再找它的中序前驱**

最大键就在最右节点。若它有左子树，次大键是那棵子树中最靠右的键，比最大节点的父键还大。若没有左子树，沿右链走来的最后一个父节点就是前驱。只有一个节点时两处都找不到。

时间 O(h)，只沿一条向下的路径查找，额外空间 O(1)，h 是树高。

## 伪代码

```text
若树为空，返回 Integer.MIN_VALUE
从根一直向右走，每走一步都记下刚经过的父节点
到达最大节点后：
    若它有左孩子，先向左走一步，再一直向右走到底，返回该键
    若没有左孩子但存在父节点，返回父节点的键
    否则返回 Integer.MIN_VALUE
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public int secondLargest(TreeNode root) {
		if (root == null) return Integer.MIN_VALUE;
		TreeNode parent = null, node = root;
		while (node.right != null) {
			parent = node;
			node = node.right;
		}
		if (node.left != null) {
			node = node.left;
			while (node.right != null) node = node.right;
			return node.key;
		}
		return parent == null ? Integer.MIN_VALUE : parent.key;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {

    public int secondLargest(TreeNode root) {
  
      return helper(root, Integer.MIN_VALUE, false);
    }
  
    public int helper(TreeNode cur, int sec, boolean wentLeft){
      if(cur.right != null){
        return helper(cur.right, cur.key, wentLeft);
      } else if (cur.left != null) {
        if(wentLeft == false) return helper(cur.left, cur.key, true);
        else return cur.key;
      } else {
        if(wentLeft) return cur.key;
        else return sec;
      }
    }
}
```
