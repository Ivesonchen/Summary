# Binary Tree Vertical Order Traversal

| Field | Value |
| --- | --- |
| Category | Tree |
| Source | <https://leetcode.com/problems/binary-tree-vertical-order-traversal/solution/> |

## Problem

Given a binary tree, return the vertical order traversal of its nodes' values. (ie, from top to bottom, column by column).

If two nodes are in the same row and column, the order should be from left to right. https://leetcode.com/problems/binary-tree-vertical-order-traversal/solution/

## 推荐算法

**按层从左到右访问，用列号把节点分组**

根列号为 0，向左减一，向右加一。层序遍历让上面的节点先进入各列，同一行同一列也会按从左到右的顺序进入，不能按值重排。列号每次只变 1，因此最左列到最右列之间没有空列。

哈希分组的平均时间为 O(n)。队列与列索引占 O(w + c) 辅助空间，分组列表作为输出占 O(n)，w 是最大层宽，c 是列数。

## 伪代码

```text
若根为空，返回空列表
把 (根, 0) 入队，最小列和最大列都设为 0，准备空的列号表
队列非空时：
    取出 (节点, 列号 c)，将节点值追加到第 c 列的列表
    用 c 更新最小列和最大列
    若有左孩子，先将 (左孩子, c − 1) 入队
    若有右孩子，再将 (右孩子, c + 1) 入队
从最小列到最大列逐列取出列表，依次加入结果并返回
```

## Solution

```java
import java.util.*;

class TreeNode {
	int val;
	TreeNode left, right;
	TreeNode(int val) { this.val = val; }
}

class Solution {
	private record Position(TreeNode node, int column) {}

	public List<List<Integer>> verticalOrder(TreeNode root) {
		List<List<Integer>> result = new ArrayList<>();
		if (root == null) return result;
		Map<Integer, List<Integer>> columns = new HashMap<>();
		Queue<Position> queue = new ArrayDeque<>();
		queue.add(new Position(root, 0));
		int min = 0, max = 0;
		while (!queue.isEmpty()) {
			Position pos = queue.remove();
			TreeNode node = pos.node();
			int c = pos.column();
			columns.computeIfAbsent(c, k -> new ArrayList<>()).add(node.val);
			min = Math.min(min, c);
			max = Math.max(max, c);
			if (node.left != null) queue.add(new Position(node.left, c - 1));
			if (node.right != null) queue.add(new Position(node.right, c + 1));
		}
		for (int c = min; c <= max; c++) result.add(columns.get(c));
		return result;
	}
}
```

## 原有笔记与解法

### 原始笔记

from left to right  Not need to sort it by value of the node

Approach 1: Breadth-First Search (BFS)

Time Complexity: O(NlogN) where NN is the number of nodes in the tree.

```text
  Space Complexity: O(N) where NN is the number of nodes in the tree.
```

### 原始代码（仅供对照）

```java
class Solution {
    public List<List<Integer>> verticalOrder(TreeNode root) {
      List<List<Integer>> output = new ArrayList();
      if (root == null) {
        return output;
      }
  
      Map<Integer, ArrayList> columnTable = new HashMap();
      Queue<Pair<TreeNode, Integer>> queue = new ArrayDeque();
      int column = 0;
      queue.offer(new Pair(root, column));
  
      while (!queue.isEmpty()) {
        Pair<TreeNode, Integer> p = queue.poll();
        root = p.getKey();
        column = p.getValue();
  
        if (root != null) {
          if (!columnTable.containsKey(column)) {
            columnTable.put(column, new ArrayList<Integer>());
          }
          columnTable.get(column).add(root.val);
  
          queue.offer(new Pair(root.left, column - 1));
          queue.offer(new Pair(root.right, column + 1));
        }
      }
  
      List<Integer> sortedKeys = new ArrayList<Integer>(columnTable.keySet());
      Collections.sort(sortedKeys);
      for(int k : sortedKeys) {
        output.add(columnTable.get(k));
      }
  
      return output;
    }
  }

  // Approach 2: BFS without Sorting
  /**
   * Time Complexity: O(N) where NN is the number of nodes in the tree.
   * Space Complexity: O(N) where NN is the number of nodes in the tree. 
   * The analysis follows the same logic as in the previous BFS approach.
   */
  class Solution {
    public List<List<Integer>> verticalOrder(TreeNode root) {
      List<List<Integer>> output = new ArrayList();
      if (root == null) {
        return output;
      }
  
      Map<Integer, ArrayList> columnTable = new HashMap();
      // Pair of node and its column offset
      Queue<Pair<TreeNode, Integer>> queue = new ArrayDeque();
      int column = 0;
      queue.offer(new Pair(root, column));
  
      int minColumn = 0, maxColumn = 0;
  
      while (!queue.isEmpty()) {
        Pair<TreeNode, Integer> p = queue.poll();
        root = p.getKey();
        column = p.getValue();
  
        if (root != null) {
          if (!columnTable.containsKey(column)) {
            columnTable.put(column, new ArrayList<Integer>());
          }
          columnTable.get(column).add(root.val);
          minColumn = Math.min(minColumn, column);
          maxColumn = Math.max(maxColumn, column);
  
          queue.offer(new Pair(root.left, column - 1));
          queue.offer(new Pair(root.right, column + 1));
        }
      }
  
      for(int i = minColumn; i < maxColumn + 1; ++i) {
        output.add(columnTable.get(i));
      }
  
      return output;
    }
  }

  //Approach 3: Depth-First Search (DFS)
  /**
   * Time Complexity: O(W⋅HlogH)) 
   * where W is the width of the binary tree (i.e. the number of columns in the result) and H is the height of the tree.
   * Space Complexity: O(N) where N is the number of nodes in the tree.
   */

  class Solution {
    Map<Integer, ArrayList<Pair<Integer, Integer>>> columnTable = new HashMap();
    int minColumn = 0, maxColumn = 0;
  
    private void DFS(TreeNode node, Integer row, Integer column) {
      if (node == null)
        return;
  
      if (!columnTable.containsKey(column)) {
        this.columnTable.put(column, new ArrayList<Pair<Integer, Integer>>());
      }
  
      this.columnTable.get(column).add(new Pair<Integer, Integer>(row, node.val));
      this.minColumn = Math.min(minColumn, column);
      this.maxColumn = Math.max(maxColumn, column);
      // preorder DFS traversal
      this.DFS(node.left, row + 1, column - 1);
      this.DFS(node.right, row + 1, column + 1);
    }
  
    public List<List<Integer>> verticalOrder(TreeNode root) {
      List<List<Integer>> output = new ArrayList();
      if (root == null) {
        return output;
      }
  
      this.DFS(root, 0, 0);
  
      // Retrieve the resuts, by ordering by column and sorting by row
      for (int i = minColumn; i < maxColumn + 1; ++i) {
  
        Collections.sort(columnTable.get(i), new Comparator<Pair<Integer, Integer>>() {
          @Override
          public int compare(Pair<Integer, Integer> p1, Pair<Integer, Integer> p2) {
            return p1.getKey() - p2.getKey();
          }
        });
  
        List<Integer> sortedColumn = new ArrayList();
        for (Pair<Integer, Integer> p : columnTable.get(i)) {
          sortedColumn.add(p.getValue());
        }
        output.add(sortedColumn);
      }
  
      return output;
    }
  }
```
