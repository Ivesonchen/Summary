# Minimum Root Edges Reversal

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69f1384b96981f58ae1f7686/practice?questionId=69f1384f96981f58ae1f7687 |

## Problem

You are given a directed tree with `n` nodes labeled from `1` to `n`. The tree contains `n - 1` directed edges, where the `$$i^{\text{th}}$$` edge points from `from[i]` to `to[i]`.

You may choose any node as the **root**. After choosing the root, you may reverse some edges so that every edge points **away from the root**.

Return the minimum number of edge reversals needed over all possible choices of the root.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 1 ≤ `from[i]`, `to[i]` ≤ `n`
- There is at most one edge between any two nodes

**Example 1:**
> **Input:** n = 4, from = [1, 2, 3], to = [4, 4, 4]
> **Output:** 2
> **Explanation:** Choosing node 2 as the root keeps edge 2 → 4 intact but requires reversing 1 → 4 and 3 → 4, yielding 2 reversals. No root choice achieves fewer than 2 reversals.
> <img src="https://assets.hack2hire.com/post/69f1384b96981f58ae1f7686/e69a42e0-404b-4b52-b5de-dc5bd8ae4731_20260505.png" alt="" height="300" width="450" />

**Example 2:**
> **Input:** n = 1, from = [], to = []
> **Output:** 0

**Example 3:**
> **Input:** n = 6, from = [1, 3, 4, 3, 6], to = [2, 1, 3, 5, 5]
> **Output:** 1

## 推荐算法

**先算固定根的反转数，再沿父子边换根**

从节点 1 出发，每条与遍历方向相反的边都必须翻转。把根从父节点移到某个孩子时，只有这两个节点之间的边改变所需方向。原来顺向的边使代价加一，原来逆向的边使代价减一。

树有 n 个节点。建图、遍历和换根总时间 O(n)，邻接表、显式栈和状态数组共占空间 O(n)。

## 伪代码

```text
对原边 u 指向 v，记录从 u 到 v 的代价为 0，反向为 1
以 1 为临时根，用栈遍历所有节点，保存父先于子的访问顺序
    首次发现孩子时，记录父节点和这条父子边的代价
把所有父子边代价相加，得到以 1 为根的反转数
按保存的顺序遍历每个父节点及其孩子
    父边代价为 0 时，孩子作根的答案是父答案加一，否则减一
取所有根对应的反转数中的最小值返回
```

## Solution

```java
import java.util.*;

class Solution {
    public int minimumReversal(int n, int[] from, int[] to) {
        List<int[]>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < from.length; i++) {
            int u = from[i];
            int v = to[i];
            adj[u].add(new int[]{v, 0}); // original u→v: no reversal if u is parent
            adj[v].add(new int[]{u, 1}); // original u→v: reversal needed if v is parent
        }

        int[] dp = new int[n + 1];
        int[] parentNode = new int[n + 1];
        int[] parentCost = new int[n + 1];
        boolean[] visited = new boolean[n + 1];
        List<Integer> order = new ArrayList<>();

        Arrays.fill(parentNode, -1);
        visited[1] = true;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);

        // Iterative DFS to record tree structure
        while (!stack.isEmpty()) {
            int node = stack.pop();
            order.add(node);
            for (int[] entry : adj[node]) {
                int neighbor = entry[0];
                int cost = entry[1];
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parentNode[neighbor] = node;
                    parentCost[neighbor] = cost;
                    stack.push(neighbor);
                }
            }
        }

        for (int i = 2; i <= n; i++) {
            dp[1] += parentCost[i];
        }

        // Rerooting
        for (int node : order) {
            for (int[] entry : adj[node]) {
                int neighbor = entry[0];
                int cost = entry[1];
                if (parentNode[neighbor] == node) {
                    dp[neighbor] = dp[node] + (cost == 0 ? 1 : -1);
                }
            }
        }

        int minReversals = Integer.MAX_VALUE;
        for (int i = 1; i <= n; i++) {
            minReversals = Math.min(minReversals, dp[i]);
        }

        return minReversals;
    }

}
```

## Signature

```java
public int minimumReversal(int gNodes, int[] gFrom, int[] gTo)
```

## Test cases

**Case 1**

```
Input:    gNodes = 4
Input:    gFrom = [1, 2, 3]
Input:    gTo = [4, 4, 4]
Expected: 2
```

**Case 2**

```
Input:    gNodes = 1
Input:    gFrom = []
Input:    gTo = []
Expected: 0
```

**Case 3**

```
Input:    gNodes = 6
Input:    gFrom = [1, 3, 4, 3, 6]
Input:    gTo = [2, 1, 3, 5, 5]
Expected: 1
```

**Case 4**

```
Input:    gNodes = 4
Input:    gFrom = [4, 3, 2]
Input:    gTo = [3, 2, 1]
Expected: 0
```

**Case 5**

```
Input:    gNodes = 4
Input:    gFrom = [2, 3, 4]
Input:    gTo = [1, 1, 1]
Expected: 2
```

**Case 6**

```
Input:    gNodes = 4
Input:    gFrom = [1, 3, 4]
Input:    gTo = [2, 2, 3]
Expected: 1
```

**Case 7**

```
Input:    gNodes = 2
Input:    gFrom = [2]
Input:    gTo = [1]
Expected: 0
```
