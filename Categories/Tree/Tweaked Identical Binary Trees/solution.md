# Tweaked Identical Binary Trees

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 1 - Basic |

## Problem

Determine whether two given binary trees are identical assuming any number of ‘tweak’s are allowed. A tweak is defined as a swap of the children of one node in the tree.

**Examples**

```text
        5
      /    \
    3        8
  /   \
1      4
```

- and

```text
        5
      /   \
    8      3
         /   \
        1     4

  the two binary trees are tweaked identical.
  检查binary tree是否 identical.

  特点: subtree如果是有旋转的, 只要tree node value相等, 就可以算是identical
```

## 推荐算法

**后序给子树编号，忽略两个孩子的左右顺序**

交换孩子只会调换它们的位置，不会改变两棵子树各自的编号。把较小的编号放在前面，再与根值组成三元组。两棵树共用一张表，相同三元组总能拿到同一编号，节点值重复时也不必反复尝试两种配对。

两树共 n 个节点，哈希表操作平均为常数时间，总时间平均 O(n)。表占 O(n) 空间，递归栈占 O(h)，h 是两树中较大的高度。

## 伪代码

```text
建立两棵树共用的空编号表，保留 0 表示空子树
编号(节点)：
    若为空，返回 0
    分别取得左、右孩子传回的编号 a、b
    特征 ← (节点值, min(a, b), max(a, b))
    若表中没有这个特征，给它分配下一个正整数
    返回表中这个特征的编号
依次给两棵树编号，返回两个根的编号是否相同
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
	private record Shape(int key, int first, int second) {}

	public boolean isTweakedIdentical(TreeNode one, TreeNode two) {
		Map<Shape, Integer> ids = new HashMap<>();
		return id(one, ids) == id(two, ids);
	}

	private int id(TreeNode node, Map<Shape, Integer> ids) {
		if (node == null) return 0;
		int a = id(node.left, ids);
		int b = id(node.right, ids);
		Shape shape = new Shape(node.key, Math.min(a, b), Math.max(a, b));
		return ids.computeIfAbsent(shape, unused -> ids.size() + 1);
	}
}
```

## 原有笔记与解法

### 原始笔记

time O(min(m, n)) space O(min(m,n))

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isTweakedIdentical(TreeNode one, TreeNode two) {
      // Write your solution here
      if(one == null || two == null) {
        return one == null && two == null;
      }
      // recursive rule
      if(one.key != two.key) return false;
  
      return isTweakedIdentical(one.left, two.left) && isTweakedIdentical(one.right, two.right) || 
             isTweakedIdentical(one.left, two.right) && isTweakedIdentical(one.right, two.left);
    }
  }

/**
 * #### DFS
- 在DFS的基础上, 比对左左,左右,右左,右右
 */
```
