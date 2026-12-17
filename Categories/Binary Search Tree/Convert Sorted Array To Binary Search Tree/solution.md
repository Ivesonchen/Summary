# Convert Sorted Array To Binary Search Tree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |

## Problem

Given an integer array nums where the elements are sorted in ascending order, convert it to a height-balanced binary search tree.

```text
Example: nums = [-10,-3,0,5,9] -> a balanced BST such as
             0
            / \
          -3   9
          /   /
       -10   5
```

## 推荐算法

**每次选择当前有序区间的中点作为根**

数组已经升序排列。中点左侧的键组成左子树，中点右侧的键组成右子树。偶数长度时选靠右的中点，使两侧节点数至多相差一。每层都这样平分，左右子树的高度也至多相差一。

时间 O(n)，递归栈空间 O(log n)，输出树占 O(n)。只传下标，不复制子数组。

## 伪代码

```text
构造(左闭右开区间 [左, 右))：
    若区间为空，返回空
    中点 ← 左 + 向下取整((右 − 左) / 2)
    用中点处的值创建节点
    左孩子 ← 构造([左, 中点))
    右孩子 ← 构造([中点 + 1, 右))
    返回当前节点
返回构造([0, 数组长度))
```

## Solution

```java
class TreeNode {
	int val;
	TreeNode left, right;
	TreeNode(int val) { this.val = val; }
}

class Solution {
	public TreeNode sortedArrayToBST(int[] nums) {
		return build(nums, 0, nums.length);
	}

	private TreeNode build(int[] nums, int lo, int hi) {
		if (lo == hi) return null;
		int mid = lo + (hi - lo) / 2;
		TreeNode root = new TreeNode(nums[mid]);
		root.left = build(nums, lo, mid);
		root.right = build(nums, mid + 1, hi);
		return root;
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：分治。每次取当前区间的中点作为根 —— 中点保证左右子树节点数相差至多 1， 于是树天然平衡；又因为数组有序，左区间全部小于中点、右区间全部大于中点， 于是 BST 的性质自动成立。左右子区间递归构造即可。

Time  O(n) - each element becomes a node exactly once. Space O(log n) - recursion depth of a balanced tree.

### 原始代码（仅供对照）

```java
public class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return buildBalancedTree(nums, 0, nums.length - 1);
    }

    private TreeNode buildBalancedTree(int[] nums, int left, int right) {
        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = buildBalancedTree(nums, left, mid - 1);
        root.right = buildBalancedTree(nums, mid + 1, right);
        return root;
    }
}
```
