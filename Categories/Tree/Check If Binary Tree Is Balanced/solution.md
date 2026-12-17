# Check If Binary Tree Is Balanced

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 1 - Basic |

## Problem

Check if a given binary tree is balanced. A balanced binary tree is one in which the depths of every node’s left and right subtree differ by at most 1.

**Examples**

```text
        5
      /    \
    3        8
  /   \        \
1      4        11
```

- is balanced binary tree,

```text
        5
      /
    3
  /   \
1      4
```

- is not balanced binary tree.

**Corner Cases**

- What if the binary tree is null? Return true in this case.

## 推荐算法

**后序返回高度，发现失衡就返回负值**

父节点既要知道左右高度，也要知道两棵子树各自是否平衡。高度不会是负数，所以用 −1 传递失衡信号。这样只算一次高度，也不会漏掉藏在深处的失衡节点。

时间 O(n)，递归栈空间 O(h)，h 是树高。

## 伪代码

```text
检查高度(节点)：
    空树返回 0
    先检查左孩子，若返回 −1，立即向上返回 −1
    再检查右孩子，若返回 −1，也返回 −1
    若两侧高度相差超过 1，返回 −1
    否则返回 1 + 两侧较大的高度
返回“检查高度(根) 不为 −1”
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public boolean isBalanced(TreeNode root) {
		return height(root) != -1;
	}

	private int height(TreeNode node) {
		if (node == null) return 0;
		int left = height(node.left);
		if (left == -1) return -1;
		int right = height(node.right);
		if (right == -1 || Math.abs(left - right) > 1) return -1;
		return 1 + Math.max(left, right);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isBalanced(TreeNode root) {
      // Write your solution here
      if(root == null) return true;
  
      int leftTree = getHeight(root.left);
      int rightTree = getHeight(root.right);
  
      if(Math.abs(leftTree - rightTree) > 1) {
        return false;
      }
  
      return isBalanced(root.left) && isBalanced(root.right);
    }
  
    public int getHeight(TreeNode cur) {
      if(cur == null) return 0;
  
      int left = getHeight(cur.left);
      int right = getHeight(cur.right);
  
      return Math.max(left, right) + 1;
    }
}

 /**
  * 
  给一个binary tree, 看是否是height-balanced

  #### DFS
- DFS using depth marker: 每个depth都存一下。然后如果有不符合条件的，存为-1.
- 一旦有 <0 或者差值大于1， 就全部返回Integer.MIN_VALUE. Integer.MIN_VALUE比较极端, 确保结果的正确性。
- 最后比较返回结果是不是<0. 是<0，那 return false.
- Traverse 整个tree, O(n)
  */

  public class Solution {
    public boolean isBalanced(TreeNode root) {
      // Write your solution here
      if(root == null) return true;
      
      return getHeight(root) != -1;
    }
  
    public int getHeight(TreeNode cur) {
      if(cur == null) return 0;
  
      int left = getHeight(cur.left);
      int right = getHeight(cur.right);
  
      if(left == -1 || right == -1 || Math.abs(left - right) > 1){
        return -1;
      }
  
      return Math.max(left, right) + 1;
    }
  }
```
