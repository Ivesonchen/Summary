# Reconstruct Binary Tree With Levelorder And Inorder

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 4 - Advanced |

## Problem

Given the levelorder and inorder traversal sequence of a binary tree, reconstruct the original tree.

**Assumptions**

- The given sequences are not null and they have the same length
- There are no duplicate keys in the binary tree

**Examples**

```text
levelorder traversal = {5, 3, 8, 1, 4, 11}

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

- We use  level order traversal sequence with a special symbol "#" denoting the null node.

- For Example:

```text
The sequence [1, 2, 3, #, #, 4] represents the following binary tree:

    1
  /   \
 2     3
      /
    4
```

## 推荐算法

**按层处理父节点，用中序区间判断哪些孩子存在**

层序只列非空节点。用根在中序中的位置把区间切开，哪一侧有元素，哪一侧就一定有孩子。队列保证父节点按层从左到右出队，所以每次为非空区间取下一个层序值，顺序不会错。

平均时间 O(n)，中序下标表占 O(n) 空间，队列占 O(w)，新树占 O(n)。w 是最大层宽。

## 伪代码

```text
若层序为空，返回空；否则记录每个键在中序中的下标
用第一个层序值建根，将 (根, [0, n)) 入队，指向下一个层序值
队列不空时：
    取出 (父节点, [左, 右))，查出父节点的中序下标 m
    若左 < m，取下一个层序值建左孩子，将 (左孩子, [左, m)) 入队
    若 m + 1 < 右，再取下一个层序值建右孩子，将 (右孩子, [m + 1, 右)) 入队
返回根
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
	private record Subtree(TreeNode root, int lo, int hi) {}

	public TreeNode reconstruct(int[] inOrder, int[] levelOrder) {
		if (levelOrder.length == 0) return null;
		Map<Integer, Integer> pos = new HashMap<>();
		for (int i = 0; i < inOrder.length; i++) pos.put(inOrder[i], i);
		TreeNode root = new TreeNode(levelOrder[0]);
		Queue<Subtree> queue = new ArrayDeque<>();
		queue.add(new Subtree(root, 0, inOrder.length));
		int next = 1;
		while (!queue.isEmpty()) {
			Subtree part = queue.remove();
			TreeNode parent = part.root();
			int mid = pos.get(parent.key);
			if (part.lo() < mid) {
				parent.left = new TreeNode(levelOrder[next++]);
				queue.add(new Subtree(parent.left, part.lo(), mid));
			}
			if (mid + 1 < part.hi()) {
				parent.right = new TreeNode(levelOrder[next++]);
				queue.add(new Subtree(parent.right, mid + 1, part.hi()));
			}
		}
		return root;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
 LevelOrder   [ 5, 3, 8, 1, 4, 11 ]
 inOrder      [ 1, 3, 4, 5, 8, 11 ]
```

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode reconstruct(int[] inOrder, int[] levelOrder) {
      // Write your solution here
      Map<Integer, Integer> map = new HashMap<>();
  
      for(int i = 0; i < levelOrder.length; i++){
        map.put(levelOrder[i], i);
      }
  
      return helper(inOrder, 0, inOrder.length - 1, map);
    }
  	// Recursive function to construct a binary tree from in-order and
	  // level-order traversals
    public TreeNode helper(int[] inOrder, int start, int end, Map<Integer, Integer> map){
      if(start > end) return null;
  
      // find the index of root node in inorder[] to determine the
      // boundary of left and right subtree
      int index = start;
      for(int i = start + 1; i <= end; i++){
        if(map.get(inOrder[i]) < map.get(inOrder[index])){ // in the current range, trying to find the index of root of subTree
                                                           // 如果 在一个区间中 某个 node 有最小的 index (在levelOrder 的序列中) 说明这个node是root
          index = i;
        }
      }  // index 一直取最小 的i 然后 相当于 depth 最浅的 所以就是 root of subtree
  
      TreeNode root = new TreeNode(inOrder[index]);
  
      //然后传递正确的 区间start end 给递归函数
      root.left = helper(inOrder, start, index - 1, map);
      root.right = helper(inOrder, index + 1, end, map);
  
      return root;
    }
  }
```
