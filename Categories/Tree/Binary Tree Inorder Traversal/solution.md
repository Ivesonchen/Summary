# Binary Tree Inorder Traversal

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 1 - Basic |
| Source | <https://leetcode.com/problems/binary-tree-inorder-traversal/solution/> |

## Problem

Given the root of a binary tree, return the inorder traversal of its node values: left subtree, current node, right subtree.

**Assumptions**

- The tree may be empty, in which case an empty list is returned.

**Examples**

```text
    1
     \
      2
     /
    3

inorder -> [1, 3, 2]
```

## 推荐算法

**沿左链压栈，回到父节点时访问它**

栈里放的是还没输出的祖先。走到空位置时，栈顶节点的左子树已经遍历完。此时先记下栈顶的值，再从它的右孩子开始下一轮，就得到左、根、右的顺序。

时间 O(n)，每个节点进出栈各一次。栈空间 O(h)，输出占 O(n)，h 是树高。

## 伪代码

```text
当前节点 ← 根，栈和结果列表初始为空
只要当前节点非空，或栈里还有待访问的节点：
    沿左孩子一直走，把沿途每个非空节点压栈
    弹出一个节点，把它的值追加到结果
    当前节点 ← 刚弹出节点的右孩子
返回结果，空树得到空列表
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
	public List<Integer> inOrder(TreeNode root) {
		List<Integer> order = new ArrayList<>();
		Deque<TreeNode> stack = new ArrayDeque<>();
		TreeNode current = root;
		while (current != null || !stack.isEmpty()) {
			while (current != null) {
				stack.push(current);
				current = current.left;
			}
			TreeNode node = stack.pop();
			order.add(node.key);
			current = node.right;
		}
		return order;
	}
}
```

## 原有笔记与解法

### 原始笔记

#### Iterative: Stack
- Add left nodes all the way
- Print curr
- Move to right, add right if possible
- O(n) time, O(h) space

注意stack.pop()在加完left-most child 的后，一定要curr = curr.right.

若不右移, 很可能发生窘境:
curr下一轮还是去找自己的left-most child，不断重复curr and curr.left, 会infinite loop, 永远在左边上下上下。

Step 1: Initialize current as root

Step 2: While current is not NULL,

If current does not have left child

```text
    a. Add current’s value

    b. Go to the right, i.e., current = current.right
```

Else

```text
    a. In current's left subtree, make current the right child of the rightmost node

    b. Go to this left child, i.e., current = current.left
```

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> inOrder(TreeNode root) {
      // Write your solution here
      List<Integer> res = new ArrayList<>();
      Stack<TreeNode> stack = new Stack<>();
  
      if(root == null) return res;
  
      TreeNode cur = root;
  
      while(cur != null || !stack.isEmpty()) {
        while(cur != null) {
          stack.push(cur);
          cur = cur.left;
        }
  
        cur = stack.pop();
        res.add(cur.key);
        cur = cur.right; //很重要
      }
      return res;
    }
}

  /**
   * #### Iterative: Stack
- Add left nodes all the way   
- Print curr   
- Move to right, add right if possible
- O(n) time, O(h) space
  
注意stack.pop()在加完left-most child 的后，一定要curr = curr.right.

若不右移, 很可能发生窘境:
curr下一轮还是去找自己的left-most child，不断重复curr and curr.left, 会infinite loop, 永远在左边上下上下。
*/

class Solution {
  public List < Integer > inorderTraversal(TreeNode root) {
      List<Integer> res = new ArrayList<>();
      helper(root, res);
      return res;
  }

  public void helper(TreeNode root, List <Integer> res) {
    if (root == null) return;

    helper(root.left, res);
    res.add(root.val);
    helper(root.right, res);
  }
}

//Morris Traversal    往左捋直树杈
/**
 * Step 1: Initialize current as root

Step 2: While current is not NULL,

If current does not have left child

    a. Add current’s value

    b. Go to the right, i.e., current = current.right

Else

    a. In current's left subtree, make current the right child of the rightmost node

    b. Go to this left child, i.e., current = current.left
 */

class Solution {
  public List < Integer > inorderTraversal(TreeNode root) {
      List <Integer> res = new ArrayList<>();
      TreeNode curr = root;
      TreeNode pre;
      while (curr != null) {
          if (curr.left == null) {
              res.add(curr.val);
              curr = curr.right; // move to next right node
          } else { // has a left subtree
              pre = curr.left;
              while (pre.right != null) { // find rightmost
                  pre = pre.right;
              }
              pre.right = curr; // put cur after the pre node
              TreeNode temp = curr; // store cur node
              curr = curr.left; // move cur to the top of the new tree
              temp.left = null; // original cur left be null, avoid infinite loops
          }
      }
      return res;
  }
}
```
