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

## Solution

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
