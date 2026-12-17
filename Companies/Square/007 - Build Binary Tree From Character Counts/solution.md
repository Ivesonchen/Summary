# Build Binary Tree From Character Counts

| Field | Value |
| --- | --- |
| Company | Square |
| Difficulty | MEDIUM |
| Topics | BINARY_TREE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/square/coding-questions/68f0129c742c37be9dc830dc/practice?questionId=68f012a4742c37be9dc830dd |

## Problem

You are given a string `s` consisting of alphabetic characters (`'A'`-`'Z'`, `'a'`-`'z`). Build a binary tree that represents the frequency distribution of characters in `s` under the following conditions:

1. **Leaf Nodes**:
    - Each distinct character in `s` must appear **exactly once** as a leaf node.
    - A leaf node contains:
        - `ch`: the character itself.
        - `count`: the number of times that character appears in `s`.
2. **Internal Nodes**:
    - Every internal node must have:
        - `ch` set to `'#'`.
        - `count` equal to the sum of the `count` values of all leaves in its subtree.
3. **Tree Construction Rules**:
    - The tree must be built such that **less frequent** characters are combined earlier, and more frequent characters appear closer to the root.
    - If two characters have the same frequency, the one with the **smaller lexicographic** value is considered less frequent and must be combined earlier.
    - The **first internal node** is formed by combining the two characters with the lowest frequency, with the lower one placed on the left and the higher one on the right.
    - Every subsequent internal node is formed by combining:
        - The next character (based on frequency and tie-break rules) as the **left child**.
        - The previously constructed subtree as the **right child**.

You are provided with the following class definition:
```java
class TreeNode {
    char ch;
    int count;
    TreeNode left;
    TreeNode right;
}
```

Return this node as the root of the tree.

**Constraints:**

- 1 ≤ `s.length` ≤ 10⁴
- `s` consists only of uppercase and lowercase English letters.

**Example 1:**
> **Input:** s = "aabbbbbcDDD"
> **Output:** ["#, 11", "b, 5", "#, 6",  "D, 3", "#, 3", "c, 1", "a, 2"]
> **Explanation:** The string has four distinct characters with frequencies: {'a': 2, 'b': 5, 'c': 1, 'D': 3}. These are merged step by step, always combining the two nodes with the smallest counts, until one root remains with a count 11.
The tree can be visualized as follows:
<img src="https://res.cloudinary.com/algro/image/upload/v1762220114/production/post/68f0129c742c37be9dc830dc/f6rl3468zl7u4fizjbmw.png" alt="" height="200" width="200" />

**Example 2:**
> **Input:** s = "AABBC"
> **Output:** [ "#, 5", "B, 2", "#, 3", "C, 1", "A, 2"]

**Example 3:**
> **Input:** s = "AAAaaaBBBbbb"
> **Output:** ["#, 12", "b, 3", "#, 9", "a, 3", "#, 6", "A, 3", "B, 3"]

## 推荐算法

**按频次和字符排序，把新叶子逐个接到旧树上方**

题目规定了左右孩子的顺序。只在第一次合并两片叶子，之后每次都把旧树放在右侧，不能把它放回候选集合参与排序。这样越晚加入的字符就越靠近根，根的计数始终是已加入字符的总频次。

字符串长 n，有 d 种字符。时间 O(n + d log d)，树和频次表占 O(d) 空间，Java 复制字符数组后总空间 O(n + d)。

## 伪代码

```text
区分大小写统计每个字符的频次，每种字符建立一片叶子
将叶子按频次从小到大排好，同频按字符值升序
没有叶子返回空树，只有一片就直接返回它
用前两片叶子依次作为左、右孩子，建立字符为 # 的根，计数取两者之和
依次取出剩余叶子
    新建一个 # 节点，左边放新叶子，右边放旧根
    把两个孩子的计数相加作为新根的计数
返回最后的根
```

## Solution

```java
import java.util.*;

class TreeNode {
    public char ch;
    public int count;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(char ch, int count) {
        this.ch = ch;
        this.count = count;
        this.left = null;
        this.right = null;
    }

    @Override
    public String toString() {
        return ch + ", " + count;
    }
}

public class Solution {
    public TreeNode buildTree(String s) {
        // Count frequencies
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        // Sort by frequency ascending, then lex ascending
        List<TreeNode> nodes = new ArrayList<>();
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            nodes.add(new TreeNode(entry.getKey(), entry.getValue()));
        }

        nodes.sort((a, b) -> {
            if (a.count != b.count)
                return a.count - b.count;
            return a.ch - b.ch;
        });

        // Build tree from right to left (most rare merged first)
        int n = nodes.size();
        if (n == 0)
            return null;
        if (n == 1)
            return nodes.get(0);

        TreeNode root = new TreeNode('#', nodes.get(0).count + nodes.get(1).count);
        root.left = nodes.get(0);
        root.right = nodes.get(1);

        for (int i = 2; i < n; i++) {
            TreeNode parent = new TreeNode('#', nodes.get(i).count + root.count);
            parent.left = nodes.get(i);
            parent.right = root;
            root = parent;
        }

        return root;
    }

    /*
    * Helper function to serialize the tree for easier visualization.
    */
    public static String printTreeAsArray(TreeNode root) {
        if (root == null) {
            return "[]";
        }

        List<String> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            result.add("\"" + node.toString() + "\"");

            if (node.left != null) {
                queue.offer(node.left);
            }
            if (node.right != null) {
                queue.offer(node.right);
            }
        }

        return "[" + String.join(", ", result) + "]";
    }

    public static void main(String[] args) {
        System.out.println("--- Test Case 1 ---");
        String s1 = "aabbbbbcDDD";
        TreeNode res1 = (new Solution()).buildTree(s1);
        System.out.println(printTreeAsArray(res1));
        // Expected output (level-order): ["#, 11", "b, 5", "#, 6", "D, 3", "#, 3", "c, 1", "a, 2"]

        System.out.println("\n--- Test Case 2 ---");
        String s2 = "AABBC";
        TreeNode res2 = (new Solution()).buildTree(s2);
        System.out.println(printTreeAsArray(res2));
        // Expected output (level-order): ["#, 5", "B, 2", "#, 3", "C, 1", "A, 2"]

        System.out.println("\n--- Test Case 3 ---");
        String s3 = "AAAaaaBBBbbb";
        TreeNode res3 = (new Solution()).buildTree(s3);
        System.out.println(printTreeAsArray(res3));
        // Expected output (level-order): ["#, 12", "b, 3", "#, 9", "a, 3", "#, 6", "A, 3", "B, 3"]

        System.out.println("\n--- Test Case 4 ---");
        String s4 = "zzzzzz";
        TreeNode res4 = (new Solution()).buildTree(s4);
        System.out.println(printTreeAsArray(res4));
        // Expected output (level-order): ["z, 6"]

        System.out.println("\n--- Test Case 5 ---");
        String s5 = "abcdef";
        TreeNode res5 = (new Solution()).buildTree(s5);
        System.out.println(printTreeAsArray(res5));
        // Expected output (level-order): ["#, 6", "f, 1", "#, 5", "e, 1", "#, 4", "d, 1", "#, 3", "c, 1", "#, 2", "a, 1", "b, 1"]

        System.out.println("\n--- Test Case 6 ---");
        String s6 = "q";
        TreeNode res6 = (new Solution()).buildTree(s6);
        System.out.println(printTreeAsArray(res6));
        // Expected output (level-order): ["q, 1"]
    }
}
```
