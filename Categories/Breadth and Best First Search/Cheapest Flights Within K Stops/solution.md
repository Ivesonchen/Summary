# Cheapest Flights Within K Stops

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |

## Problem

```text
There are n cities connected by flights[i] = [from, to, price]. Return the
```

cheapest price from src to dst with at most k stops, or -1 if there is no such route.

```text
Example: n = 4, flights = [[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]],
         src = 0, dst = 3, k = 1 -> 700
```

## 推荐算法

**按最多可乘的航班数分轮更新最低票价**

最多中转 k 次就是最多乘 k+1 段航班。用分层 Bellman-Ford，每轮只从上一轮的票价表出发，再搭一班飞机。先复制旧表可保留少飞几段的便宜路线，分开读写则避免一轮内连飞多段。票价非负，删掉环不会更贵，所以最多做 n−1 轮。

设航班数为 E，轮数 R = min(k+1,n−1)。每轮复制城市表再扫描航班，时间 O(n+R(n+E))，额外空间 O(n)。

## 伪代码

```text
设出发城市的费用为 0，其他城市的费用为正无穷
重复 min(k+1,n−1) 轮：
    新费用表 ← 旧费用表的副本
    对每个从 u 到 v、票价为 p 的航班：
        若旧表中 u 不可达，跳过
        新费用[v] ← min(新费用[v], 旧费用[u]+p)
    用新费用表替换旧表
若目的地仍不可达，返回 −1；否则返回目的地的费用
```

## Solution

```java
import java.util.*;

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        long[] cost = new long[n];
        Arrays.fill(cost, Long.MAX_VALUE);
        cost[src] = 0;
        int rounds = (int) Math.min((long) k + 1, n - 1);
        for (int i = 0; i < rounds; i++) {
            long[] next = cost.clone();
            for (int[] flight : flights) {
                int u = flight[0], v = flight[1], price = flight[2];
                if (cost[u] == Long.MAX_VALUE) continue;
                next[v] = Math.min(next[v], cost[u] + price);
            }
            cost = next;
        }
        return cost[dst] == Long.MAX_VALUE ? -1 : Math.toIntExact(cost[dst]);
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：Bellman-Ford 的分层松弛（也可以看成限制层数的 BFS）。 关键约束是"最多 k 次中转"，也就是最多 k + 1 条边。 于是做 k + 1 轮松弛，每轮都基于上一轮的结果 previousCosts 来更新 currentCosts。 必须用上一轮的快照，否则同一轮里会连续走多条边，导致超出层数限制。 普通 Dijkstra 在这里不直接适用，因为"更便宜但中转更多"的路径可能反而是死路。

Time  O(k * E) Space O(n)

### 原始代码（仅供对照）

```java
public class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] previousCosts = new int[n];
        Arrays.fill(previousCosts, Integer.MAX_VALUE);
        previousCosts[src] = 0;

        for (int round = 0; round <= k; round++) {
            int[] currentCosts = previousCosts.clone();

            for (int[] flight : flights) {
                int from = flight[0];
                int to = flight[1];
                int price = flight[2];

                if (previousCosts[from] != Integer.MAX_VALUE
                        && previousCosts[from] + price < currentCosts[to]) {
                    currentCosts[to] = previousCosts[from] + price;
                }
            }

            previousCosts = currentCosts;
        }

        return previousCosts[dst] == Integer.MAX_VALUE ? -1 : previousCosts[dst];
    }
}
```
