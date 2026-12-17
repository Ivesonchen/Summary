# Transform Binary Search Tree To Greater Sum Tree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/> |

## Problem

Given a BST, change each node’s value, such that its value is equal to the sum of all nodes greater than itself.

**Examples**

```text
     11
    /  \
  2     29
```

- /  \  /  \

```text
1   7 15   40
          /
         35
```

- is transformed to

```text
     119
    /   \
  137    75
 /  \    /  \
```

- 139 130 104  0

```text
            /
          40

 similar         https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/
```

## 推荐算法

**按右、根、左降序累加，写入严格更大键的和**

题例中最大键 40 变成 0，说明新值不含自己。反向中序第一次遇到某个键时，所有更大的原值已经累加完。先保存这时的和作为替换值，再把原键计入总和。若遇到相同的键，就沿用同一个替换值。

时间 O(n)，栈空间 O(h)，h 是树高。累加用 long，写回时要求每个新键能用 int 表示。

## 伪代码

```text
总和 ← 0，上一原键 ← 无，准备空栈
从根开始，只要还有节点待处理：
    沿右链把非空节点压栈，弹出下一个节点
    保存它的原键 x
    若首次访问或 x 与上一原键不同，替换值 ← 当前总和
    用替换值改写节点，把 x 加入总和，并记下 x 作为上一原键
    接着遍历该节点的左子树
返回原根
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
	public TreeNode greaterSum(TreeNode root) {
		Deque<TreeNode> stack = new ArrayDeque<>();
		TreeNode node = root;
		long total = 0;
		Integer previous = null;
		int replacement = 0;
		while (node != null || !stack.isEmpty()) {
			while (node != null) {
				stack.push(node);
				node = node.right;
			}
			node = stack.pop();
			int original = node.key;
			if (previous == null || original != previous) {
				replacement = Math.toIntExact(total);
			}
			node.key = replacement;
			total += original;
			previous = original;
			node = node.left;
		}
		return root;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
体会一下   传一个 count 值 从右边开始 不停地穿过所有的node  累积所有的和
```

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode greaterSum(TreeNode root) {
      // Write your solution here
      helper(root, 0);
  
      return root;
    }
  
    public int helper(TreeNode cur, int count){
      if(cur == null) return count;
  
      int right = helper(cur.right, count);
  
      count = cur.key + right;
      cur.key = right;
  
      return helper(cur.left, count);
    }
  }
```
