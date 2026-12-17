# Get Keys In Binary Tree Layer By Layer

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 3 - Hard |

## Problem

Get the list of list of keys in a given binary tree layer by layer. Each layer is represented by a list of keys and the keys are traversed from left to right.

**Examples**

```text
        5

      /    \

    3        8

  /   \        \

 1     4        11

the result is [ [5], [3, 8], [1, 4, 11] ]
```

**Corner Cases**

- What if the binary tree is null? Return an empty list of list in this case.
- How is the binary tree represented?

- We use the level order traversal sequence with a special symbol "#" denoting the null node.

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

**每轮按队列原有长度取出一整层**

一轮开始时队列里恰好是同一层的节点。先记下数量，再按从左到右的顺序出队，孩子始终先左后右入队。新加入的节点都留给下一轮，每层单独存成一个列表。

时间 O(n)，队列空间 O(w)，输出占 O(n)。w 是最大层宽。

## 伪代码

```text
准备空的分层结果；根不为空时将根入队
当队列不空：
    本层数量 ← 当前队长，创建一个新的本层列表
    重复本层数量次：
        取出队首，把它的键追加到本层列表
        先将非空左孩子入队，再将非空右孩子入队
    将整个本层列表加入分层结果
返回分层结果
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
	public List<List<Integer>> layerByLayer(TreeNode root) {
		List<List<Integer>> levels = new ArrayList<>();
		Queue<TreeNode> queue = new ArrayDeque<>();
		if (root != null) queue.add(root);
		while (!queue.isEmpty()) {
			int size = queue.size();
			List<Integer> level = new ArrayList<>(size);
			for (int i = 0; i < size; i++) {
				TreeNode node = queue.remove();
				level.add(node.key);
				if (node.left != null) queue.add(node.left);
				if (node.right != null) queue.add(node.right);
			}
			levels.add(level);
		}
		return levels;
	}
}
```

## 原有笔记与解法

### 原始笔记

Tao-Lu

### 原始代码（仅供对照）

```java
public class Solution {
    public List<List<Integer>> layerByLayer(TreeNode root) {
      // Write your solution here
      List<List<Integer>> res = new ArrayList<>();
  
      if(root == null){
        return res;
      }
  
      Queue<TreeNode> queue = new LinkedList<>();
      
      queue.offer(root);
  
      while(!queue.isEmpty()){
        int size = queue.size();
        List<Integer> temp = new ArrayList<>();
        for(int i = 0; i < size; i ++){
          TreeNode cur = queue.poll();
          temp.add(cur.key);
          if(cur.left != null) queue.offer(cur.left);
          if(cur.right != null) queue.offer(cur.right);
        }
        res.add(temp);
      }
      return res;
    }
  }
```
