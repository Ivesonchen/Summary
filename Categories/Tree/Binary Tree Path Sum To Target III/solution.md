# Binary Tree Path Sum To Target III

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given a binary tree in which each node contains an integer number. Determine if there exists a path (the path can only be from one node to itself or to any of its descendants), the sum of the numbers on the path is the given target number.

**Examples**

```text
    5
  /    \
2      11
     /    \
    6     14
  /
```

- 3

- If target = 17, There exists a path 11 + 6, the sum of the path is target.

- If target = 20, There exists a path 11 + 6 + 3, the sum of the path is target.

- If target = 10, There does not exist any paths sum of which is target.

- If target = 11, There exists a path only containing the node 11.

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

**只在当前祖先链上查找相差 target 的前缀和**

向下的路径可以从任意节点开始，也可以只含一个节点。若根到当前节点的和为 S，就找起点之前的前缀 S − target。先查再加入 S，避免目标为 0 时把空路径算进去。回溯只删除本层新加的和，既保留重复前缀，也不让兄弟分支相互配对。

使用哈希集合，平均时间 O(n)，集合和递归栈共用 O(h) 空间，h 是树高。

## 伪代码

```text
前缀集合 ← {0}，代表根之前的空前缀
搜索(节点, 到父节点的和)：
    空节点返回假
    S ← 到父节点的和 + 当前值
    若集合含有 S − target，返回真
    把 S 加入集合，并记下它是否是本层新加入的
    带着 S 先搜左子树，未命中再搜右子树
    若 S 是本层新加入的，把它移除
    返回两侧是否有一侧命中
返回搜索(根, 0)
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
	public boolean exist(TreeNode root, int target) {
		Set<Long> prefixes = new HashSet<>();
		prefixes.add(0L);
		return search(root, 0L, target, prefixes);
	}

	private boolean search(TreeNode node, long sum, int target, Set<Long> prefixes) {
		if (node == null) return false;
		sum += node.key;
		if (prefixes.contains(sum - target)) return true;
		boolean added = prefixes.add(sum);
		boolean found = search(node.left, sum, target, prefixes)
				|| search(node.right, sum, target, prefixes);
		if (added) prefixes.remove(sum);
		return found;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean exist(TreeNode root, int target) {
      // Write your solution here
      if(root == null) return false;
  
      return helper(root, target, 0);
    }
  
    public boolean helper(TreeNode cur, int target, int counter){
      if(cur == null && counter != target) return false;
      if(counter == target) return true;
  
      return helper(cur.left, target, counter + cur.key) || helper(cur.left, target, cur.key) 
              || helper(cur.right, target, counter + cur.key) || helper(cur.right, target, cur.key);
    }
  }
```
