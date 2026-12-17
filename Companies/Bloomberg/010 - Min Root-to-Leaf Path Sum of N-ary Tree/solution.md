# Min Root-to-Leaf Path Sum of N-ary Tree

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | MEDIUM |
| Topics | RECURSION, DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68d84917ae12841706c1fc73/practice?questionId=68d849afae12841706c1fc74 |

## Problem

Given an N-ary tree, find the path from the root to any leaf that has the **minimum** sum of values. Return this minimum sum.

An N-ary tree is a tree in which each node can have an arbitrary number of children. A leaf is a node with no children. The path sum is calculated by adding the values of all nodes along a path from the root down to a leaf.

> **Note**: The N-ary tree structure for the input is built using level-order traversal, where a `null` value separates groups of children belonging to different parents. This is the same serialization format used by LeetCode for N-ary trees.

**Constraints:**

-   `$$-10^{5}$$` ≤ `node.value` ≤ `$$10^{\text{6}}$$`

**Example 1:**
> **Input:** root = [1, null, 2, 3, 4, 5, null, null, 6, 7, null, 8, null, 9, 10, null, null, 11, null, 12, null, 13, null, null, 14]
> **Output:** 3
> **Explanation:** The tree can be visualized as follows:
> ```
>             1
>       /   |   \   \
>      2    3    4    5
>          / \    |   / \
>         6   7   8   9  10
>             |   |   |
>             11  12  13
>             |
>             14
> ```
> The path 1 -> 2 has a sum of 1 + 2 = 3. This is the minimum sum among all possible root-to-leaf paths.

**Example 2:**
> **Input:** root = [10, null,  5, null, 1, null, -1]
> **Output:** 15

**Example 3:**
> **Input:** root = [1, null, 10, 20, 5, null, None, 1, 1, null]
> **Output:** 6

## 推荐算法

**队列携带从根到当前节点的累计和**

树中从根到每个节点只有一条路径，给孩子传递父节点的累计和即可。必须走到没有孩子的节点才算完成。即使中途总和很大，也不能剪掉这条分支，因为后面可能有负值。

节点数 n，最大层宽 w。时间 O(n)，队列空间 O(w)。途中按 long 累加，只有最终最小和超出 int 时才抛出 ArithmeticException。

## 伪代码

```text
空树返回 0，否则把 (根, 根值) 放入队列
把最小路径和设为无穷
队列非空时，取出节点和到它为止的累计和
    若它没有孩子，就用该累计和更新最小路径和
    对每个孩子，把 (孩子, 累计和 + 孩子值) 放入队尾
返回所有叶子中最小的路径和
```

## Solution

```java
import java.util.*;

class Node {
    int val;
    List<Node> children;
    public Node() { this(0); }
    public Node(int val) { this(val, null); }
    public Node(int val, List<Node> children) {
        this.val = val;
        this.children = children != null ? children : new ArrayList<>();
    }
}

public class Solution {
    private record State(Node node, long sum) {}

    public int minPathSum(Node root) {
        if (root == null) return 0;
        Queue<State> queue = new ArrayDeque<>();
        queue.add(new State(root, root.val));
        long best = Long.MAX_VALUE;
        while (!queue.isEmpty()) {
            State state = queue.remove();
            if (state.node().children.isEmpty()) best = Math.min(best, state.sum());
            for (Node child : state.node().children) {
                queue.add(new State(child, state.sum() + child.val));
            }
        }
        return Math.toIntExact(best);
    }

    public static Node buildTree(List<Integer> data) {
        if (data == null || data.isEmpty() || data.get(0) == null) return null;
        Node root = new Node(data.get(0));
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        int i = 2;
        while (!queue.isEmpty() && i < data.size()) {
            Node parent = queue.remove();
            while (i < data.size() && data.get(i) != null) {
                Node child = new Node(data.get(i++));
                parent.children.add(child);
                queue.add(child);
            }
            i++;
        }
        return root;
    }
}
```
