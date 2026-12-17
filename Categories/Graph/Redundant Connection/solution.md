# Redundant Connection

| Field | Value |
| --- | --- |
| Category | Graph |

## Problem

Redundant Connection (Union-Find)

A tree is a connected undirected graph with no cycles. You are given a graph that started as a tree with n nodes labelled 1..n, with one additional edge added. Return the edge that can be removed so the result is still a tree. If there are multiple answers, return the one that occurs last in the input.

```text
Example: edges = [[1,2],[1,3],[2,3]] -> [2,3]
```

## 推荐算法

**按输入顺序用并查集找闭合唯一环的边**

一棵树多加一条边，只会出现一个环。按原顺序处理时，环上最后出现的那条边到来之前，其余环边已经把它的两个端点连通了。这正是第一次发现两端同根的时刻，所以可以直接返回当前边，不必再枚举删边方案。

n 个节点和 n 条边，按大小合并并压缩路径，摊还时间 O(n·α(n))，α 为反阿克曼函数，额外空间 O(n)。

## 伪代码

```text
按编号 1 到 n 初始化并查集，每个集合起初只有自己
依输入顺序查看每条边 (u,v)：
    分别查找 u、v 的根，沿途压缩父指针
    若两根相同，返回原顺序的 [u,v]
    否则让较小集合的根指向较大集合的根，更新大小
若没有发现环，返回空数组
```

## Solution

```java
class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1], size = new int[n + 1];
        for (int v = 1; v <= n; v++) {
            parent[v] = v;
            size[v] = 1;
        }
        for (int[] edge : edges) {
            int a = find(parent, edge[0]), b = find(parent, edge[1]);
            if (a == b) return edge;
            if (size[a] < size[b]) {
                parent[a] = b;
                size[b] += size[a];
            } else {
                parent[b] = a;
                size[a] += size[b];
            }
        }
        return new int[0];
    }

    private int find(int[] parent, int v) {
        if (parent[v] != v) parent[v] = find(parent, parent[v]);
        return parent[v];
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：并查集。按顺序处理每条边，把两个端点合并。 如果某条边的两个端点已经在同一个集合里，说明加上它就形成了环 —— 这条边就是多余的。因为是按输入顺序处理的，第一个触发环的边天然就是 "最后出现的那个答案"。 用路径压缩 + 按秩合并，让每次操作接近 O(1)。

Time  O(n * α(n)) ~ O(n) Space O(n)

### 原始代码（仅供对照）

```java
public class Solution {
    private int[] parent;
    private int[] rank;

    public int[] findRedundantConnection(int[][] edges) {
        int nodeCount = edges.length;
        parent = new int[nodeCount + 1];
        rank = new int[nodeCount + 1];
        for (int node = 1; node <= nodeCount; node++) {
            parent[node] = node;
        }

        for (int[] edge : edges) {
            int rootA = find(edge[0]);
            int rootB = find(edge[1]);

            if (rootA == rootB) {
                return edge; // both ends already connected -> this edge closes a cycle
            }

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }

        return new int[0];
    }

    private int find(int node) {
        while (parent[node] != node) {
            parent[node] = parent[parent[node]]; // path compression
            node = parent[node];
        }
        return node;
    }
}
```
