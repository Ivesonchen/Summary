# Determine If Binary Tree Is Min Heap

| Field | Value |
| --- | --- |
| Category | Heap |
| Group | 2 - Medium |

## Problem

Determine if the given binary tree is min heap.

## 推荐算法

**层序遍历，同时检查完全性和小根堆的父子关系**

父值不大于子值还不够，最后一层的结点必须靠左排，之前的每一层都要填满。按层检查每个结点的左右孩子，一旦见到空位，之后再出现非空孩子就能判定这不是完全二叉树。

n 个结点、最大层宽 w，时间 O(n)，队列占用的额外空间 O(w)。

## 伪代码

```text
若根为空，返回真
根入队，尚未遇到空位
当队列非空时，取出队首作为父结点：
	按先左后右的次序检查两个孩子
		若孩子为空，记下已经出现空位
		若孩子非空且之前有空位，或孩子值小于父值，返回假
		其余非空孩子依次入队
所有检查都通过，返回真
```

## Solution

```java
import java.util.*;

class TreeNode {
	int key;
	TreeNode left, right;

	TreeNode(int key) {
		this.key = key;
	}
}

class Solution {
	public boolean isMinHeap(TreeNode root) {
		if (root == null) return true;
		Queue<TreeNode> queue = new ArrayDeque<>();
		queue.offer(root);
		boolean seenGap = false;
		while (!queue.isEmpty()) {
			TreeNode node = queue.remove();
			for (TreeNode child : new TreeNode[]{node.left, node.right}) {
				if (child == null) {
					seenGap = true;
				} else {
					if (seenGap || child.key < node.key) return false;
					queue.offer(child);
				}
			}
		}
		return true;
	}
}
```

## 原有笔记与解法

### 原始笔记

complete tree + root.value > left.value & right.value

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isMinHeap(TreeNode root) {
      // Write your solution here
      if(root == null) return true;
  
      Queue<TreeNode> queue = new LinkedList<>();
  
      queue.offer(root);
      boolean seenEmpty = false;
  
      while(!queue.isEmpty()){
        int size = queue.size();
        for(int i = 0; i < size; i++){
          TreeNode cur = queue.poll();
          if(cur == null) seenEmpty = true;
          else if(seenEmpty){
            return false;
          } else {
            if(cur.left != null && cur.key > cur.left.key) return false;
            if(cur.right != null && cur.key > cur.right.key) return false;
            queue.offer(cur.left);
            queue.offer(cur.right);
          }
        }
      }
  
      return true;
    }
  }
```
