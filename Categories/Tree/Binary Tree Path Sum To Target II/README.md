# Binary Tree Path Sum To Target II

| Field | Value |
| --- | --- |
| Category | Tree |

## Problem

Binary Tree Path Sum To Target II (Path Sum II)

Given the root of a binary tree and an integer target, return all root-to-leaf paths where the sum of the node values along the path equals target.

**Example**

```text
         5
        / \
       4   8
      /   / \
     11  13  4
    / \     / \
   7   2   5   1
  target = 22 -> [[5,4,11,2],[5,8,4,5]]
```

- 思路：DFS + 回溯。沿路径把节点值加入 currentPath 并从 target 中扣掉，
- 到达叶子节点时若剩余值恰好为 0，就把当前路径的一份拷贝加入结果。
- 递归返回前必须把自己从 currentPath 里移除（回溯），
- 否则兄弟分支会看到脏数据。

- Time  O(n^2) worst case - visiting n nodes, and copying a path costs O(n).
- Space O(h) for the recursion stack plus O(n) for the path buffer.

## Solution

```java
public class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int target) {
        List<List<Integer>> allPaths = new ArrayList<>();
        List<Integer> currentPath = new ArrayList<>();
        collectPaths(root, target, currentPath, allPaths);
        return allPaths;
    }

    private void collectPaths(TreeNode node, int remaining,
                              List<Integer> currentPath, List<List<Integer>> allPaths) {
        if (node == null) {
            return;
        }

        currentPath.add(node.val);
        remaining -= node.val;

        if (node.left == null && node.right == null && remaining == 0) {
            allPaths.add(new ArrayList<>(currentPath));
        } else {
            collectPaths(node.left, remaining, currentPath, allPaths);
            collectPaths(node.right, remaining, currentPath, allPaths);
        }

        currentPath.remove(currentPath.size() - 1);
    }
}
```
