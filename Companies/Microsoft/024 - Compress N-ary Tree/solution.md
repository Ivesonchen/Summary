# Compress N-ary Tree

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67e4be5650b60b77022f3860/practice?questionId=67e4db7050b60b77022f386f |

## Problem

Given an n-ary tree where each node has a **unique** value, implement a function to compress the tree by "compressing" specified nodes in `compressedNodes` list. When a node is compressed, its children are promoted to be direct children of its parent. Note that the root is never compressed. Return the modified tree's root.

**Constraints:**
- All node values are unique.
- The compression list will never include the root.
- The tree is represented using nodes with a list of children.

**Example 1:**
> **Input:**
> - Tree Structure:
> ```
>      A
>     / \
>    B   C
>   / \   \
>  D   E   F
> ```
> - compressedNodes = ["B", "F"]
>
> **Output:**
> ```
>      A
>    / | \
>   D  E  C
> ```
> **Explanation:**
>After compressing node "B", its children ("D", "E") are promoted as direct children of node "A".  And compressing node "F" removes "F" itself, but "F" has no children to promote.

**Example 2:**
> **Input:**
> - Tree Structure:
>     ```
>              A
>          /   |   \
>         B    C    D
>         |    |
>         E    F
>        / \
>       G   H
>     ```
> - compressedNodes = ["B", "C", "E"]
>
> **Output:**
>
>
>                A
>          /   |   |   \
>         G    H   F    D
>

**Example 3:**
> **Input:**
> - Tree Structure:
>     ```
>               M
>             /   \
>            N      O
>            |    / | \
>            P   Q  R  S
>            |
>            T
>     ```
> - compressedNodes = ["N", "O", "Q"]
>
> **Output:**
>
>               M
>           /   |   \
>          P    R    S
>          |
>          T

## 推荐算法

**后序遍历，让保留下来的后代接替被压缩的孩子**

若父子两层都要移除，必须先知道子树内部最终留下了谁。先递归整理孩子，再决定把孩子本身还是它整理好的孩子列表接回。这样提升后代时不会打乱原有兄弟顺序。

设有 n 个节点、m 个待压缩值、树高 h，P 为所有层复制的孩子引用总数。平均时间 O(n + m + P)，P 最坏可达 O(nh)；集合、活动列表和递归栈通常占 O(n + m + h) 空间，保留被移除节点的外部引用会额外保留其列表。

## 伪代码

```text
空树返回空；把待压缩的节点值放入集合
处理任意节点时，准备一份新的孩子列表
按原顺序处理它的每个孩子：
    先递归完成这个孩子内部的压缩
    若孩子需要被压缩，按顺序追加它剩下的孩子；叶子不追加任何项
    否则追加这个孩子本身
替换当前节点的孩子列表，返回始终保留的根
```

## Solution

```java
import java.util.*;

class TreeNode {
    String value;
    List<TreeNode> children;

    public TreeNode(String value) {
        this.value = value;
        this.children = new ArrayList<>();
    }

    public void addChild(TreeNode child) {
        this.children.add(child);
    }
}
public class Solution {
    public TreeNode compressTree(TreeNode root, List<String> compressedNodes) {
        if (root == null) return null;
        Set<String> set = new HashSet<>(compressedNodes);
        compress(root, set);
        return root;
    }

    private void compress(TreeNode node, Set<String> set) {
        if (node == null) return;

        List<TreeNode> newChildren = new ArrayList<>();
        for (TreeNode child : node.children) {
            compress(child, set);
            if (set.contains(child.value)) {
                // Promote child's children to current node
                newChildren.addAll(child.children);
            } else {
                newChildren.add(child);
            }
        }
        node.children = newChildren;
    }

    // Helper function to convert the tree to list (level order traversal)
    // N-ary tree input serialization is represented in their level order traversal, each group of children is separated by the null value.
    public static List<String> serializeTree(TreeNode node) {
        List<String> result = new ArrayList<>();
        if (node == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(node);

        while (!queue.isEmpty()) {
            int size = queue.size();
            for(int i=0; i<size; i++) {
                TreeNode current = queue.poll();
                result.add(current.value);
                for (TreeNode child : current.children) {
                    queue.offer(child);
                }
            }
            result.add("null");
        }

        result.remove(result.size() - 1);
        return result;
    }

    // Test cases
    public static void main(String[] args) {
        // Test Case 1
        /*
        Tree before compression:
           A
         /   \
        B     C
        |\    |
        D E   F

        Compressed nodes: [B, F]

        Expected compressed tree:
           A
         / | \
        D  E  C
        */
        System.out.println("Test Case 1:");
        TreeNode A = new TreeNode("A");
        TreeNode B = new TreeNode("B");
        TreeNode C = new TreeNode("C");
        TreeNode D = new TreeNode("D");
        TreeNode E = new TreeNode("E");
        TreeNode F = new TreeNode("F");
        A.addChild(B);
        A.addChild(C);
        B.addChild(D);
        B.addChild(E);
        C.addChild(F);

        Solution solution1 = new Solution();
        solution1.compressTree(A, Arrays.asList("B", "F"));
        System.out.println(serializeTree(A)); // Expected output: [A, null, D, E, C]

        // Test Case 2
        /*
        Tree before compression:
           A
        /  |  \
        B  C  D
        |  |
        E  F
        |\
        G H

        Compressed nodes: [B, C, E]

        Expected compressed tree:
           A
        / | | \
        G H  F  D
        */
        System.out.println("Test Case 2:");
        TreeNode A2 = new TreeNode("A");
        TreeNode B2 = new TreeNode("B");
        TreeNode C2 = new TreeNode("C");
        TreeNode D2 = new TreeNode("D");
        TreeNode E2 = new TreeNode("E");
        TreeNode F2 = new TreeNode("F");
        TreeNode G2 = new TreeNode("G");
        TreeNode H2 = new TreeNode("H");
        A2.addChild(B2);
        A2.addChild(C2);
        A2.addChild(D2);
        B2.addChild(E2);
        C2.addChild(F2);
        E2.addChild(G2);
        E2.addChild(H2);

        Solution solution2 = new Solution();
        solution2.compressTree(A2, Arrays.asList("B", "C", "E"));
        System.out.println(serializeTree(A2)); // Expected output: [A, null, G, H, F, D]

        // Test Case 3
        /*
        Tree before compression:
             M
          /    \
        N        O
        |      / | \
        P     Q  R  S
        |
        T

        Compressed nodes: [N, O, Q]

        Expected compressed tree:
            M
         /  |  \
        P   R   S
        |
        T
        */
        System.out.println("Test Case 3:");
        TreeNode M = new TreeNode("M");
        TreeNode N = new TreeNode("N");
        TreeNode O = new TreeNode("O");
        TreeNode P = new TreeNode("P");
        TreeNode Q = new TreeNode("Q");
        TreeNode R = new TreeNode("R");
        TreeNode S = new TreeNode("S");
        TreeNode T = new TreeNode("T");
        M.addChild(N);
        M.addChild(O);
        N.addChild(P);
        P.addChild(T);
        O.addChild(Q);
        O.addChild(R);
        O.addChild(S);

        Solution solution3 = new Solution();
        solution3.compressTree(M, Arrays.asList("N", "O", "Q"));
        System.out.println(serializeTree(M)); // Expected output: [M, null, P, R, S, null, T]
    }
}
```
