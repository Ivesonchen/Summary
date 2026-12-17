# Find Path with Minimal Bottleneck

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | HARD |
| Topics | GRAPH, BINARY_SEARCH |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/68a5e9833a368733bb10422d/practice?questionId=68a5e98e3a368733bb10422e |

## Problem

You are given an **undirected weighted graph** with `n` nodes labeled from `1` to `n`, and with multiple bidirectional edges. Each edge is represented as a triple `[u, v, w]`, indicating an edge between node `u` and node `v` with weight `w`.

Your goal is to travel from node `1` (the source) to node `n` (the destination), choosing a path that:

* Uses **at most** `k` edges.
* **Minimizes** the **bottleneck** of the path, where a path's bottleneck is the **maximum** edge weight along that path.

Return the **minimum** possible bottleneck for any path from `1` to `n` that uses at most `k` edges. If no such path exists, return `-1`.

**Constraints:**

* `$$2$$` ≤ `n` ≤ `$$10^5$$`
* `$$1$$` ≤ `k` ≤ `n - 1`
* Each edge is a triple `[u, v, w]`, where `$$1$$` ≤ `u`, `v` ≤ `n`, `u` ≠ `v`, and `$$1$$` ≤ `w` ≤ `$$10^9$$`.

**Example 1:**

> **Input:** n = 4, k = 3, edges = \[\[1, 2, 4], \[1, 3, 2], \[2, 4, 5], \[2, 3, 6]]
> **Output:** 5
> **Explanation:**
> The shortest path from node 1 to node 4 using at most 3 edges has the minimum possible bottleneck value of 5. One possible path is 1 → 2 → 4 with edge weights \[4, 5]; the maximum edge weight is 5.
><img src="https://res.cloudinary.com/algro/image/upload/v1755704762/production/post/68a5e9833a368733bb10422d/f7vyuhoutglrbdcml2hh.png" alt="" height="250" width="300" />

**Example 2:**

> **Input:** n = 3, k = 2, edges = \[\[1, 2, 3], \[2, 3, 1]]
> **Output:** 3

**Example 3:**

> **Input:** n = 4, k = 3, edges = \[ [1, 2, 10], \[1, 3, 5], \[2, 4, 3], \[3, 4, 8]]
> **Output:** 8

## 推荐算法

**二分最大允许边权，用广度优先搜索检查步数上限**

设定一个边权上限后，只看不超过它的边，就把问题变成最少走几步。广度优先搜索首次到达节点时步数最少，再走更长的路只会浪费步数。放宽上限不会破坏原有路径，因此能二分找最小可行值。

有 n 个节点、m 条无向边，最大边权为 W，无边时取 0。建图和二分检查共需 O((n + m) log(W + 2)) 时间，空间 O(n + m)。

## 伪代码

```text
每条边向两个方向都加入邻接表，同时记录最大边权 W
在 1 到 W 之间二分允许的最大边权，答案先记为 -1
    每次试探都从节点 1、步数 0 开始，入队时标记已访问
    取出节点，若是 n 就判为可行，若已走 k 步则不再扩展
    否则只沿边权不超过当前上限的边，把新节点连同步数加一后入队
    若可行，记下当前上限并继续试更小值，否则提高下界
返回记下的最小上限，始终不可达时返回 -1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findMinBottleneckPath(int n, int k, int[][] edges) {
        // Build adjacency list
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        int maxWeight = 0;
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            graph.get(u).add(new int[] {v, w});
            graph.get(v).add(new int[] {u, w});
            maxWeight = Math.max(maxWeight, w);
        }

        // Binary search on the maximum weight
        int left = 1, right = maxWeight;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canReachWithMaxWeight(graph, n, k, mid)) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return result;
    }

    private boolean canReachWithMaxWeight(List<List<int[]>> graph, int n, int k, int maxWeight) {
        // BFS to check if we can reach from 1 to n using at most k edges with max weight <= maxWeight
        Queue<int[]> queue = new LinkedList<>();
        boolean[] visited = new boolean[n + 1];

        queue.offer(new int[] {1, 0}); // {node, steps}
        visited[1] = true;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int node = curr[0];
            int steps = curr[1];

            if (node == n) {
                return true;
            }

            if (steps >= k) {
                continue;
            }

            for (int[] neighbor : graph.get(node)) {
                int nextNode = neighbor[0];
                int weight = neighbor[1];

                if (!visited[nextNode] && weight <= maxWeight) {
                    visited[nextNode] = true;
                    queue.offer(new int[] {nextNode, steps + 1});
                }
            }
        }

        return false;
    }
}
```

## Signature

```java
public int findMinBottleneckPath(int n, int k, int[][] edges)
```

## Test cases

**Case 1**

```
Input:    n = 4
Input:    k = 3
Input:    edges = [[1, 2, 4], [1, 3, 2], [2, 4, 5], [2, 3, 6]]
Expected: 5
```

**Case 2**

```
Input:    n = 3
Input:    k = 2
Input:    edges = [[1, 2, 3], [2, 3, 1]]
Expected: 3
```

**Case 3**

```
Input:    n = 4
Input:    k = 3
Input:    edges = [[1, 2, 10], [1, 3, 5], [2, 4, 3], [3, 4, 8]]
Expected: 8
```

**Case 4**

```
Input:    n = 6
Input:    k = 4
Input:    edges = [[1, 2, 7], [1, 3, 2], [2, 4, 1], [3, 4, 9], [2, 5, 3], [4, 6, 4], [5, 6, 2]]
Expected: 7
```

**Case 5**

```
Input:    n = 6
Input:    k = 5
Input:    edges = [[1, 2, 15], [1, 3, 8], [2, 4, 12], [3, 4, 6], [2, 5, 4], [4, 5, 20], [3, 6, 11], [5, 6, 9]]
Expected: 11
```

**Case 6**

```
Input:    n = 2
Input:    k = 1
Input:    edges = [[1, 2, 5]]
Expected: 5
```

**Case 7**

```
Input:    n = 4
Input:    k = 1
Input:    edges = [[1, 2, 3], [3, 4, 2]]
Expected: -1
```

**Case 8**

```
Input:    n = 4
Input:    k = 3
Input:    edges = [[1, 2, 1], [2, 3, 2], [3, 4, 3]]
Expected: 3
```
