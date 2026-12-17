# Limit Tree Height by Deletions

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH, DYNAMIC_PROGRAMMING |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/69bc55471cbff60a929be330/practice?questionId=69bc554c1cbff60a929be332 |

## Problem

Given an **N-ary tree** where each node has an integer id and a list of children, calculate the **maximum height** of the tree after removing certain nodes. When a node is deleted, its children are promoted and connected directly to the deleted node's parent, similar to removing a node from a linked list while maintaining the chain.

The tree height is defined as the number of nodes on the longest path from the root to any leaf node. The root node will never be deleted, and a single-node tree has height `1`.

**Constraints:**
- 1 ≤ number of nodes ≤ `$$10^4$$`
- Node IDs are unique integers
- All ids in `deletedIds` exist in the tree
- The root node is not in `deletedIds`

**Example 1:**

> **Input:** deletedIds = [2]
>
> ```
>     1
>   / | \
>  2  3  4
> / \
> 5  6
> ```
>
> **Output:** 2
> **Explanation:** After deleting node 2, its children 5 and 6 are promoted to become direct children of node 1. The tree becomes:
>
> ```
>      1
>   / | | \
>  5  6 3  4
> ```
>
> The longest path is from node 1 to any of its children, so the height is 2.

**Example 2:**

> **Input:** deletedIds = []
>
> ```
> 1
> |
> 2
> |
> 3
> |
> 4
> ```
>
> **Output:** 4

**Example 3:**

> **Input:** deletedIds = [3]
>
> ```
>   1
>   |
>   2
>  / \
> 3   4
> ```
>
> **Output:** 3

## 推荐算法

**沿原树遍历，只给未删除的节点增加一层**

删除节点只是把它的孩子提升一级，并没有删除孩子所在的子树。因此一条路径的新长度正是路径上保留的节点数。把这个数传给孩子即可，不用真的重接树边。所有后代都删除时，保留下来的祖先也可能成为新叶子。

设有 n 个节点、d 个待删编号。平均时间 O(n + d)，删除集合和遍历栈共占 O(n + d) 空间。

## 伪代码

```text
把待删编号放入集合，最高层数置为 0
若根非空，将根和它上方的保留节点数 0 放入栈
每次从栈中取一个节点及其上方保留数
    若编号在删除集合中，保留数不变，但仍要处理孩子
    否则将保留数加 1，用它更新最高层数
    把每个孩子连同更新后的保留数压栈
返回最高层数，只有根留下时为 1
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

class Solution {
    private record Visit(TreeNode node, int keptAbove) {}

    public int calculateHeight(TreeNode root, List<Integer> deletedIds) {
        Set<Integer> deleted = new HashSet<>(deletedIds);
        Deque<Visit> stack = new ArrayDeque<>();
        if (root != null) {
            stack.push(new Visit(root, 0));
        }
        int height = 0;
        while (!stack.isEmpty()) {
            Visit visit = stack.pop();
            TreeNode node = visit.node();
            int depth = visit.keptAbove();
            if (!deleted.contains(node.val)) {
                depth++;
                height = Math.max(height, depth);
            }
            for (TreeNode child : node.children) {
                if (child != null) {
                    stack.push(new Visit(child, depth));
                }
            }
        }
        return height;
    }
}
```
