# N-ary Tree Leaf Node Removal

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/68a615393a368733bb104244/practice?questionId=68a615443a368733bb104245 |

## Problem

*(This question is a variation of the LeetCode question [366. Find Leaves of Binary Tree](https://leetcode.com/problems/find-leaves-of-binary-tree/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given the root of an N-ary tree, implement a function to remove **all leaf nodes** (nodes with zero children) from the tree each day, simultaneously. Repeat this process day by day:

* On **each day**, after all current leaf nodes are removed, any nodes that **become** leaves (because their children were deleted) will be removed on the next day.
* Continue until the entire tree has been removed, with the root being the final node removed.

Return a list `days`, where `days[i]` is a list of the node values removed on the `$$(i + 1)^{\text{th}}$$` day. The order of values within each sublist does not matter.

**Example 1:**
> **Input:**
> ```
>   1
> / | \
> 2 3 4
> |
> 5
> ```
> **Output:** \[\[5, 3, 4], \[2], \[1]]
> **Explanation:**
> <img src="https://res.cloudinary.com/algro/image/upload/v1755716171/production/post/68a615393a368733bb104244/pj8dog19nxkh4lxuxg20.png" alt="" height="300" width="300" />
>
> - Day 1: Remove nodes 5, 3, and 4 (all leaves).
> - Day 2: Node 2 is now a leaf, so it is removed.
> - Day 3: Node 1 is now the only remaining node and is removed.

**Example 2:**

> **Input:**
> ```
> 1
> |
> 2
> |
> 3
> |
> 4
> ```
> **Output:** \[\[4], \[3], \[2], \[1]]

**Example 3:**

> **Input:**
> ```
>       1
>     / | \
>    2  3  4
>  / |     |\
> 5  6    7  8
>   /|\    \
> 9 10 11  12
> ```
>   **Output:** [[5, 9, 10, 11, 3, 12, 8], [6, 7], [2, 4], [1]]

## 推荐算法

**后序遍历，按子树高度分组记录删除轮次**

同一天删去的叶子不能让父节点当天也被删掉。父节点要等最后一个孩子消失后再多等一天。按这个关系从叶子向上算轮次，就能一次遍历得到每天的名单，不必真的逐日删树。

树有 n 个节点，高度为 h。时间 O(n)，递归栈占 O(h) 空间，保存全部名单需 O(n) 空间。

## 伪代码

```text
准备空的每日名单，空树直接返回空名单
计算一个节点的轮次时，先假设它是叶子，轮次为 0
    逐个求出孩子的轮次，用「孩子轮次加一」更新本节点的最大轮次
    如果这一轮还没有名单，就在末尾新建一组
    将节点值加入这一组，再把轮次返回给父节点
从根发起计算，按轮次从小到大返回各组，第 0 组就是第一天
```

## Solution

```java
import java.util.*;

// Definition for N-ary tree node
class Node {
    int val;
    List<Node> children;

    Node(int val) {
        this.val = val;
        this.children = new ArrayList<>();
    }
}

public class Solution {
    public List<List<Integer>> removeLeafNodes(Node root) {
        List<List<Integer>> days = new ArrayList<>();
        if (root == null)
            return days;

        dfs(root, days);
        return days;
    }

    private int dfs(Node node, List<List<Integer>> days) {
        int maxChildDay = 0;
        for (Node child : node.children) {
            maxChildDay = Math.max(maxChildDay, dfs(child, days) + 1);
        }

        if (days.size() == maxChildDay) {
            days.add(new ArrayList<>());
        }
        days.get(maxChildDay).add(node.val);
        return maxChildDay;
    }

    public static void main(String[] args) {
        // Test Case 1:
        //
        //   1
        // / | \
        // 2 3 4
        // |
        // 5
        //
        Node root1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);

        root1.children.add(node2);
        root1.children.add(node3);
        root1.children.add(node4);
        node2.children.add(node5);

        List<List<Integer>> res1 = (new Solution()).removeLeafNodes(root1);
        System.out.println(res1); // Expected: [[5, 3, 4], [2], [1]]

        // Test Case 2:
        // 1
        // |
        // 2
        // |
        // 3
        // |
        // 4
        //
        Node root2 = new Node(1);
        Node node2_2 = new Node(2);
        Node node3_2 = new Node(3);
        Node node4_2 = new Node(4);

        root2.children.add(node2_2);
        node2_2.children.add(node3_2);
        node3_2.children.add(node4_2);

        List<List<Integer>> res2 = (new Solution()).removeLeafNodes(root2);
        System.out.println(res2); // Expected: [[4], [3], [2], [1]]

        // Test Case 3:
        //
        //       1
        //     / | \
        //    2  3  4
        //  / |     |\
        // 5  6    7  8
        //   /|\    \
        // 9 10 11  12
        //
        Node root3 = new Node(1);
        Node n2 = new Node(2), n3 = new Node(3), n4 = new Node(4);
        Node n5 = new Node(5), n6 = new Node(6), n7 = new Node(7), n8 = new Node(8);
        Node n9 = new Node(9), n10 = new Node(10), n11 = new Node(11), n12 = new Node(12);

        root3.children.addAll(Arrays.asList(n2, n3, n4));
        n2.children.addAll(Arrays.asList(n5, n6));
        n4.children.addAll(Arrays.asList(n7, n8));
        n6.children.addAll(Arrays.asList(n9, n10, n11));
        n7.children.add(n12);

        List<List<Integer>> res3 = (new Solution()).removeLeafNodes(root3);
        System.out.println(res3); // Expected: [[5, 9, 10, 11, 3, 12, 8], [6, 7], [2, 4], [1]]

        // Test Case 4:
        Node root4 = new Node(42);
        List<List<Integer>> res4 = (new Solution()).removeLeafNodes(root4);
        System.out.println(res4); // Expected: [[42]]

        // Test Case 5:
        //
        //      1
        //  /  |  \  \
        // 2   3  4   5
        //
        Node root5 = new Node(1);
        Node c2 = new Node(2), c3 = new Node(3), c4 = new Node(4), c5 = new Node(5);
        root5.children.addAll(Arrays.asList(c2, c3, c4, c5));

        List<List<Integer>> res5 = (new Solution()).removeLeafNodes(root5);
        System.out.println(res5); // Expected: [[2, 3, 4, 5], [1]]

    }
}
```
