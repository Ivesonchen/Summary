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

思路：Bellman-Ford 的分层松弛（也可以看成限制层数的 BFS）。 关键约束是"最多 k 次中转"，也就是最多 k + 1 条边。 于是做 k + 1 轮松弛，每轮都基于上一轮的结果 previousCosts 来更新 currentCosts。 必须用上一轮的快照，否则同一轮里会连续走多条边，导致超出层数限制。 普通 Dijkstra 在这里不直接适用，因为"更便宜但中转更多"的路径可能反而是死路。

Time  O(k * E) Space O(n)

## Solution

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
