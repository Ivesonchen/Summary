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

思路：分治。每次取当前区间的中点作为根 —— 中点保证左右子树节点数相差至多 1， 于是树天然平衡；又因为数组有序，左区间全部小于中点、右区间全部大于中点， 于是 BST 的性质自动成立。左右子区间递归构造即可。

Time  O(n) - each element becomes a node exactly once. Space O(log n) - recursion depth of a balanced tree.

## Solution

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
