# Level With Maximum Nodes in an N-ary Tree

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68dc07829736cfa4e90623e2/practice?questionId=68dc2e1c9736cfa4e906240c |

## Problem

Given the `root` of an N-ary tree, your task is to find the level with the **maximum** number of nodes. The levels are 1-indexed, with the root being at level 1. If there is a tie and multiple levels share the same maximum number of nodes, you should return the **smallest** such level number. If the input tree is empty, the function should return `0`.

An N-ary tree is a rooted tree where each node can have zero or more children.

> **Note**: The N-ary tree structure for the input is built using level-order traversal, where a `null` value separates groups of children belonging to different parents. This is the same serialization format used by LeetCode for N-ary trees.

**Constraints:**
- The number of nodes in the tree is in the range [0, `$$10^5$$`].
- The total number of children across all nodes is less than `$$10^5$$`.

**Example 1:**
> **Input:** root = [1, null, 2, 3, 4, null, 5, 6, null, null, 7, 8, null, null, 9, 10, null, 11]
> **Output:** 3
> **Explanation:** The tree can be visualized as follows:
> ```
>           1
>        /  |  \
>       2   3   4
>      / \     / \
>     5   6   7   8
>        / \   \
>       9  10  11
> ```
> - Level 1 has 1 node (1).
> - Level 2 has 3 nodes (2, 3, 4).
> - Level 3 has 4 nodes (5, 6, 7, 8).
> - Level 4 has 3 nodes (9, 10, 11).
> - Level 3 has the maximum number of nodes (4), so the output is 3.

**Example 2:**
> **Input:** root = [1, null, 2, null, 3, null, 4]
> **Output:** 1

**Example 3:**
> **Input:** root = [1, null, 3, 2, 4]
> **Output:** 2

## 推荐算法

**按层遍历，出队前固定本层节点数**

每轮开始时队列里恰好是一整层。先记下队列长度，再只取出这些节点，就不会把刚加入的孩子算在本层。层号从 1 递增，只有数量严格变多才更新，平局时留下较小的层号。

节点数 n，最大层宽 w。时间 O(n)，队列至多容纳相邻两层的部分节点，空间 O(w)。

## 伪代码

```text
根为空就返回 0，否则把根入队，层号设为 1
队列非空时，先记下它此刻的长度 k
    若 k 大于已知最大层宽，同时更新最大层宽与答案层号
    恰好取出 k 个节点，依次把每个节点的所有孩子排到队尾
    层号加 1，开始处理下一层
返回记录的层号
```

## Solution

```java
import java.util.*;

class Node {
    Integer val;
    List<Node> children;

    public Node(Integer val, List<Node> children) {
        this.val = val;
        this.children = children != null ? children : new ArrayList<>();
    }

    public Node(Integer val) {
        this(val, null);
    }
}

public class Solution {
    public int getLevelWithMaxNodes(Node root) {
        if (root == null) {
            return 0;
        }

        LinkedList<Node> queue = new LinkedList<>();
        queue.offer(root);
        int maxNodes = 0;
        int resultLevel = 0;
        int level = 1;

        while (!queue.isEmpty()) {
            int numNodesInLevel = queue.size();

            // If the current level has more nodes, update maxNodes and resultLevel
            if (numNodesInLevel > maxNodes) {
                maxNodes = numNodesInLevel;
                resultLevel = level;
            }

            for (int i = 0; i < numNodesInLevel; i++) {
                Node node = queue.poll();
                for (Node child : node.children) {
                    queue.offer(child);
                }
            }

            level += 1;
        }

        return resultLevel;
    }

    // Helper function to build an N-ary tree from a list (level-order serialization)
    public static Node buildTree(List<Integer> data) {
        if (data == null || data.isEmpty() || data.get(0) == null) {
            return null;
        }

        Node root = new Node(data.get(0));
        LinkedList<Node> queue = new LinkedList<>();
        queue.offer(root);

        int i = 2;
        while (!queue.isEmpty() && i < data.size()) {
            Node parent = queue.poll();

            while (i < data.size() && data.get(i) != null) {
                Node child = new Node(data.get(i));
                parent.children.add(child);
                queue.offer(child);
                i += 1;
            }

            i += 1;
        }

        return root;
    }

    public static void main(String[] args) {
        System.out.println("===== Test 1 =====");
        //        1
        //     /  |  \
        //    2   3   4
        //   / \     / \
        //  5   6   7   8
        //     / \   \
        //    9  10  11
        List<Integer> data1 = Arrays.asList(1, null, 2, 3, 4, null, 5, 6, null, null, 7, 8, null, null, 9, 10, null, 11);
        Node root1 = buildTree(data1);
        Solution solver1 = new Solution();
        int result1 = solver1.getLevelWithMaxNodes(root1);
        System.out.println("Level with max nodes: " + result1);  // Expected: 3

        System.out.println("\n===== Test 2 =====");
        //   1
        //   |
        //   2
        //   |
        //   3
        //   |
        //   4
        List<Integer> data2 = Arrays.asList(1, null, 2, null, 3, null, 4);
        Node root2 = buildTree(data2);
        Solution solver2 = new Solution();
        int result2 = solver2.getLevelWithMaxNodes(root2);
        System.out.println("Level with max nodes: " + result2);  // Expected: 1

        System.out.println("\n===== Test 3 =====");
        //      1
        //    / | \
        //   3  2  4
        List<Integer> data3 = Arrays.asList(1, null, 3, 2, 4);
        Node root3 = buildTree(data3);
        Solution solver3 = new Solution();
        int result3 = solver3.getLevelWithMaxNodes(root3);
        System.out.println("Level with max nodes: " + result3);  // Expected: 2

        System.out.println("\n===== Test 4 =====");
        //      1
        // / | | | | \
        // 2  3 4 5 6  7
        List<Integer> data4 = Arrays.asList(1, null, 2, 3, 4, 5, 6, 7);
        Node root4 = buildTree(data4);
        Solution solver4 = new Solution();
        int result4 = solver4.getLevelWithMaxNodes(root4);
        System.out.println("Level with max nodes: " + result4);  // Expected: 2

        System.out.println("\n===== Test 5 =====");
        Node root5 = buildTree(Arrays.asList(1));
        Solution solver5 = new Solution();
        int result5 = solver5.getLevelWithMaxNodes(root5);
        System.out.println("Level with max nodes: " + result5);  // Expected: 1

        System.out.println("\n===== Test 6 =====");
        Node root6 = buildTree(new ArrayList<>());
        Solution solver6 = new Solution();
        int result6 = solver6.getLevelWithMaxNodes(root6);
        System.out.println("Level with max nodes: " + result6);  // Expected: 0

        System.out.println("\n===== Test 7 =====");
        //      1
        //    / | \
        //   2  3  4
        //  /\  |
        // 5  6 7
        List<Integer> data7 = Arrays.asList(1, null, 2, 3, 4, null, 5, 6, null, 7);
        Node root7 = buildTree(data7);
        Solution solver7 = new Solution();
        int result7 = solver7.getLevelWithMaxNodes(root7);
        System.out.println("Level with max nodes: " + result7);  // Expected: 2
    }
}
```
