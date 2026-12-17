# Reconstruct Binary Search Tree With Preorder Traversal

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 3 - Hard |

## Problem

Given the preorder traversal sequence of a binary search tree, reconstruct the original tree.

**Assumptions**

- The given sequence is not null
- There are no duplicate keys in the binary search tree

**Examples**

```text
preorder traversal = {5, 3, 1, 4, 8, 11}
```

- The corresponding binary search tree is

```text
        5
      /    \
    3        8
  /   \        \
1      4        11
```

## 推荐算法

**顺读前序，在祖先限定的键值范围内建树**

前序先给根，再给完整的左子树和右子树。若下一键不在当前子树允许的开区间内，它就属于后续的其他子树。返回空但不移动指针，上一层还能用这个键。每次调用重建方法都从数组开头重新读。

时间 O(n)，每个节点只创建一次，每个空孩子只判断一次。递归栈空间 O(h)，输出树占 O(n)，h 是树高。

## 伪代码

```text
读指针从前序首项开始，初始范围覆盖所有 int 键
构造(下界, 上界)：
    若已经读完，返回空
    查看下一键 x；若 x 不在开区间内，返回空且不消耗 x
    读指针前进一步，用 x 新建根
    先构造(下界, x) 接为左子树
    再构造(x, 上界) 接为右子树
    向父节点返回根
返回从初始范围构造的树
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode reconstruct(int[] pre) {
		int[] next = {0};
		return build(pre, next, Long.MIN_VALUE, Long.MAX_VALUE);
	}

	private TreeNode build(int[] pre, int[] next, long low, long high) {
		if (next[0] == pre.length) return null;
		int key = pre[next[0]];
		if (key <= low || key >= high) return null;
		next[0]++;
		TreeNode root = new TreeNode(key);
		root.left = build(pre, next, low, key);
		root.right = build(pre, next, key, high);
		return root;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    int index = 0;
  
    public TreeNode reconstruct(int[] pre) {
      // Write your solution here
      if(pre == null || pre.length == 0) return null;
      return helper(pre, Integer.MAX_VALUE);
    }
  
    public TreeNode helper(int[] preorder, int upper){
       if(index >= preorder.length || preorder[index] > upper) return null;
  
       TreeNode root = new TreeNode(preorder[index]);
       index++;
  
       root.left = helper(preorder, root.key);
       root.right = helper(preorder, upper);
  
       return root;
    }
  }

  class Solution {
    int idx = 0;
    int[] preorder;
    int n;
  
    public TreeNode helper(int lower, int upper) {
      // if all elements from preorder are used
      // then the tree is constructed
      if (idx == n) return null;
  
      int val = preorder[idx];
      // if the current element 
      // couldn't be placed here to meet BST requirements
      if (val < lower || val > upper) return null;
  
      // place the current element
      // and recursively construct subtrees
      idx++;
      TreeNode root = new TreeNode(val);
      root.left = helper(lower, val);
      root.right = helper(val, upper);
      return root;
    }
  
    public TreeNode bstFromPreorder(int[] preorder) {
      this.preorder = preorder;
      n = preorder.length;
      return helper(Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
  }
```
