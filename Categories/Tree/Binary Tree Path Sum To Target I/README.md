# Binary Tree Path Sum To Target I

| Field | Value |
| --- | --- |
| Category | Tree |
| Group | 2 - Medium |

## Problem

Given a binary tree and a target sum, determine if the tree has a root-to-leaf path such that adding up all the values along the path equals the given target.

**Example**

- Given the below binary tree and target = 16,

```text
              5
             / \
            4   8
           /   / \
          1    3  4
         /  \      \
        7    2      1
```

- return true, as there exist a root-to-leaf path 5-8-3 which sum is 16.

## Approach

需要深刻理解 recursion 的写法

## Solution

```java
public class Solution {
    public boolean exist(TreeNode root, int target) {
      // Write your solution here
      if(root == null) return false;
  
      if(root.left == null && root.right == null && target - root.key == 0) return true;
  
      return exist(root.left, target - root.key) || exist(root.right, target - root.key);
    }
}
```
