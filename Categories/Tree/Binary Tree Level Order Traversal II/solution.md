# Binary Tree Level Order Traversal II

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 3 - Hard |

## Problem

Given a binary tree, return the bottom-up level order traversal of its nodes' values, from left to right. Only need to return lowest level

**Example**

```text
    Given the below binary tree

            5
          /   \
        3       8
      /   \       \
    1      4       11

    return its bottom-up level order traversal as:

      [1, 4, 11],
```

## 推荐算法

**逐层覆盖候选列表，只留下最深一层**

题目只返回最底层的键，不要求把所有层倒排，也不收集较浅的叶子。每轮用一份新列表记录整层。等队列变空，刚记录的就是最深层，先左后右入队保证它从左到右排列。

时间 O(n)，队列和当前层占 O(w) 空间，w 是最大层宽。最终列表占 O(k)，k 是最深层的节点数。

## 伪代码

```text
最近一层 ← 空列表；若根非空，根入队
队列里还有节点时：
    记下本轮开始时的队长，换用一个空的最近一层列表
    只处理这批节点：
        将队首的键追加到最近一层，取出该节点
        依次把它的非空左、右孩子放到队尾
返回最近一层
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
	public List<Integer> levelOrderBottom(TreeNode root) {
		List<Integer> bottom = new ArrayList<>();
		Queue<TreeNode> queue = new ArrayDeque<>();
		if (root != null) queue.add(root);
		while (!queue.isEmpty()) {
			int size = queue.size();
			bottom = new ArrayList<>(size);
			for (int i = 0; i < size; i++) {
				TreeNode node = queue.remove();
				bottom.add(node.key);
				if (node.left != null) queue.add(node.left);
				if (node.right != null) queue.add(node.right);
			}
		}
		return bottom;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> levelOrderBottom(TreeNode root) {
      // Write your solution here
      List<Integer> res = new ArrayList<>();
      if(root == null) return res;
  
      int height = getHeight(root);
  
      Queue<TreeNode> queue = new LinkedList<>();
      queue.offer(root);
  
      int level = 0;
      while(!queue.isEmpty()){
        int size = queue.size();
        List<Integer> temp = new ArrayList<>();
        level ++;
        for(int i = 0; i < size; i++){
          TreeNode cur = queue.poll();
          temp.add(cur.key);
          if(cur.left != null) queue.offer(cur.left);
          if(cur.right != null) queue.offer(cur.right);
        }
        if(level == height) res = temp;
      }
      return res;
    }
  
    public int getHeight(TreeNode cur){
      if(cur == null) return 0;
  
      return Math.max(getHeight(cur.left), getHeight(cur.right)) + 1;
    }
  }
```
