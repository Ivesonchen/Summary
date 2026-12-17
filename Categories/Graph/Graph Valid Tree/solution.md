# Graph Valid Tree

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 2 - Medium |
| Source | <https://github.com/grandyang/leetcode/issues/261> |

## Problem

Given n nodes labeled from 0 to n - 1 and a list of undirected edges (each edge is a pair of nodes), write a function to check whether these edges make up a valid tree.

For example:

```text
Given n = 5 and edges = [[0, 1], [0, 2], [0, 3], [1, 4]], return true.

Given n = 5 and edges = [[0, 1], [1, 2], [2, 3], [1, 3], [1, 4]], return false.
```

Note: you can assume that no duplicate edges will appear in edges.

```text
Since all edges are undirected, [0, 1] is the same as [1, 0]and thus will not appear together in edges.
```

https://github.com/grandyang/leetcode/issues/261

## 推荐算法

**先检查边数，再用一次 BFS 验证所有节点连通**

n 个节点的树恰有 n−1 条边，但只数边会把带环又有孤立点的图误判成树。再确认从 0 能走到所有节点即可。因为连通图至少需要 n−1 条边，此时若还有环，删掉环上一条边仍连通，就和这个下界矛盾。

边数不符时，时间和额外空间均为 O(1)。否则只有 n−1 条边，建图和搜索的时间、额外空间均为 O(n)。

## 伪代码

```text
若 n ≤ 0 或边数不等于 n−1，返回假
将每条无向边的两个方向都加入邻接表
标记节点 0 并入队，已到达数 ← 1
当队列不空：
    取出节点 u，遍历它的邻居 v
        若 v 尚未到达，立即标记并入队，已到达数加 1
返回 已到达数是否等于 n
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (n <= 0 || edges.length != n - 1) return false;
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] seen = new boolean[n];
        seen[0] = true;
        queue.add(0);
        int reached = 1;
        while (!queue.isEmpty()) {
            int u = queue.remove();
            for (int v : graph.get(u)) {
                if (seen[v]) continue;
                seen[v] = true;
                queue.add(v);
                reached++;
            }
        }
        return reached == n;
    }
}
```

## 原有笔记与解法

### 原始笔记

Make sure it's a tree not a graph

1. This graph contains all the node (Fully connected graph)
2. No circle in this graph

DFS

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean validTree(int n, int[][] edges) {
      // Write your solution here
      List<List<Integer>> graph = new ArrayList<>();
      for(int i = 0; i < n; i++){
        graph.add(new ArrayList<Integer>());
      }
  
      for(int[] edge : edges){
        graph.get(edge[0]).add(edge[1]);
        graph.get(edge[1]).add(edge[0]);
      }
  
      boolean[] visited = new boolean[n];
  
      if(dfs(graph, visited, 0, -1) == false) return false;
  
      for(boolean item : visited){
        if(!item) return false;
      }
      
      return true;
    }
  
    public boolean dfs(List<List<Integer>> graph, boolean[] visited, int cur, int pre){
      if(visited[cur]) return false;
      visited[cur] = true;
  
      for(Integer item : graph.get(cur)){
        if(item == pre) continue;
        if(dfs(graph, visited, item, cur) == false) return false;
      }
      return true;
    }
  }
```
