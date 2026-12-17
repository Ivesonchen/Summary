# Reconstruct Binary Tree With Preorder And Inorder

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 4 - Advanced |

## Problem

Given the preorder and inorder traversal sequence of a binary tree, reconstruct the original tree.

**Assumptions**

- The given sequences are not null and they have the same length
- There are no duplicate keys in the binary tree

**Examples**

```text
preorder traversal = {5, 3, 1, 4, 8, 11}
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

**用前序首项定根，用中序下标算出左右子树的范围**

键互不重复，中序中根的左边恰好是左子树。知道这段有多少个节点，就能从前序的根后面跳过整段左子树，找到右子树的起点。递归只传下标，不复制数组。

用哈希表查位置，平均时间 O(n)。下标表占 O(n) 空间，递归栈占 O(h)，新树占 O(n)，h 是树高。

## 伪代码

```text
把每个键在中序数组中的位置存入表
建树(前序起点 p, 中序区间 [左, 右))：
    若区间为空，返回空
    用前序第 p 项建根，在表中查到它的中序位置 m
    左侧节点数 ← m − 左
    根的左孩子 ← 建树(p + 1, [左, m))
    根的右孩子 ← 建树(p + 1 + 左侧节点数, [m + 1, 右))
    返回接好孩子的根
返回建树(0, [0, n))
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
	public TreeNode reconstruct(int[] inOrder, int[] preOrder) {
		Map<Integer, Integer> pos = new HashMap<>();
		for (int i = 0; i < inOrder.length; i++) pos.put(inOrder[i], i);
		return build(preOrder, pos, 0, 0, inOrder.length);
	}

	private TreeNode build(int[] pre, Map<Integer, Integer> pos, int p, int lo, int hi) {
		if (lo == hi) return null;
		TreeNode root = new TreeNode(pre[p]);
		int mid = pos.get(root.key);
		int leftSize = mid - lo;
		root.left = build(pre, pos, p + 1, lo, mid);
		root.right = build(pre, pos, p + 1 + leftSize, mid + 1, hi);
		return root;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode reconstruct(int[] inOrder, int[] preOrder) {
      // Write your solution here
      return helper(0, 0, inOrder.length - 1, preOrder, inOrder);
    }
  
    public TreeNode helper(int preStart, int inStart, int inEnd, int[] preorder, int[] inorder){
      if(preStart > preorder.length - 1 || inStart > inEnd) return null;
  
      TreeNode root = new TreeNode(preorder[preStart]);
      int inIndex = 0;
      // 在inorder 序列中找 新的root对应的位置在哪里
      for(int i = inStart; i <= inEnd; i++){
        if(inorder[i] == preorder[preStart]){
          inIndex = i;
        }
      }
      root.left = helper(preStart + 1, inStart, inIndex - 1, preorder, inorder);
      root.right = helper(preStart + inIndex - inStart + 1, inIndex + 1, inEnd, preorder, inorder);
                  //新的preStart是在之前基础上加上inOrder左边部分的长度
      return root;
    }
  }
```
