# Number of Connected Components in an Undirected Graph

| Field | Value |
| --- | --- |
| Category | Graph |
| Group | 1 - Basic |

## Problem

Given n nodes labeled from 0 to n - 1 and a list of undirected edges (each edge is a pair of nodes), write a function to find the number of connected components in an undirected graph.

Example 1:

```text
     0          3
     |          |
     1 --- 2    4
Given n = 5 and edges = [[0, 1], [1, 2], [3, 4]], return 2.
```

Example 2:

```text
     0           4
     |           |
     1 --- 2 --- 3
Given n = 5 and edges = [[0, 1], [1, 2], [2, 3], [3, 4]], return 1.
```

**Note**

- You can assume that no duplicate edges will appear in edges.

```text
Since all edges are undirected, [0, 1] is the same as [1, 0] and thus will not appear together in edges.
```

## 推荐算法

**用并查集合并端点，只在合并成功时减少分量数**

起初 0 到 n−1 各自构成一个分量，孤立点也算在内。每条无向边若连接两个不同的根，就把两个分量合成一个。若根相同，端点原本就连通，不能重复扣减。只需顺序读边，不必建立邻接表。

设有 E 条边。按大小合并并压缩路径，摊还总时间 O(n+E·α(n))，其中 α 是反阿克曼函数。父节点表和大小表占 O(n) 额外空间。

## 伪代码

```text
让每个节点自成大小为 1 的集合，分量数 ← n
顺序读取每条无向边 (u,v)：
    沿父指针找两端的根，查找时压缩路径
    若根相同，直接看下一条边
    把较小的集合接到较大的根上，累加大小
    分量数减 1
返回最终的分量数
```

## Solution

```java
class Solution {
    public int countComponents(int n, int[][] edges) {
        int[] parent = new int[n], size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        int count = n;
        for (int[] edge : edges) {
            int a = root(parent, edge[0]), b = root(parent, edge[1]);
            if (a == b) continue;
            if (size[a] < size[b]) {
                int temp = a;
                a = b;
                b = temp;
            }
            parent[b] = a;
            size[a] += size[b];
            count--;
        }
        return count;
    }

    private int root(int[] parent, int v) {
        while (v != parent[v]) {
            parent[v] = parent[parent[v]];
            v = parent[v];
        }
        return v;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
思路类似于number of islands  先生成一张邻接链表  Adjacency List   然后进行DFS 或者 BFS 进行 查找
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int countComponents(int n, int[][] edges) {
      // Write your solution here
      List<List<Integer>> adList = new ArrayList<>();
      for(int i = 0; i < n; i++){
        adList.add(new ArrayList<>());
      }
  
      for(int[] item : edges){
        adList.get(item[0]).add(item[1]);
        adList.get(item[1]).add(item[0]);
      }
      // building graph
  
      boolean[] visited = new boolean[n];
      int res = 0;
  
      for(int i = 0; i < n; i++){
        if(!visited[i]){
          dfs(adList, visited, i);
          res++;
        }
      }
      return res;
    }
  
    public void dfs(List<List<Integer>> adList, boolean[] visited, int i){
      if(visited[i]) return;
  
      visited[i] = true;
  
      for(int j = 0; j < adList.get(i).size(); j++){
        dfs(adList, visited, adList.get(i).get(j));
      }
    }
  }
```
