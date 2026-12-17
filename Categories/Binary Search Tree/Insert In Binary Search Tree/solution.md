# Insert In Binary Search Tree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 1 - Basic |

## Problem

Insert a key in a binary search tree if the binary search tree does not already contain the key. Return the root of the binary search tree.

**Assumptions**

- There are no duplicate keys in the binary search tree
- If the key is already existed in the binary search tree, you do not need to do anything

**Examples**

```text
        5
      /    \
    3        8
  /   \
 1     4
```

- insert 11, the tree becomes

```text
        5
      /    \
    3        8
  /   \        \
 1     4       11
```

- insert 6, the tree becomes

```text
        5
      /    \
    3        8
  /   \     /  \
 1     4   6    11
```

## 推荐算法

**沿查找路径走到第一个空位再插入**

沿途每次比较都缩小新键能放的范围。若中途遇到相等的键，原树保持不变。否则把新节点接到最后一个父节点下，搜索路径上的大小关系仍然成立。空树插入后，新节点就是根。

时间 O(h + 1)，额外空间 O(1)，h 是原树高度。只有键不存在时才新建一个节点。

## 伪代码

```text
若根为空，返回用新键创建的节点
从根开始，重复比较：
    若新键等于当前键，直接返回原根
    根据新键较小或较大，选左侧或右侧
    若选中的位置为空，挂上新节点，返回原根
    否则继续走向这一侧的孩子
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode insert(TreeNode root, int key) {
		if (root == null) return new TreeNode(key);
		TreeNode node = root;
		while (node.key != key) {
			if (key < node.key) {
				if (node.left == null) {
					node.left = new TreeNode(key);
					return root;
				}
				node = node.left;
			} else {
				if (node.right == null) {
					node.right = new TreeNode(key);
					return root;
				}
				node = node.right;
			}
		}
		return root;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode insert(TreeNode root, int key) {
      // Write your solution here
      if(root == null){
        return new TreeNode(key);
      }
  
      if(key > root.key) root.right = insert(root.right, key);
      else if(key < root.key) root.left = insert(root.left, key);
  
      return root;
    }
  }

class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
      TreeNode node = root;
      while (node != null) {
        // insert into the right subtree
        if (val > node.val) {
          // insert right now
          if (node.right == null) {
            node.right = new TreeNode(val);
            return root;
          }
          else node = node.right;
        }
        // insert into the left subtree
        else {
          // insert right now
          if (node.left == null) {
            node.left = new TreeNode(val);
            return root;
          }
          else node = node.left;
        }
      }
      return new TreeNode(val);
    }
  }
```
