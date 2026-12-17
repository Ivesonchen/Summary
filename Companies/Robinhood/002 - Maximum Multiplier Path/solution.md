# Maximum Multiplier Path

| Field | Value |
| --- | --- |
| Company | Robinhood |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH, GRAPH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/robinhood/coding-questions/67e4438350b60b77022f381b/practice?questionId=67e4468750b60b77022f381c |

## Problem

*(This question is a variation of the LeetCode question [1514. Path with Maximum Probability](https://leetcode.com/problems/path-with-maximum-probability/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a directed graph with `n` nodes labeled from `0` to `n−1`, where each edge represents an influence relationship between stocks and carries a multiplier value. Your task is to determine the maximum product of multipliers along any *simple path* (i.e., visiting each node **at most once**) from a given start node to a given end node.

The graph is provided as a list of edges, where each edge is represented as `[u, v, w]`, indicating a directed edge from node `u` to node `v` with a multiplier value `w`.

Return the **maximum** product possible from the start node to the end node. If no such simple path exists from the start node to the end node, return `-1`.

**Constraints:**
- Each multiplier `w` is an integer in the range of [1, 10<sup>5</sup>].
- The start and end nodes are valid indices within the range [0, n - 1].
- The graph may contain cycles, but each edge can be used at most once when calculating the product of multipliers.

**Example 1:**
<img src="https://res.cloudinary.com/algro/image/upload/v1743714370/production/post/67e4438350b60b77022f381b/jlivqbzxwvygsqhuaefi.png" alt="" height="250" width="400" />

> **Input:** n = 5, edges = [[0, 1, 2], [1, 2, 3], [2, 1, 4], [1, 3, 5], [2, 4, 6], [4, 3, 10]], start = 0, end = 3
> **Output:** 360
> **Explanation:** There are two valid simple paths from node 0 to node 3:
> - Path 0 → 1 → 3 gives a product of 2 × 5 = 10.
> - Path 0 → 1 → 2 → 4 → 3 gives a product of 2 × 3 × 6 × 10 = 360.
> The maximum product among these is 360.

**Example 2:**
> **Input:** n = 4, edges = [[0, 1, 1], [1, 2, 2], [2, 1, 3], [1, 3, 4]], start = 0, end = 3
> **Output:** 4

**Example 3:**
> **Input:** n = 6, edges = [[0, 1, 2], [1, 2, 3], [2, 0, 4], [3, 4, 5], [4, 5, 6]], start = 0, end = 3
> **Output:** -1

## 推荐算法

**沿有向边回溯，用当前路径上的节点限制搜索**

乘数可能大于 1，绕圈会虚增乘积。按简单路径的定义，同一路径不能重复节点。两条路径即使到达同一点，后续可用的节点也可能不同，所以只标记当前路径上的节点，回退后再释放。两条乘数为十万的边就会让乘积超出 int，完整结果由 maxMultiplierProductExact 返回。

设有 n 个节点、m 条边，所有分支合计检查 E 次出边，乘积最多占 b 位。时间上界 O(n + m + Eb)，稠密图的路径数可达阶乘量级。图与栈占 O(n + m) 个条目，栈中乘积另占 O(nb) 位空间。

## 伪代码

```text
按起点把每条有向边的终点和乘数记入邻接表
以乘积 1 把起点压栈，标记起点在路径上，最优值初始为 −1
每次查看栈顶节点、到达它的乘积和下一条未检查的出边
    若已到终点，用路径乘积更新最优值，不再向外走
    若已到终点或出边已看完，弹出节点并取消路径标记
    否则取下一条边，若邻点已在路径上就跳过
        将邻点和「当前乘积 × 边乘数」压栈，标记邻点在路径上
栈空时返回最优值，不可达时为 −1，原 int 入口对超范围乘积报算术溢出
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

class Solution {
    private record Edge(int to, int multiplier) {}

    private static class Frame {
        final int vertex;
        final BigInteger product;
        int next;

        Frame(int vertex, BigInteger product) {
            this.vertex = vertex;
            this.product = product;
        }
    }

    public int maxMultiplierProduct(int n, List<List<Integer>> edges, int start, int end) {
        return maxMultiplierProductExact(n, edges, start, end).intValueExact();
    }

    public BigInteger maxMultiplierProductExact(int n, List<List<Integer>> edges, int start, int end) {
        List<List<Edge>> outgoing = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            outgoing.add(new ArrayList<>());
        }
        for (List<Integer> edge : edges) {
            outgoing.get(edge.get(0)).add(new Edge(edge.get(1), edge.get(2)));
        }
        boolean[] onPath = new boolean[n];
        Deque<Frame> path = new ArrayDeque<>();
        path.push(new Frame(start, BigInteger.ONE));
        onPath[start] = true;
        BigInteger best = BigInteger.valueOf(-1);
        while (!path.isEmpty()) {
            Frame here = path.peek();
            List<Edge> options = outgoing.get(here.vertex);
            if (here.vertex == end) {
                best = best.max(here.product);
            }
            if (here.vertex == end || here.next == options.size()) {
                onPath[here.vertex] = false;
                path.pop();
                continue;
            }
            Edge edge = options.get(here.next++);
            if (!onPath[edge.to()]) {
                BigInteger product = here.product.multiply(BigInteger.valueOf(edge.multiplier()));
                path.push(new Frame(edge.to(), product));
                onPath[edge.to()] = true;
            }
        }
        return best;
    }
}
```

## Signature

```java
public int maxMultiplierProduct(int n, List<List<Integer>> edges, int start, int end)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    edges = [[0, 1, 2], [1, 2, 3], [2, 1, 4], [1, 3, 5], [2, 4, 6], [4, 3, 10]]
Input:    start = 0
Input:    end = 3
Expected: 360
```

**Case 2**

```
Input:    n = 4
Input:    edges = [[0, 1, 1], [1, 2, 2], [2, 1, 3], [1, 3, 4]]
Input:    start = 0
Input:    end = 3
Expected: 4
```

**Case 3**

```
Input:    n = 6
Input:    edges = [[0, 1, 2], [1, 2, 3], [2, 0, 4], [3, 4, 5], [4, 5, 6]]
Input:    start = 0
Input:    end = 3
Expected: -1
```

**Case 4**

```
Input:    n = 6
Input:    edges = [[0, 1, 100], [0, 2, 50], [1, 3, 75], [2, 3, 80], [3, 4, 90], [3, 5, 60], [4, 5, 70]]
Input:    start = 0
Input:    end = 5
Expected: 47250000
```

**Case 5**

```
Input:    n = 4
Input:    edges = [[0, 1, 2], [1, 2, 3], [2, 3, 4]]
Input:    start = 0
Input:    end = 3
Expected: 24
```

**Case 6**

```
Input:    n = 5
Input:    edges = [[0, 1, 2], [1, 2, 3], [2, 1, 4], [1, 3, 5], [2, 3, 6]]
Input:    start = 0
Input:    end = 3
Expected: 36
```
