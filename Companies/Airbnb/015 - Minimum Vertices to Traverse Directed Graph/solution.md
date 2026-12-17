# Minimum Vertices to Traverse Directed Graph

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | GRAPH, DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68c4483f70268e95f5f43d5d/practice?questionId=68c4484970268e95f5f43d5e |

## Problem

*(This question is a variation of the LeetCode question [1557. Minimum Number of Vertices to Reach All Nodes](https://leetcode.com/problems/minimum-number-of-vertices-to-reach-all-nodes/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a directed network of `n` servers, numbered from `0` to `n - 1`. The connections between servers are represented as a list of directed  `edges`, where each `edges[i] = [u, v]` denotes a directed connection from server `u` to server `v`, allowing a signal to pass between them.

Your task is to find the **minimum** number of servers that must be activated at the beginning so that every server in the network will eventually receive a signal, either by being activated directly or by receiving the signal via a sequence of directed connections.

The network may contain cycles or disconnected components. Return the **minimum** number of initial servers needed to activate so that all servers become reachable.

**Constraints:**
* 1 ≤ `n` ≤ `$$10^5$$`
* 0 ≤ `edges.length` ≤ `$$10^5$$`

**Example 1:**
> **Input:** n = 5, edges = [[0, 1], [1, 2], [2, 0], [3, 4]]
> **Output:** 2
> **Explanation:**
> <img src="https://res.cloudinary.com/algro/image/upload/v1757696685/production/post/68c4483f70268e95f5f43d5d/h6n6f50jdhjlejhv618n.png" alt="" height="240" width="400" />
> Nodes 0, 1, and 2 form a cycle, so one starting node in this group covers all three. Nodes 3 and 4 are in a separate chain, so one node 3 is required there as well. A total of 2 starting nodes is the minimum.

**Example 2:**
> **Input:** n = 6, edges = [[0, 1], [1, 0], [2, 1], [2, 5], [5, 4], [1, 3]]
> **Output:** 1

**Example 3:**
> **Input:** n = 6, edges = [[0, 1], [1, 0], [2, 1], [1, 3], [5, 4]]
> **Output:** 2

## 推荐算法

**先缩成强连通分量，再数没有入边的分量**

在同一个强连通分量中，从任意一点都能到达其余点。缩点后得到无环图，其中每个没有外来入边的分量都必须自己选一个起点。从这些分量出发又足以覆盖其余全部分量。

设顶点数 V、边数 E。建图和两轮遍历时间 O(V + E)，正反图、分量编号和遍历栈共占 O(V + E) 空间。

## 伪代码

```text
对每条边同时建立正向图和反向图
在正向图上用显式栈深搜未访问的顶点，记住每个顶点下一条要检查的边
    所有出边都检查完才退出该顶点，把它压入完成序列
按完成时间从晚到早在反向图上搜索，每次从未分组的点开始，把此次到达的未分组顶点编为同组
重新扫描原图的边，只有跨组边才增加目标组的入度
返回入度为 0 的组数
```

## Solution

```java
import java.util.*;

class Solution {
    public int minStartPoints(int n, int[][] edges) {
        List<List<Integer>> forward = new ArrayList<>(), reverse = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            forward.add(new ArrayList<>());
            reverse.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            forward.get(edge[0]).add(edge[1]);
            reverse.get(edge[1]).add(edge[0]);
        }
        boolean[] seen = new boolean[n];
        int[] next = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(), finished = new ArrayDeque<>();
        for (int start = 0; start < n; start++) {
            if (seen[start]) continue;
            seen[start] = true;
            stack.push(start);
            while (!stack.isEmpty()) {
                int u = stack.peek();
                if (next[u] == forward.get(u).size()) {
                    finished.push(stack.pop());
                    continue;
                }
                int v = forward.get(u).get(next[u]++);
                if (!seen[v]) {
                    seen[v] = true;
                    stack.push(v);
                }
            }
        }

        int[] group = new int[n];
        Arrays.fill(group, -1);
        int groups = 0;
        while (!finished.isEmpty()) {
            int start = finished.pop();
            if (group[start] != -1) continue;
            group[start] = groups;
            stack.push(start);
            while (!stack.isEmpty()) {
                int u = stack.pop();
                for (int v : reverse.get(u)) {
                    if (group[v] != -1) continue;
                    group[v] = groups;
                    stack.push(v);
                }
            }
            groups++;
        }
        int[] indegree = new int[groups];
        for (int[] edge : edges) {
            int a = group[edge[0]], b = group[edge[1]];
            if (a != b) indegree[b]++;
        }
        int answer = 0;
        for (int d : indegree) if (d == 0) answer++;
        return answer;
    }
}
```

## Signature

```java
public int minStartPoints(int n, int[][] edges)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    edges = [[0, 1], [1, 2], [2, 0], [3, 4]]
Expected: 2
```

**Case 2**

```
Input:    n = 6
Input:    edges = [[0, 1], [1, 0], [2, 1], [2, 5], [5, 4], [1, 3]]
Expected: 1
```

**Case 3**

```
Input:    n = 6
Input:    edges = [[0, 1], [1, 0], [2, 1], [1, 3], [5, 4]]
Expected: 2
```

**Case 4**

```
Input:    n = 4
Input:    edges = []
Expected: 4
```

**Case 5**

```
Input:    n = 3
Input:    edges = [[0, 1], [1, 0], [0, 2], [2, 0], [1, 2], [2, 1]]
Expected: 1
```

**Case 6**

```
Input:    n = 8
Input:    edges = [[0, 1], [1, 2], [2, 0], [3, 4], [4, 5], [5, 3], [6, 7], [7, 6]]
Expected: 3
```

**Case 7**

```
Input:    n = 5
Input:    edges = [[0, 1], [1, 2], [2, 3], [3, 4]]
Expected: 1
```

**Case 8**

```
Input:    n = 7
Input:    edges = [[0, 1], [1, 2], [3, 4], [4, 5], [5, 3], [6, 0], [6, 3]]
Expected: 1
```
