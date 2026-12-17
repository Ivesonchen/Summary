# Merge N-ary Tree

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH, RECURSION |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/688b83823867670cfb89414b/practice?questionId=688b838d3867670cfb89414c |

## Problem

*(This question is a variation of the LeetCode question [617. Merge Two Binary Trees](https://leetcode.com/problems/merge-two-binary-trees/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Implement a function `mergeTrees(TreeNode root1, TreeNode root2)` that takes two **n-ary trees** and returns a new n-ary tree formed by merging them node by node. Each node contains an integer value and a list of children; children are aligned by their index in the `children` list. The merge rules are:

* If both trees have a node at the same position (0-based children array), the merged node's value is the sum of the two original values.
* If only one tree has a node at a position, the merged tree should include a copy of that entire subtree.

The definition of an n-ary tree node is below:
```java
class Node {
    int val;
    List<Node> children;
    ...
}
```

Return the root of the newly merged tree.

**Example 1:**
> **Input:**
> * root1
> ```
>    1
>  / | \
> 2  3  5
> ```
> * root2
> ```
>   4
>   |
>   6
> ```
> **Output:**
> ```
>    5
>  / | \
>8  3  5
> ```
> **Explanation:** The merged root has value 1 + 4 = 5. Its first child becomes 2 + 6 = 8, and its other children remain the same as the first tree.
> <img src="https://res.cloudinary.com/algro/image/upload/v1754952261/production/post/688b83823867670cfb89414b/u1mgdvsyukm8tq1fqmzx.png" alt="" height="400" width="350" />

**Example 2:**
> **Input:**
> * root1
> ```
>   1
>  / \
> 2   3
> ```
> * root2
> ```
>   2
>  / \
> 1   4
> ```
> **Output:**
> ```
>   3
>  / \
> 3   7
> ```

**Example 3:**

> **Input:**
> * root1
> ```
>   1
>  / \
> 2   3
>|   |
>4   5
>     |
>     7
> ```
> * root2
> ```
>    2
>  / | \
> 1  4  9
> |  |
> 3  6
>    |
>    8
> ```
> **Output:**
> ```
>    3
>  / | \
> 3  7  9
> |  |
> 7  11
>    |
>    15
> ```

## 推荐算法

**按孩子下标配对，用队列逐层建立独立的新树**

两棵树是否对齐取决于从根开始的孩子下标序列，不取决于节点值或所在层。某一侧缺失时可以把它的贡献看成零，但仍要新建另一侧的每个节点，避免以后修改结果时连原树也被改掉。

两树分别有 m、n 个节点，合并后最大层宽为 w。时间 O(m + n)，队列占 O(w) 空间，新树最多占 O(m + n) 空间。

## 伪代码

```text
建立一对节点的副本时，若两边都空就返回空节点
    否则将存在的节点值相加，新建节点，把两侧原节点和新节点一起入队
先按此规则建立新根
每次从队列取出一组节点，把缺失一侧的孩子列表看作空表
    按下标从 0 走到较长孩子列表的末尾，越界的一侧取空节点
    为这一对孩子建立副本，按原下标顺序接到新父节点下
队列处理完后返回新根
```

## Solution

```java
import java.util.*;

class Node {
    int val;
    List<Node> children = new ArrayList<>();

    Node(int val) {
        this.val = val;
    }
}

public class Solution {
    private record Work(Node first, Node second, Node output) {}

    private Node create(Node a, Node b, Queue<Work> queue) {
        if (a == null && b == null) return null;
        int left = a == null ? 0 : a.val;
        int right = b == null ? 0 : b.val;
        Node copy = new Node(left + right);
        queue.add(new Work(a, b, copy));
        return copy;
    }

    public Node mergeTrees(Node root1, Node root2) {
        Queue<Work> queue = new ArrayDeque<>();
        Node root = create(root1, root2, queue);
        while (!queue.isEmpty()) {
            Work work = queue.remove();
            List<Node> a = work.first == null ? List.of() : work.first.children;
            List<Node> b = work.second == null ? List.of() : work.second.children;
            for (int i = 0; i < Math.max(a.size(), b.size()); i++) {
                Node x = i < a.size() ? a.get(i) : null;
                Node y = i < b.size() ? b.get(i) : null;
                work.output.children.add(create(x, y, queue));
            }
        }
        return root;
    }

    public List<List<Integer>> printLevelOrder(Node root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<Node> queue = new ArrayDeque<>();
        if (root != null) queue.add(root);
        while (!queue.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                Node node = queue.remove();
                level.add(node.val);
                for (Node child : node.children) {
                    if (child != null) queue.add(child);
                }
            }
            result.add(level);
        }
        return result;
    }
}
```
