# Diameter of N-Ary Tree

| Field | Value |
| --- | --- |
| Category | Tree |

## Problem

Given a root of an N-ary tree, you need to compute the length of the diameter of the tree.

The diameter of an N-ary tree is the length of the longest path between any two nodes in the tree. This path may or may not pass through the root.

(Nary-Tree input serialization is represented in their level order traversal, each group of children is separated by the null value.)

## 推荐算法

**后序保留通往不同孩子的两条最长下行路径**

本题允许任意节点作为端点，长度按边数算。经过当前节点的路径最多进入两个不同的孩子。若只走一侧，另一侧长度取 0，表示端点就在当前节点。还要比较各个孩子内部的直径，因为最长路径未必经过根。

时间 O(n)，所有孩子列表合计只扫描 n − 1 条边。递归栈空间 O(h)，h 是树高，每层只保留常数个长度。

## 伪代码

```text
若根为空，返回 0
统计(节点)：
    最长、次长、子树直径都从 0 开始
    对每个孩子：
        (深度, 直径) ← 统计(孩子)
        用这个直径更新子树直径
        把深度加 1 算上到孩子的边，按长度更新最长和次长，允许并列
    返回 (最长, max(子树直径, 最长 + 次长))
取根传回的第二个数作为答案
```

## Solution

```java
import java.util.*;

class Node {
	int val;
	List<Node> children = new ArrayList<>();
	Node(int val) { this.val = val; }
}

class Solution {
	private record Stats(int depth, int diameter) {}

	public int diameter(Node node) {
		return node == null ? 0 : measure(node).diameter();
	}

	private Stats measure(Node node) {
		int first = 0, second = 0, best = 0;
		for (Node child : node.children) {
			Stats sub = measure(child);
			best = Math.max(best, sub.diameter());
			int length = 1 + sub.depth();
			if (length > first) {
				second = first;
				first = length;
			} else if (length > second) {
				second = length;
			}
		}
		return new Stats(first, Math.max(best, first + second));
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
     public int diameter (Node node) {
         int[] result = new int[1];
         helper(root, result);

         return result[0];
     }

     public void helper(Node root, int[] result) {
         if(root == null) return 0;

         PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

         for(Node node : root.children) {
             int temp = 0;

             temp = helper(node, result);
             pq.add(temp);
         }

         int first = !pq.isEmpty() ? pq.poll() : 0;
         int second = !pq.isEmpty() ? pq.poll() : 0;

         result[0] = Math.max(first + second + 1, result[0]);

         return Math.max(first, second);
     }
 }
```
