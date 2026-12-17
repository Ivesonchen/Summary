# Symmetric Binary Tree

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 1 - Basic |

## Problem

Given a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).

**Example**

```text
    1
   / \
  2   2
```

- / \ / \
- 3  4 4  3 is a symmetric binary tree.

```text
    1
   / \
  2   2
   \   \
   3    3
```

- is not a symmetric binary tree.
- Challenge
- Can you solve it both recursively and iteratively?
- Tags Expand
- Binary Tree

## 推荐算法

**从根的两侧成对比较镜像位置**

镜面对称要求值相同，空位也要对应。左边的左孩子和右边的右孩子在外侧，另外两个孩子在内侧。两对都互为镜像，当前这对节点才对称。

时间 O(n)，递归栈空间 O(h)，h 是树高。

## 伪代码

```text
若根为空，返回真，否则判断根的左右子树是否互为镜像
判断镜像(a, b)：
    若有一侧为空，只有两侧都为空才返回真
    若两个节点的值不同，返回假
    先比较 a 的左子树和 b 的右子树，若不对称就返回假
    返回 a 的右子树和 b 的左子树的镜像判断结果
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public boolean isSymmetric(TreeNode root) {
		return root == null || mirror(root.left, root.right);
	}

	private boolean mirror(TreeNode a, TreeNode b) {
		if (a == null || b == null) return a == b;
		if (a.key != b.key) return false;
		return mirror(a.left, b.right) && mirror(a.right, b.left);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isSymmetric(TreeNode root) {
      // Write your solution here
  
      if(root == null) return true;
  
      return helper(root.left, root.right);
    }
  
    public boolean helper(TreeNode left, TreeNode right){
      if(left == null && right == null) return true;
      if(left == null || right == null) return false;
  
      return left.key == right.key && helper(left.left, right.right) && helper(left.right, right.left);
    }
  }
  

/**
 * 检查tree是否symmetric
 *
  Thoughts:
  verify that left and right tree are identical
  A.val == B.val
  check(A.left, B.left)
  check(A.right, B.right)

注意Symmetric Binary Tree的例子和定义: 是镜面一样的对称. 并不是说左右两个sub-tree相等。
 */

 //Non-recursive, iterative
/*
  Thoughts:
  Use 2 stack to hold the child that's needed to compare.
  Have to use stack, otherwise, can't iterate through root node.
*/
public class Solution {
    public boolean isSymmetric(TreeNode root) {
      if (root == null) {
        return true;
      }
  
      Stack<TreeNode> s1 = new Stack<TreeNode>();
      Stack<TreeNode> s2 = new Stack<TreeNode>();
      s1.push(root.left);
      s2.push(root.right);
      while (!s1.isEmpty() && !s2.isEmpty()) {
        TreeNode node1 = s1.pop();
        TreeNode node2 = s2.pop();
        if (node1 == null && node2 == null) {
          continue;
        } else if (node1 == null || node2 == null) {
          return false;
        } else if (node1.val != node2.val) {
          return false;
        }
        s1.push(node1.left);
        s2.push(node2.right);
        s1.push(node1.right);
        s2.push(node2.left);  
      }
  
      return true;
    }
}
```
