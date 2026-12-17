# Find Path in N-ary Tree

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6772e0d9dd9437f8aa275b00/practice?questionId=6772e2e1dd9437f8aa275b01 |

## Problem

Given the root of an N-ary tree and a sequence of integers representing a path, determine whether this path exists in the tree. Each node in the tree may have multiple children, and node values are not guaranteed to be unique. A valid path must start from the root but does not need to end at a leaf node.

**Constraints:**
- The number of nodes in the tree is in the range `$$[1, 10^4]$$`
- `$$1 \leq \text{Node.val} \leq 10^5$$`
- `$$1 \leq \text{path.length} \leq 1000$$`
- The tree is a valid N-ary tree.
- The path consists of integers representing node values.

**Example 1:**
> **Input:**
> - Tree Structure:
>   ```
>            1
>         /  |  \
>       2    3    2
>      /          / \
>     5          4   3
>   ```
> - path = [1, 2, 5]
>
> **Output:** true
**Explanation:** The path [1, 2, 5] exists starting from the root node 1, then to child node 2, and finally to child node 5.

**Example 2:**
> **Input:**
> - Tree Structure:
>   ```
>             1
>           /   \
>         2       3
>      / | \      / \
>     3  4  4    4   5
>     |
>     6
>   ```
> - path = [3, 5]
>
> **Output:** false
**Explanation:** The path [3, 5] exists in the tree but it's not a valid path because it's doesn't start from the root node.

## 推荐算法

**从根开始按序列深度优先匹配**

路径必须从根出发，每向下一层就匹配序列的下一个值。同值的兄弟节点可能通向不同的后续路径，所以一支失败后还要试其他分支。最后一个值匹配成功时，当前节点不必是叶子。

节点数 n，树高 h，序列长度 m。序列支持常数时间下标访问时，最坏时间 O(n)，递归栈空间 O(min(h, m))。

## 伪代码

```text
若树为空或序列为空，返回假
从根节点和序列第一个位置开始匹配
匹配节点与位置 i 时
    节点不存在或值不等于第 i 项，当前分支失败
    若第 i 项已经是最后一项，立即返回真
    让每个孩子尝试匹配位置 i+1，任一成功就返回真
    所有孩子都失败才返回假
```

## Solution

```java
import java.util.*;

class TreeNode {
    int val;
    List<TreeNode> children;

    TreeNode(int val) {
        this.val = val;
        this.children = new ArrayList<>();
    }
}

public class Solution {
    public boolean doesPathExist(TreeNode root, List<Integer> path) {
        if (root == null || path == null || path.isEmpty()) {
            return false;
        }
        return dfs(root, path, 0);
    }

    private boolean dfs(TreeNode node, List<Integer> path, int index) {
        if (node == null || node.val != path.get(index)) {
            return false;
        }

        if(index == path.size() - 1){
            return true;
        }

        for (TreeNode child : node.children) {
            if (dfs(child, path, index + 1)) {
                return true;
            }
        }
        return false;
    }

    // Test cases
    public static void main(String[] args) {
        // Test case 1
        // Tree structure:
        //         1
        //       / | \
        //      2  3  2
        //     /     / \
        //    5     4   3
        TreeNode root1 = new TreeNode(1);
        TreeNode child1_1 = new TreeNode(2);
        TreeNode child1_2 = new TreeNode(3);
        TreeNode child1_3 = new TreeNode(2);
        TreeNode grandChild1_1 = new TreeNode(5);
        TreeNode grandChild1_2 = new TreeNode(4);
        TreeNode grandChild1_3 = new TreeNode(3);

        root1.children = List.of(child1_1, child1_2, child1_3);
        child1_1.children = List.of(grandChild1_1);
        child1_3.children = List.of(grandChild1_2, grandChild1_3);

        Solution solution1 = new Solution();
        System.out.println("==== Test case 1 ====");
        System.out.println(solution1.doesPathExist(root1, List.of(1, 2, 5))); // Expected output: true
        System.out.println(solution1.doesPathExist(root1, List.of(1, 2, 3))); // Expected output: true
        System.out.println(solution1.doesPathExist(root1, List.of(2, 3))); // Expected output: false
        System.out.println(solution1.doesPathExist(root1, List.of(2, 4))); // Expected output: false
        System.out.println(solution1.doesPathExist(root1, List.of(1, 2, 3, 4))); // Expected output: false

        // Test case 2
        // Tree structure:
        //          1
        //        /   \
        //      2       3
        //    / | \    / \
        //   3  4  4  4   5
        //   |
        //   6
        TreeNode root2 = new TreeNode(1);
        TreeNode child2_1 = new TreeNode(2);
        TreeNode child2_2 = new TreeNode(3);
        TreeNode grandChild2_1 = new TreeNode(3);
        TreeNode grandChild2_2 = new TreeNode(4);
        TreeNode grandChild2_3 = new TreeNode(4);
        TreeNode grandChild2_4 = new TreeNode(4);
        TreeNode grandChild2_5 = new TreeNode(5);
        TreeNode grandChild3_1 = new TreeNode(5);

        root2.children = List.of(child2_1, child2_2);
        child2_1.children = List.of(grandChild2_1, grandChild2_2, grandChild2_3);
        child2_2.children = List.of(grandChild2_4, grandChild2_5);
        grandChild2_1.children = List.of(grandChild3_1);

        Solution solution2 = new Solution();
        System.out.println("==== Test case 2 ====");
        System.out.println(solution2.doesPathExist(root2, List.of(3, 5))); // Expected output: false
        System.out.println(solution2.doesPathExist(root2, List.of(1, 3, 5))); // Expected output: true
        System.out.println(solution2.doesPathExist(root2, List.of(1, 2, 4))); // Expected output: true
        System.out.println(solution2.doesPathExist(root2, List.of(3, 4))); // Expected output: false
        System.out.println(solution2.doesPathExist(root2, List.of(1))); // Expected output: true
        System.out.println(solution2.doesPathExist(root2, List.of(1, 3, 2))); // Expected output: false
    }
}
```
