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

## Approach

#### Recursive
- 加root, left, then right. Obvious
- Divide and conquer
- 其实也不需要helper function

#### Iterative
- 先加root, 然后push上需要末尾process的在stack垫底(root.right), 然后push root.left
- Stack: push curr, push right, push left.
- 不能够先子节点层 后父节点层 ！！！！

## Solution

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
