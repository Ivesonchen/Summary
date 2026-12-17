# Find Path in Fibonacci Tree

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | HARD |
| Topics | BINARY_TREE, RECURSION |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/685303ac1af0034b3227652d/practice?questionId=685303fe1af0034b3227652e |

## Problem

*(This question is a variation of the LeetCode question [2096. Step-By-Step Directions From a Binary Tree Node to Another](https://leetcode.com/problems/step-by-step-directions-from-a-binary-tree-node-to-another/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A **Fibonacci tree** is a binary tree defined recursively. For a tree of order `$$n$$` (denoted as `$$Fn(n)$$`), the left subtree is `$$Fn(n - 2)$$` and the right subtree is `$$Fn(n - 1)$$`. Below is an example of a Fibonacci tree of order 3.

<img src="https://res.cloudinary.com/algro/image/upload/v1750279667/production/post/685303ac1af0034b3227652d/sv9h647l8iviokivoxjm.jpg" alt="" height="300" width="260" />

Given a Fibonacci tree of a specific order `order`, its nodes are labeled in [pre-order traversal](https://en.wikipedia.org/wiki/Tree_traversal#Pre-order,_NLR) starting from `0` to `n - 1`, where `n` is the total number of nodes in the tree. And given two node labels, `source` and `dest`, return the path from `source` to `dest` as a string of directional moves:

* **'L'**: move from a node to its left child
* **'R'**: move from a node to its right child
* **'U'**: move from a node to its parent

**Constraints:**

* 2 ≤ `order`≤ 10
* 0 ≤ `source`, `dest` ≤ `n - 1`

**Example 1:**

> **Input:** order = 5, source = 5, dest = 7
> **Output:** "UUURL"
> **Explanation:**
> <img src="https://res.cloudinary.com/algro/image/upload/v1750280191/production/post/685303ac1af0034b3227652d/cpgouqtsdlwhlvr9tghs.jpg" alt="" height="400" width="900" />
> The Fibonacci tree of order 5 and its corresponding pre-order labeled version are shown above. The path from node 5 to node 7 is:
> - 5 → parent 3 ("U")
> - 3 → parent 1 ("U")
> - 1 → parent 0 ("U")
> - 0 → right child 6 ("R")
> - 6 → left child 7 ("L")

**Example 2:**

> **Input:** order = 4, source = 8, dest = 3
> **Output:** "UUULR"

**Example 3:**

> **Input:** order = 5, source = 4, dest = 13
> **Output:** "UUURRRL"

## 推荐算法

**用先序编号区间定位子树，在分叉处拼接路径**

先序遍历先访问根，再完整访问左、右子树。知道左子树大小就能判断编号属于哪一侧，无须建树。两点若在同侧就一起下降，分开时当前根是最近公共祖先，先向上回到它，再走向终点。

设树的阶数为 h。缓存各阶规模只需 O(h) 时间；Java 递归拼接字符串会反复复制，最坏总时间 O(h²)，递归栈、缓存和同时保留的路径共占 O(h) 空间。

## 伪代码

```text
记住 0 阶、1 阶各有一个节点，更高阶的大小为前两阶大小之和再加一
两编号相同就返回空串，否则令 s 为当前阶减二的子树大小
编号 0 是根，1 到 s 属于左侧，其余属于右侧
    进入左侧时阶数减二、编号减一；进入右侧时阶数减一、编号减去 (s + 1)
若终点是根，求根到起点的路径，返回相同长度的一串 U
若起点是根，按终点所在侧写 L 或 R，接上进入子树后从根到终点的路径
若两点在同侧，换算两个编号后在该侧递归
否则拼接起点到根、根到终点两段路径并返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    private Map<Integer, Integer> sizeCache = new HashMap<>(); // Cache to store computed Fibonacci tree sizes

    public String findPath(int order, int source, int dest) {
        if (source == dest) {
            return "";
        }

        // Calculate the starting index of right subtree
        int rightSubtreeStart = fibTreeSize(order - 2) + 1;

        // If destination is root
        if (dest == 0) {
            // Find path from dest to source and reverse it (all moves become 'U')
            String reversePath = findPath(order, dest, source);
            return "U".repeat(reversePath.length());
        }

        // If source is root
        else if (source == 0) {
            if (isInLeftSubtree(order, dest)) {
                // Go left, then find path in left subtree, adjust dest index for left subtree (subtract 1 for root)
                return "L" + findPath(order - 2, source, dest - 1);
            } else {
                // Go right, then find path in right subtree, adjust dest index for right subtree
                return "R" + findPath(order - 1, source, dest - rightSubtreeStart);
            }
        }

        // If both source and dest are not root
        else {
            boolean sourceInLeft = isInLeftSubtree(order, source);
            boolean destInLeft = isInLeftSubtree(order, dest);

            if (sourceInLeft && destInLeft) {
                // Both in left subtree - recurse in left subtree
                return findPath(order - 2, source - 1, dest - 1);
            } else if (!sourceInLeft && !destInLeft) {
                // Both in right subtree - recurse in right subtree
                return findPath(order - 1, source - rightSubtreeStart, dest - rightSubtreeStart);
            } else {
                // Nodes in different subtrees - go via root
                return findPath(order, source, 0) + findPath(order, 0, dest);
            }
        }
    }

    public int fibTreeSize(int order) {
        if (sizeCache.containsKey(order)) {
            return sizeCache.get(order);
        }

        int size;
        if (order <= 1) {
            size = 1; // Base case
        } else {
            size = fibTreeSize(order - 2) + fibTreeSize(order - 1) + 1;
        }

        sizeCache.put(order, size);
        return size;
    }

    public boolean isInLeftSubtree(int order, int nodeId) {
        return nodeId >= 1 && nodeId <= fibTreeSize(order - 2);
    }
}
```

## Signature

```java
public String findPath(int order, int source, int dest)
```

## Test cases

**Case 1**

```
Input:    order = 5
Input:    source = 5
Input:    dest = 7
Expected: "UUURL"
```

**Case 2**

```
Input:    order = 4
Input:    source = 8
Input:    dest = 3
Expected: "UUULR"
```

**Case 3**

```
Input:    order = 5
Input:    source = 4
Input:    dest = 13
Expected: "UUURRRL"
```

**Case 4**

```
Input:    order = 2
Input:    source = 2
Input:    dest = 1
Expected: "UL"
```

**Case 5**

```
Input:    order = 4
Input:    source = 3
Input:    dest = 3
Expected: ""
```
