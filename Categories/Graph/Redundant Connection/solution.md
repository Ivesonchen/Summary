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

思路：并查集。按顺序处理每条边，把两个端点合并。 如果某条边的两个端点已经在同一个集合里，说明加上它就形成了环 —— 这条边就是多余的。因为是按输入顺序处理的，第一个触发环的边天然就是 "最后出现的那个答案"。 用路径压缩 + 按秩合并，让每次操作接近 O(1)。

Time  O(n * α(n)) ~ O(n) Space O(n)

## Solution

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
