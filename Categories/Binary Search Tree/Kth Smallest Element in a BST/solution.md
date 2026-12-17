# Kth Smallest Element in a BST

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/kth-smallest-element-in-a-bst/solution/> |

## Problem

Given a binary search tree, write a function kthSmallest to find the kth smallest element in it.

**Note**

- You may assume k is always valid, 1 <=k <= BST's total elements.

**Follow up**

- What if the BST is modified (insert/delete operations) often and you need to find the kth smallest frequently?
- How would you optimize the kthSmallest routine?

- https://leetcode.com/problems/kth-smallest-element-in-a-bst/solution/

## 推荐算法

**中序遍历，每弹出一个节点就把名次减一**

二叉搜索树的中序序列按键递增。压栈只是暂存还没访问的节点，弹出时它左边的键才都处理完。只数弹出的节点，到第 k 个就能返回，无需生成完整序列。

时间 O(h + k)，栈空间 O(h)。h 是树高，除已访问的 k 个节点外，至多还有一条祖先链留在栈中。

## 伪代码

```text
从根开始，准备空栈
只要当前节点非空或栈非空：
    沿左链压入所有非空节点
    弹出栈顶，k 减一
    若 k 为 0，返回刚弹出节点的键
    转向该节点的右子树
若遍历结束仍未返回，则名次无效，报错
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
	public int kthSmallest(TreeNode root, int k) {
		Deque<TreeNode> stack = new ArrayDeque<>();
		TreeNode node = root;
		while (node != null || !stack.isEmpty()) {
			while (node != null) {
				stack.push(node);
				node = node.left;
			}
			node = stack.pop();
			if (--k == 0) return node.key;
			node = node.right;
		}
		throw new IllegalArgumentException("Invalid rank");
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int kthSmallest(TreeNode root, int k) {
      // Write your solution here
      
      Stack<TreeNode> stack = new Stack<>();
  
      while(true){
        while(root != null){
          stack.add(root);
          root = root.left;
        }
        root = stack.pop();
        if(--k == 0) return root.key;
  
        root = root.right;
      }
    }
  }
```
