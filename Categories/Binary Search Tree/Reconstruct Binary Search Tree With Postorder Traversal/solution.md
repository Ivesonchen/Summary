# Reconstruct Binary Search Tree With Postorder Traversal

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |
| Group | 3 - Hard |

## Problem

Given the postorder traversal sequence of a binary search tree, reconstruct the original tree.

**Assumptions**

- The given sequence is not null
- There are no duplicate keys in the binary search tree

**Examples**

```text
postorder traversal = {1, 4, 3, 11, 8, 5}
```

- the corresponding binary search tree is

```text
        5

      /    \

    3        8

  /   \        \

1      4        11
```

## 推荐算法

**倒读后序，先在较大键的范围里建右子树**

倒过来看，后序的访问次序变成根、右、左。创建根以后，先让右子树读取比根大的连续部分，再由左子树读取较小的部分。保留祖先传下来的另一侧边界，避免把相邻子树的键也读进来。

时间 O(n)，递归栈空间 O(h)，新树占 O(n)。h 是重建后的树高，最坏可达 n。

## 伪代码

```text
将共享读指针放在后序的最后一项
还原(允许的开区间 (下界, 上界))：
    若指针已越过数组开头，返回空
    若指针处的键 x 不满足 下界 < x < 上界，不移动指针并返回空
    取走 x 建根，将指针向数组开头移一位
    右孩子 ← 还原((x, 上界))
    左孩子 ← 还原((下界, x))
    返回接好右、左子树的根
用覆盖全部 int 键的开区间开始还原并返回结果
```

## Solution

```java
class TreeNode {
	int key;
	TreeNode left, right;
	TreeNode(int key) { this.key = key; }
}

class Solution {
	public TreeNode reconstruct(int[] post) {
		int[] next = {post.length - 1};
		return restore(post, next, Long.MIN_VALUE, Long.MAX_VALUE);
	}

	private TreeNode restore(int[] post, int[] next, long low, long high) {
		if (next[0] < 0) return null;
		int key = post[next[0]];
		if (key <= low || key >= high) return null;
		next[0]--;
		TreeNode root = new TreeNode(key);
		root.right = restore(post, next, key, high);
		root.left = restore(post, next, low, key);
		return root;
	}
}
```

## 原有笔记与解法

### 原始笔记

Tao-Lu

### 原始代码（仅供对照）

```java
public class Solution {
    int index = -1;
    public TreeNode reconstruct(int[] post) {
      // Write your solution here
      this.index = post.length - 1;
  
      return helper(post, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
  
    public TreeNode helper(int[] post, int lower, int upper){
      if(index < 0 ) return null;
      int val = post[index];
  
      if(val < lower || val > upper) return null;
  
  
      index --;
      TreeNode root = new TreeNode(val);
  
      root.right = helper(post, val, upper);
      root.left = helper(post, lower, val);
  
      return root;
    }
}

//Construct a BST using Post-Order traversal  另一种方法
private static TreeNode ConstructBST(int[] nodes, int start, int end){
  if(end<start)
    return null;
  TreeNode root = new TreeNode(nodes[end]);
  if(end==start)
    return root;
  int i=end-1;
  while(i>=start){
    if(nodes[i]<root.val)
      break;
    i--;
  }
  root.left = ConstructBST(nodes, start, i);
  root.right = ConstructBST(nodes, i+1, end-1);
  return root;
}
```
