# Binary Tree preorder Traversal

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 1 - Basic |
| Source | <https://leetcode.com/problems/binary-tree-preorder-traversal/solution/> |

## Problem

Given the root of a binary tree, return the preorder traversal of its node values: current node, left subtree, right subtree.

**Assumptions**

- The tree may be empty, in which case an empty list is returned.

**Examples**

```text
    1
     \
      2
     /
    3

preorder -> [1, 2, 3]
```

## 推荐算法

**用栈按根、左、右做前序遍历**

弹出节点时就记下它的值。栈后进先出，所以先压右孩子，再压左孩子。左子树里新压入的节点也都在右孩子上方，整棵左子树会先访问完。

时间 O(n)，栈空间 O(h)，结果占 O(n)。n 是节点数，h 是树高。

## 伪代码

```text
准备空栈和空列表
若根不为空，把根压栈
只要栈不空：
    弹出栈顶节点，把它的值追加到列表
    若有右孩子，先压入右孩子
    若有左孩子，再压入左孩子
返回列表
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
	public List<Integer> preOrder(TreeNode root) {
		List<Integer> order = new ArrayList<>();
		Deque<TreeNode> stack = new ArrayDeque<>();
		if (root != null) stack.push(root);
		while (!stack.isEmpty()) {
			TreeNode node = stack.pop();
			order.add(node.key);
			if (node.right != null) stack.push(node.right);
			if (node.left != null) stack.push(node.left);
		}
		return order;
	}
}
```

## 原有笔记与解法

### 原始笔记

#### Recursive
- 加root, left, then right. Obvious
- Divide and conquer
- 其实也不需要helper function

#### Iterative
- 先加root, 然后push上需要末尾process的在stack垫底(root.right), 然后push root.left
- Stack: push curr, push right, push left.
- 不能够先子节点层 后父节点层 ！！！！

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> preOrder(TreeNode root) {
      // Write your solution here
      List<Integer> res = new ArrayList<>();
      Deque<TreeNode> stack = new ArrayDeque<>();
      if(root == null) return res;
  
      stack.add(root);
  
      while(!stack.isEmpty()) {
        TreeNode cur = stack.pop();
        res.add(cur.key);
  
        if(cur.right != null) {
          stack.push(cur.right);
        }
  
        if(cur.left != null) {
          stack.push(cur.left);
        }
      }
      return res;
    }
  }

  /**
   * #### Recursive
- 加root, left, then right. Obvious
- Divide and conquer
- 其实也不需要helper function

#### Iterative
- 先加root, 然后push上需要末尾process的在stack垫底(root.right), 然后push root.left
- Stack: push curr, push right, push left.   
- 不能够先子节点层 后父节点层 ！！！！ 
   */

  class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> rst = new ArrayList<>();
        if (root == null) return rst;
        
        rst.add(root.val);
        rst.addAll(preorderTraversal(root.left));
        rst.addAll(preorderTraversal(root.right));
        return rst;
    }
}

// Morris traversal

public List<Integer> preorderTraversal(TreeNode root){
  LinkedList<Integer> output = new LinkedList<>();

  TreeNode node = root;

  while(node != null){
    if(node.left == null){
      output.add(node.val);
      node = node.right;
    } else {
      TreeNode predecessor = node.left;
      while((predecessor.right != null) && (predecessor.right != node)){
        predecessor = predecessor.right;
      }

      if(predecessor.right == null){
        output.add(node.val);
        predecessor.right = node;
        node = node.left;
      } else {
        predecessor.right = null;
        node = node.right;
      }
    }
  }
  return output;
}
```
