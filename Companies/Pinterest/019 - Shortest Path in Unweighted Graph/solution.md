# Shortest Path in Unweighted Graph

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | EASY |
| Topics | BREADTH_FIRST_SEARCH, GRAPH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/680a9bbdcbb5948f87732bbe/practice?questionId=680aa01ecbb5948f87732bc0 |

## Problem

Given an undirected graph consisting of `n` nodes labeled `0` through `n − 1`, and an edge list `edges` where each pair `[u, v]` denotes a bidirectional connection between nodes `u` and `v`. Returns the shortest distance from the source node to the target node. If no path exists, return `-1`.

**Constraints**

* 1 ≤ `n` ≤ 10⁵
* Total number of undirected edges ≤ 10⁵

**Example 1**
<img src="https://res.cloudinary.com/algro/image/upload/v1745889710/production/post/680a9bbdcbb5948f87732bbe/u9hu1eels4bzupjescir.png" alt="" height="300" width="300" />

> **Input:** n = 4, edges = [[0,1],[0,2],[1,3],[2,3]], source = 0, target = 3
> **Output:** 2
> **Explanation:** The shortest distance from the source node to the target node is achieved by 0 → 1 → 3 or 0 → 2 → 3.

**Example 2**
> **Input:** n = 5, edges = [[0,1],[0,2],[1,2],[3,4]], source = 0, target = 4
> **Output:** -1

**Example 3**
> **Input:** n = 5, edges = [[0,1],[1,2],[2,3],[3,4]], source = 0, target = 4
> **Output:** 4

## 推荐算法

**广度优先逐层扩展，首次到达目标时返回边数**

无权图每条边的代价都是 1。同一层队列中的节点距离起点相同，先处理完这一层才会往更远处走。因此第一次发现目标的层数就是最短距离，入队时就标记能避免重复扩展。

设节点数 n，边数 m。建图和搜索时间 O(n+m)，邻接表、访问标记和队列空间 O(n+m)。

## 伪代码

```text
若起点和终点相同，直接返回 0
把每条边双向登记到邻接表，将起点标记并入队，距离设为 0
队列非空时，记住本层节点数，将距离加 1
    只取出本层的节点，逐个查看邻居
        若邻居是终点，立即返回当前距离
        否则只将未访问的邻居标记并入队，留给下一层
若一直没找到终点，返回 −1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int shortestDistance(int n, int[][] edges, int source, int target) {
        if (source == target) {
                return 0;
            }

            List<List<Integer>> graph = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                graph.add(new ArrayList<>());
            }
            for (int[] e : edges) {
                graph.get(e[0]).add(e[1]);
                graph.get(e[1]).add(e[0]);
            }

            boolean[] visited = new boolean[n];
            Queue<Integer> queue = new LinkedList<>();

            queue.offer(source);
            visited[source] = true;

            int distance = 0;
            while (!queue.isEmpty()) {
                int size = queue.size();
                distance++;

                for (int i = 0; i < size; i++) {
                    int current = queue.poll();

                    for (int neighbor : graph.get(current)) {
                        if (neighbor == target) {
                            return distance;
                        }

                        if (!visited[neighbor]) {
                            visited[neighbor] = true;
                            queue.offer(neighbor);
                        }
                    }
                }
            }

            return -1;
    }
}
```

## Signature

```java
public int shortestDistance(int n, int[][] edges, int source, int target)
```

## Test cases

**Case 1**

```
Input:    n = 4
Input:    edges = [[0, 1], [0, 2], [1, 3], [2, 3]]
Input:    source = 0
Input:    target = 3
Expected: 2
```

**Case 2**

```
Input:    n = 5
Input:    edges = [[0, 1], [0, 2], [1, 2], [3, 4]]
Input:    source = 0
Input:    target = 4
Expected: -1
```

**Case 3**

```
Input:    n = 5
Input:    edges = [[0, 1], [1, 2], [2, 3], [3, 4]]
Input:    source = 0
Input:    target = 4
Expected: 4
```

**Case 4**

```
Input:    n = 3
Input:    edges = [[0, 1], [0, 2], [1, 2]]
Input:    source = 1
Input:    target = 1
Expected: 0
```

**Case 5**

```
Input:    n = 5
Input:    edges = [[0, 1], [0, 2], [0, 3], [1, 2], [2, 3], [3, 4]]
Input:    source = 0
Input:    target = 3
Expected: 1
```
