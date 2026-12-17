# Number of Province

| Field | Value |
| --- | --- |
| Category | DFS Backtracking |

## Problem

There are n cities. Some of them are connected, while some are not. If city a is connected directly with city b, and city b is connected directly with city c, then city a is connected indirectly with city c.

A province is a group of directly or indirectly connected cities and no other cities outside of the group.

```text
You are given an n x n matrix isConnected where isConnected[i][j] = 1 if the ith city and the jth city are directly connected,
and isConnected[i][j] = 0 otherwise.
```

Return the total number of provinces.

```text
Input: isConnected = [[1,1,0],[1,1,0],[0,0,1]]
```

Output: 2

```text
Input: isConnected = [[1,0,0],[0,1,0],[0,0,1]]
```

Output: 3

## 推荐算法

**直接沿邻接矩阵做深度优先搜索，统计启动次数**

一行代表一座城市，列下标就是可能的邻居。沿着值为 1 的位置继续搜索，可以把间接相连的城市也归入同一个省。城市一旦入栈就有了归属，不用撤销标记，对角线上的 1 也不会让它重复入栈。孤立城市单独算一个省。

每座城市只展开一次，每次扫描 n 列。时间 O(n²)，访问表和显式栈占 O(n) 额外空间。

## 伪代码

```text
令所有城市都未访问，省份数 ← 0
逐个检查城市 i：
    若 i 已有归属，跳过
    省份数加 1，标记 i 并压栈
    当栈不空：
        弹出城市 u，逐列查看矩阵第 u 行
            如果 M[u][v] 为 1 且 v 未访问，标记 v 并压栈
返回省份数
```

## Solution

```java
import java.util.*;

class Solution {
    public int findCircleNum(int[][] M) {
        int n = M.length;
        boolean[] seen = new boolean[n];
        Deque<Integer> stack = new ArrayDeque<>();
        int provinces = 0;
        for (int i = 0; i < n; i++) {
            if (seen[i]) continue;
            provinces++;
            seen[i] = true;
            stack.push(i);
            while (!stack.isEmpty()) {
                int u = stack.pop();
                for (int v = 0; v < n; v++) {
                    if (M[u][v] == 1 && !seen[v]) {
                        seen[v] = true;
                        stack.push(v);
                    }
                }
            }
        }
        return provinces;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
  public int findCircleNum(int[][] M) {
      boolean[] visited = new boolean[M.length]; //visited[i] means if ith person is visited in this algorithm
      int count = 0;
      for(int i = 0; i < M.length; i++) {
          if(!visited[i]) {
              dfs(M, visited, i);
              count++;
          }
      }
      return count;
  }
  private void dfs(int[][] M, boolean[] visited, int person) {
      for(int other = 0; other < M.length; other++) {
        if(person == other) continue;
        if(M[person][other] == 1 && !visited[other]) {
            //We found an unvisited person in the current friend cycle 
            visited[other] = true;
            dfs(M, visited, other); //Start DFS on this new found person
        }
      }
  }
}

public class Solution {
  class UnionFind {
      private int count = 0;
      private int[] parent, rank;
      
      public UnionFind(int n) {
          count = n;
          parent = new int[n];
          rank = new int[n];
          for (int i = 0; i < n; i++) {
              parent[i] = i;
          }
      }
      
      public int find(int p) {
        while (p != parent[p]) {
              parent[p] = parent[parent[p]];    // path compression by halving
              p = parent[p];
          }
          return p;
      }
      
      public void union(int p, int q) {
          int rootP = find(p);
          int rootQ = find(q);
          if (rootP == rootQ) return;
          if (rank[rootQ] > rank[rootP]) {
              parent[rootP] = rootQ;
          }
          else {
              parent[rootQ] = rootP;
              if (rank[rootP] == rank[rootQ]) {
                  rank[rootP]++;
              }
          }
          count--;
      }
      
      public int count() {
          return count;
      }
  }
  
  public int findCircleNum(int[][] M) {
      int n = M.length;
      UnionFind uf = new UnionFind(n);
      for (int i = 0; i < n - 1; i++) {
          for (int j = i + 1; j < n; j++) {
              if (M[i][j] == 1) uf.union(i, j);
          }
      }
      return uf.count();
  }
}
```
