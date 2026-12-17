# Is Binary Search Tree Or Not

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 1 - Basic |

## Problem

Determine if a given binary tree is binary search tree.There should no be duplicate keys in binary search tree.

**Assumptions**

- You can assume the keys stored in the binary search tree can not be Integer.MIN_VALUE or Integer.MAX_VALUE.

**Corner Cases**

- What if the binary tree is null? Return true in this case.

## 推荐算法

**把所有祖先的限制合成一个开区间**

只比较父子会漏掉跨层的错误。例如根为 5，左孩子为 3，3 的右孩子为 6，虽然 6 大于 3，却违反了根的上界。走左边时收紧上界，走右边时收紧下界。两端都不能取等号，所以也能排除重复键。

时间 O(n)，递归栈空间 O(h)，h 是树高。

## 伪代码

```text
检查(节点, 下界, 上界)：
    若节点为空，返回真
    若键不严格位于下界和上界之间，返回假
    用 (下界, 当前键) 检查左子树，若失败就返回假
    返回用 (当前键, 上界) 检查右子树的结果
从根开始检查，初始开区间覆盖全部 int 键
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public boolean isBST(TreeNode root) {
		return valid(root, Long.MIN_VALUE, Long.MAX_VALUE);
	}

	private boolean valid(TreeNode node, long low, long high) {
		if (node == null) return true;
		if (node.key <= low || node.key >= high) return false;
		return valid(node.left, low, node.key) && valid(node.right, node.key, high);
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
// pre means pre pointer in the inorder sequence     it supposed to meed the requirements that   pre < cur in the inorder sequence
```

### 原始代码（仅供对照）

```java
public class Solution {
    TreeNode pre;
  
    public boolean isBST(TreeNode root) {
      // Write your solution here
      if(root == null) return true;
  
      return helper(root);
    }
  
    public boolean helper(TreeNode cur){
      if(cur == null) return true;
  
      if(!helper(cur.left)) return false;
  
      if(pre != null && pre.key >= cur.key) return false;
  
      pre = cur;
      
      if(!helper(cur.right)) return false;
      
      return true;
    }
  }

  class Solution {
    public boolean isValidBST(TreeNode root) {
        if(root == null) return true;
        
        Stack<TreeNode> stack = new Stack<>();
        
        TreeNode cur = root;
        TreeNode pre = null;
        
        while(cur != null || !stack.isEmpty()) {
            while(cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            
            cur = stack.pop();
            
            if(pre != null && cur.val <= pre.val) return false;
            
            pre = cur;
            cur = cur.right;
        }
        return true;
    }
}
```
