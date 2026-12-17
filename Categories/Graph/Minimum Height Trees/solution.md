# Minimum Height Trees

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 2 - Medium |
| Source | <https://github.com/grandyang/leetcode/issues/310> |

## Problem

For a undirected graph with tree characteristics, we can choose any node as the root. The result graph is then a rooted tree. Among all possible rooted trees, those with minimum height are called minimum height trees (MHTs). Given such a graph, write a function to find all the MHTs and return a list of their root labels.

Format The graph contains n nodes which are labeled from 0 to n - 1. You will be given the number n and a list of undirected edges (each edge is a pair of labels).

You can assume that no duplicate edges will appear in edges.

```text
Since all edges are undirected, [0, 1] is the same as [1, 0] and thus will not appear together in edges.
```

Example 1:

```text
Given n = 4, edges = [[1, 0], [1, 2], [1, 3]]

        0
        |
        1
       / \
      2   3
return [1]
```

Example 2:

```text
Given n = 6, edges = [[0, 3], [1, 3], [2, 3], [4, 3], [5, 4]]

     0  1  2
      \ | /
        3
        |
        4
        |
        5
return [3, 4]
```

**Note**

- (1) According to the definition of tree on Wikipedia: “a tree is an undirected graph in which any two vertices are connected by exactly one path.
- In other words, any connected graph without simple cycles is a tree.”

- (2) The height of a rooted tree is the number of edges on the longest downward path between the root and a leaf.

- https://github.com/grandyang/leetcode/issues/310

## 推荐算法

**每轮同时删去一层叶子，留下树的中心**

树有三个或更多节点时，叶子作为根比它的邻居更高。删去所有叶子后，每个剩余节点到最远节点的距离都减少 1，所以最优根不变。必须一起删完同一层，最后剩下的一个或两个节点就是所有最优根。

树有 n 个节点、n−1 条边。每个节点至多入队一次，时间 O(n)，邻接表、度数和队列占 O(n) 额外空间。

## 伪代码

```text
若 n 为 0，返回空列表；若 n 为 1，返回 [0]
建无向邻接表并统计度数，所有度数为 1 的叶子入队
剩余节点数 ← n
当剩余节点数大于 2：
    记录本层叶子数，从剩余节点数中扣除
    只移除本层的叶子，每移除一片就把它的度数置 0
        对每个还在树中的邻居，度数减 1，降到 1 时放入下一层
返回队列里剩下的节点
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n == 0) return new ArrayList<>();
        if (n == 1) return List.of(0);
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        int[] degree = new int[n];
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
            degree[u]++;
            degree[v]++;
        }
        Queue<Integer> leaves = new ArrayDeque<>();
        for (int u = 0; u < n; u++) {
            if (degree[u] == 1) leaves.add(u);
        }
        int remaining = n;
        while (remaining > 2) {
            int layer = leaves.size();
            remaining -= layer;
            for (int i = 0; i < layer; i++) {
                int leaf = leaves.remove();
                degree[leaf] = 0;
                for (int v : graph.get(leaf)) {
                    if (degree[v] > 0 && --degree[v] == 1) leaves.add(v);
                }
            }
        }
        return new ArrayList<>(leaves);
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
      // Write your solution here
      List<Integer> leaves = new ArrayList<>();
      if(n == 0) return leaves;
      else if(n == 1) {
        leaves.add(0);
        return leaves;
      }
  
      List<List<Integer>> adj = new ArrayList<>(n);
      for(int i = 0; i < n; i++){
        adj.add(new ArrayList<Integer>());
      }
      for(int[] edge : edges){
        adj.get(edge[0]).add(edge[1]);
        adj.get(edge[1]).add(edge[0]);
      }
  
      for(int i = 0; i < n; i++){
        if(adj.get(i).size() == 1) leaves.add(i);
      }
  
      while(n > 2){
        n -= leaves.size();
        List<Integer> newLeaves = new ArrayList<>();
        for(Integer leaf : leaves){
          for(Integer toRemove : adj.get(leaf)){
            adj.get(toRemove).remove(leaf);
            if(adj.get(toRemove).size() == 1) {
              newLeaves.add(toRemove);
            }
          }
        }
        leaves = newLeaves;
      }
  
      return leaves;
    }
  }
```
