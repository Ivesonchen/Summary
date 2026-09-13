# Network Delay Time

| Field | Value |
| --- | --- |
| Category | Breadth and Best First Search |

## Problem

Network Delay Time (Dijkstra)

You are given a network of n nodes labelled 1..n and a list of travel times

```text
times[i] = [source, target, weight]. Send a signal from node k and return the
```

minimum time for all nodes to receive it, or -1 if some node is unreachable.

```text
Example: times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2 -> 2

思路：带权最短路 -> Dijkstra（best-first search）。
```

普通 BFS 只在边权都相等时才正确；这里边权不同，所以要用优先队列， 每次取出"当前已知距离最小"的节点来扩展。 因为边权非负，一个节点第一次被弹出时它的距离就已经是最终答案， 后续再遇到它可以直接跳过（惰性删除）。 答案是所有节点最短距离里的最大值；若有节点没被访问到，返回 -1。

Time  O(E log V) Space O(V + E)

## Solution

```java
public class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> adjacency = new HashMap<>();
        for (int[] edge : times) {
            adjacency.computeIfAbsent(edge[0], key -> new ArrayList<>())
                     .add(new int[] { edge[1], edge[2] });
        }

        int[] shortestTime = new int[n + 1];
        Arrays.fill(shortestTime, Integer.MAX_VALUE);
        shortestTime[k] = 0;

        // Entries are {node, distanceSoFar}, ordered by distance.
        PriorityQueue<int[]> minHeapByDistance =
                new PriorityQueue<>((left, right) -> left[1] - right[1]);
        minHeapByDistance.offer(new int[] { k, 0 });

        while (!minHeapByDistance.isEmpty()) {
            int[] current = minHeapByDistance.poll();
            int node = current[0];
            int distance = current[1];

            if (distance > shortestTime[node]) {
                continue; // stale entry, a shorter path was already settled
            }

            for (int[] neighbour : adjacency.getOrDefault(node, Collections.emptyList())) {
                int candidateDistance = distance + neighbour[1];
                if (candidateDistance < shortestTime[neighbour[0]]) {
                    shortestTime[neighbour[0]] = candidateDistance;
                    minHeapByDistance.offer(new int[] { neighbour[0], candidateDistance });
                }
            }
        }

        int slowest = 0;
        for (int node = 1; node <= n; node++) {
            if (shortestTime[node] == Integer.MAX_VALUE) {
                return -1;
            }
            slowest = Math.max(slowest, shortestTime[node]);
        }
        return slowest;
    }
}
```
