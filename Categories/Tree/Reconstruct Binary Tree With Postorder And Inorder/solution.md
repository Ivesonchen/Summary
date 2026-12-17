# Reconstruct Binary Tree With Postorder And Inorder

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 4 - Advanced |

## Problem

Given the postorder and inorder traversal sequence of a binary tree, reconstruct the original tree.

**Assumptions**

- The given sequences are not null and they have the same length
- There are no duplicate keys in the binary tree

**Examples**

```text
postorder traversal = {1, 4, 3, 11, 8, 5}

inorder traversal = {1, 3, 4, 5, 8, 11}
```

- the corresponding binary tree is

```text
        5

      /    \

    3        8

  /   \        \

1      4        11
```

- How is the binary tree represented?

- We use the pre order traversal sequence with a special symbol "#" denoting the null node.

- For Example:

```text
The sequence [1, 2, #, 3, 4, #, #, #] represents the following binary tree:

    1

  /   \

 2     3

      /

    4
```

## 推荐算法

**从后往前读后序，用中序分界先建右子树**

后序是左、右、根，反向读取时先遇到根，接着读到的是右子树。所有递归层共用一个向前移动的读指针。右子树建完时，指针正好停在左子树的根上。空区间不能消耗后序元素。

键不重复时，建表和重建的平均时间为 O(n)。下标表占 O(n) 空间，递归栈占 O(h)，输出树占 O(n)，h 是树高。

## 伪代码

```text
记录每个键的中序下标，把读指针放到后序末尾
还原(中序区间 [左, 右))：
    若区间为空，返回空，不移动读指针
    取后序指针处的值建根，指针向前移一格
    m ← 根值在中序中的下标
    先把还原([m + 1, 右))的结果接为右孩子
    再把还原([左, m))的结果接为左孩子
    返回这棵子树的根
返回还原([0, n))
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
	public TreeNode reconstruct(int[] inOrder, int[] postOrder) {
		Map<Integer, Integer> pos = new HashMap<>();
		for (int i = 0; i < inOrder.length; i++) pos.put(inOrder[i], i);
		int[] next = {postOrder.length - 1};
		return build(postOrder, next, pos, 0, inOrder.length);
	}

	private TreeNode build(int[] post, int[] next, Map<Integer, Integer> pos,
	                       int lo, int hi) {
		if (lo == hi) return null;
		TreeNode root = new TreeNode(post[next[0]--]);
		int mid = pos.get(root.key);
		root.right = build(post, next, pos, mid + 1, hi);
		root.left = build(post, next, pos, lo, mid);
		return root;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode reconstruct(int[] inOrder, int[] postOrder) {
      // Write your solution here
      return helper(postOrder.length - 1, 0, inOrder.length - 1, inOrder, postOrder);
    }
  
    public TreeNode helper(int postStart, int inStart, int inEnd, int[] inOrder, int[] postOrder){
      if(postStart < 0 || inStart > inEnd) return null;
  
      TreeNode root = new TreeNode(postOrder[postStart]);
      int inIndex = 0;
      for(int i = inStart; i <= inEnd; i ++){
        if(inOrder[i] == postOrder[postStart]){
          inIndex = i;
        }
      }
  
      root.right = helper(postStart - 1, inIndex + 1, inEnd, inOrder, postOrder);
      root.left = helper(postStart - (inEnd - inIndex) - 1, inStart, inIndex - 1, inOrder, postOrder);
  
      return root;
    }
  }
```
