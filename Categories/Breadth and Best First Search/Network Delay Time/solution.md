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
```

## 推荐算法

**用 Dijkstra 算每个节点最早收到信号的时刻**

传输时间非负但未必相等，先经过较少的边不一定先收到信号。用最小堆取出最早的有效到达记录，此时绕经其他未确定节点也不会更快。入堆时还不能标记为完成，因为可能再找到更短的路。所有最早到达时刻的最大值才是全网收到信号的时间。

n 个节点、E 条有向边。保留旧堆记录，时间 O(n+E log(E+1))，邻接表、距离和堆共占 O(n+E) 额外空间。

## 伪代码

```text
按 1 到 n 的编号建有向邻接表，边保存终点和传输时间
把起点 k 的到达时刻设为 0，其余设为正无穷，(k,0) 入最小堆
当堆不空：
    取出时刻最早的 (u,t)，若 t 不是 u 的当前最短时间就跳过
    对每条从 u 到 v、耗时 w 的边：
        若 t+w 比到达 v 的已知时间更短，更新它并把 (v,t+w) 入堆
若有节点的时刻仍为正无穷，返回 −1
返回节点 1 到 n 的最晚到达时刻
```

## Solution

```java
import java.util.*;

class Solution {
    private record Edge(int to, int delay) {}
    private record Arrival(int node, long time) {}

    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) graph.add(new ArrayList<>());
        for (int[] t : times) graph.get(t[0]).add(new Edge(t[1], t[2]));
        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[k] = 0;
        PriorityQueue<Arrival> heap = new PriorityQueue<>(Comparator.comparingLong(Arrival::time));
        heap.add(new Arrival(k, 0));
        while (!heap.isEmpty()) {
            Arrival p = heap.remove();
            if (p.time != dist[p.node]) continue;
            for (Edge edge : graph.get(p.node)) {
                long candidate = p.time + edge.delay;
                if (candidate < dist[edge.to]) {
                    dist[edge.to] = candidate;
                    heap.add(new Arrival(edge.to, candidate));
                }
            }
        }
        long last = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Long.MAX_VALUE) return -1;
            last = Math.max(last, dist[i]);
        }
        return Math.toIntExact(last);
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
思路：带权最短路 -> Dijkstra（best-first search）。
```

普通 BFS 只在边权都相等时才正确；这里边权不同，所以要用优先队列， 每次取出"当前已知距离最小"的节点来扩展。 因为边权非负，一个节点第一次被弹出时它的距离就已经是最终答案， 后续再遇到它可以直接跳过（惰性删除）。 答案是所有节点最短距离里的最大值；若有节点没被访问到，返回 -1。

Time  O(E log V) Space O(V + E)

### 原始代码（仅供对照）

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
