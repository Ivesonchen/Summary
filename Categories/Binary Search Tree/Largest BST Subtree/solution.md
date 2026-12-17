# Largest BST Subtree

| Field | Value |
| --- | --- |
| Category | Binary Search Tree |

## Problem

Given a binary tree, find the largest subtree which is a Binary Search Tree (BST), where largest means subtree with largest number of nodes in it.

**Note**

- A subtree must include all of its descendants.

**Example**

```text
Input: [10,5,15,1,8,null,7]

   10
   / \
  5  15
 / \   \
1   8   7
```

- Output: 3
- Explanation: The Largest BST Subtree in this case is the highlighted one.

```text
             The return value is the subtree's size, which is 3.
```

**Follow up**

- Can you figure out ways to solve it with O(n) time complexity?

- Hint:
- You can recursively use algorithm similar to 98.
- Validate Binary Search Tree at each node of the tree, which will result in O(nlogn) time complexity.

## 推荐算法

**后序合并整棵子树的有序性、键值范围与最大合法规模**

候选子树必须包含全部后代。只有左右整棵子树都合法，且左侧最大值小于根、右侧最小值大于根，才能把它们合在一起。合并成功时，最大规模就是整棵子树的大小。失败时只能在左右孩子已有的答案中取较大者。

时间 O(n)，每个节点只合并一次。递归栈与各层保留的统计结果占 O(h) 空间，h 是树高。

## 伪代码

```text
统计(节点)：
    空树返回 (合法, 最小值为正无穷, 最大值为负无穷, 最佳规模 0)
    先取得左子树和右子树各自的统计结果
    若两侧都合法且 左最大值 < 当前值 < 右最小值：
        最小值 ← min(左最小值, 当前值)，最大值 ← max(右最大值, 当前值)
        返回 (合法, 最小值, 最大值, 左最佳规模 + 1 + 右最佳规模)
    否则返回 (不合法, 范围无效, 两侧最佳规模中的较大者)
返回根的最佳规模
```

## Solution

```java
class TreeNode {
	int val;
	TreeNode left, right;
	TreeNode(int val) { this.val = val; }
}

class Solution {
	private record Info(boolean valid, long min, long max, int best) {}

	public int largestBSTSubtree(TreeNode root) {
		return inspect(root).best();
	}

	private Info inspect(TreeNode node) {
		if (node == null) return new Info(true, Long.MAX_VALUE, Long.MIN_VALUE, 0);
		Info left = inspect(node.left);
		Info right = inspect(node.right);
		if (left.valid() && right.valid() && left.max() < node.val && node.val < right.min()) {
			long min = Math.min(left.min(), node.val);
			long max = Math.max(right.max(), node.val);
			return new Info(true, min, max, left.best() + 1 + right.best());
		}
		return new Info(false, 0, 0, Math.max(left.best(), right.best()));
	}
}
```

## 原有笔记与解法

### 原始笔记

O()

### 原始代码（仅供对照）

```java
class Solution {
    public int largestBSTSubtree(TreeNode root) {
        if(root == null) return 0;
        if(isValid(root, Integer.MIN_VALUE, Integer.MAX_VALUE)) return count(root);
        return Math.max(largestBSTSubtree(root.left), largestBSTSubtree(root.right));
    }
    
    public boolean isValid(TreeNode root, int min, int max) {
        if(root == null) return true;
        if(root.val <= min || root.val >= max) return false;
        return isValid(root.left, min, root.val) && isValid(root.right, root.val, max);
    }
    
    public int count(TreeNode root) {
        if(root == null) return 0;
        return count(root.left) + count(root.right) + 1;
    }
}

//O(n)

public class Solution {
    
  // return array for each node: 
  //     [0] --> min
  //     [1] --> max
  //     [2] --> largest BST in its subtree(inclusive)
  
  public int largestBSTSubtree(TreeNode root) {
      int[] ret = largestBST(root);
      return ret[2];
  }
  
  private int[] largestBST(TreeNode node){
      if(node == null){
          return new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
      }
      int[] left = largestBST(node.left);
      int[] right = largestBST(node.right);
      if(node.val > left[1] && node.val < right[0]){
          return new int[]{Math.min(node.val, left[0]), Math.max(node.val, right[1]), left[2] + right[2] + 1};
      }else{
          return new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, Math.max(left[2], right[2])};
      }
  }
}
```
