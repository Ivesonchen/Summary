# Maximum Ski Score

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | GRAPH, DYNAMIC_PROGRAMMING |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68c301c91f64f4312b0a3e09/practice?questionId=68c301d01f64f4312b0a3e0a |

## Problem

A ski resort has mapped out all its routes between various checkpoints on a mountain. They now want to find the most rewarding ski path from the lodge to any of the designated finish lines.

You are given a **Directed Acyclic Graph (DAG)** representing this network. The graph consists of:
- A set of one-way routes, each with an associated travel cost.
- A set of checkpoints, each with a reward value for visiting it.

You are given two input arrays:
- `routes`: An array where each element `[from, cost, to]` describes a route from checkpoint `from` to checkpoint `to` with a travel `cost`.
- `checkpoints`: An array where each element `[checkpoint, reward]` specifies the `reward` gained upon arriving at that `checkpoint`.

Your journey must begin at the starting checkpoint named `"START"` and can conclude at **any end checkpoint** whose name starts with `"END_"` (like `"END_1"`, `"END_2"`, etc). A checkpoint can only be visited **once** per path.

The **total score** of a path is calculated as the **sum of rewards** from all visited checkpoints minus the **sum of costs** for all traversed routes.  You may assume that the starting checkpoint always provides a reward of `0`.

Return a path from `"START"` to any valid end checkpoint that yields the **maximum** score. If multiple paths result in the same maximum score, you may return any of them.

**Constraints:**
* 1 ≤ `routes.length` ≤ `$$10^4$$`
* 1 ≤ `checkpoints.length` ≤ `$$10^4$$`
* All checkpoint names are unique. `"START"` will always be present, and at least one checkpoint name starts with `"END_"`.

**Example 1:**

> **Input:** routes = \[\["START", "3", "A"], \["A", "4", "B"], \["B", "5", "END\_1"], \["A", "7", "END\_2"], \["B", "2", "END\_2"]], checkpoints = \[\["A", "5"], \["B", "6"], \["END\_1", "3"], \["END\_2", "10"]]
> **Output:** \["START", "A", "B", "END\_2"]
> **Explanation:**
> <img src="https://res.cloudinary.com/algro/image/upload/v1757623459/production/post/68c301c91f64f4312b0a3e09/byoom6rn4nfk6aq6odec.png" alt="" height="400" width="300" />
>  There are three possible paths from "START" to a valid end node:
>  1.  Path: "START" → "A" → "B" → "END_1"
>         - Rewards: 5 + 6 + 3 = 14
>         * Costs: 3 + 4 + 5 = 12
>         * Score: 14 - 12 = 2
>  2.  Path: "START" → "A" → "END_2"
>         * Rewards: 5 + 10 = 15
>         * Costs: 3 + 7 = 10
>         * Score: 15 - 10 = 5
>  3.  Path: "START" → "A" → "B" → "END_2"
>         * Rewards: 5 + 6 + 10 = 21
>         * Costs: 3 + 4 + 2 = 9
>         * Score: 21 - 9 = 12
>
>  The path ["START", "A", "B", "END_2"] yields the highest score of 12.

**Example 2:**
> **Input:** routes = \[\["START", "2", "A"], \["A", "3", "END\_1"]], checkpoints = \[\["A", "8"], \["END\_1", "5"]]
> **Output:** \["START", "A", "END\_1"]

**Example 3:**
> **Input:** routes = \[\["START", "1", "A"], \["START", "5", "B"], \["A", "2", "END\_1"], \["B", "1", "END\_2"], \["A", "4", "C"], \["C", "1", "END\_3"]], checkpoints = \[\["A", "3"], \["B", "2"], \["C", "8"], \["END\_1", "4"], \["END\_2", "6"], \["END\_3", "12"]]
> **Output:** \["START", "A", "C", "END\_3"]

## 推荐算法

**按拓扑顺序计算到每个检查点的最高净得分**

进入某个检查点后，可选的后续路线与来路无关，所以只保留到达这里时得分最高的前缀。先处理所有前驱，当前点的最优值才算确定。同步记录得分来源，最后可以还原整条路线。

设有 V 个检查点、E 条路线。哈希操作平均为常数时，时间和空间都是 O(V + E)。

## 伪代码

```text
建立有向图并统计入度，起点得分为起点奖励，其他点先标为不可达
把所有入度为零的点放入队列，反复取出一个点
    若它是已到达的终点，和当前最好的终点比较
    对每条出边，候选分数 ← 当前可达得分 − 路费 + 下一点的奖励
    分数更高就更新下一点的得分和前驱
    消去这条边的入度，下一点入度变为 0 时入队
从最佳终点沿前驱回溯并翻转路线，没有可达终点则返回空列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Node {
    String name;
    int reward;
    Map<String, Integer> neighbors;
    long maxScore;

    Node(String name, int reward) {
        this.name = name;
        this.reward = reward;
        this.neighbors = new HashMap<>();
        this.maxScore = Long.MIN_VALUE;
    }
}

class Solution {
    public List<String> findMaxScorePath(String[][] routes, String[][] checkpoints) {
        Map<String, Node> graph = new HashMap<>();
        Map<String, Integer> indegree = new HashMap<>();

        // Build nodes with rewards
        for (String[] checkpoint : checkpoints) {
            String name = checkpoint[0];
            int reward = Integer.parseInt(checkpoint[1]);

            graph.put(name, new Node(name, reward));
            indegree.put(name, 0);
        }

        // Build edges and calculate indegrees
        for (String[] route : routes) {
            String from = route[0], to = route[2];
            int cost = Integer.parseInt(route[1]);

            if (!graph.containsKey(from)) {
                graph.put(from, new Node(from, 0));
                indegree.put(from, 0);
            }
            if (!graph.containsKey(to)) {
                graph.put(to, new Node(to, 0));
                indegree.put(to, 0);
            }

            graph.get(from).neighbors.put(to, cost);
            indegree.put(to, indegree.get(to) + 1);
        }

        graph.get("START").maxScore = graph.get("START").reward;

        // Topological sort with DP
        Map<String, String> parent = new HashMap<>();
        Queue<Node> queue = new LinkedList<>();

        for (String name : indegree.keySet()) {
            if (indegree.get(name) == 0) {
                queue.offer(graph.get(name));
            }
        }

        String bestEnd = null;
        long bestScore = Long.MIN_VALUE;

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            // Check if this is an END node and update best
            if (current.name.startsWith("END_") && current.maxScore > bestScore) {
                bestScore = current.maxScore;
                bestEnd = current.name;
            }

            // Process neighbors
            for (String nextName : current.neighbors.keySet()) {
                Node next = graph.get(nextName);
                int cost = current.neighbors.get(nextName);

                if (current.maxScore != Long.MIN_VALUE) {
                    long newScore = current.maxScore - cost + next.reward;
                    if (newScore > next.maxScore) {
                        next.maxScore = newScore;
                        parent.put(nextName, current.name);
                    }
                }

                indegree.put(nextName, indegree.get(nextName) - 1);
                if (indegree.get(nextName) == 0) {
                    queue.offer(next);
                }
            }
        }

        // Reconstruct path
        List<String> path = new ArrayList<>();
        String current = bestEnd;
        while (current != null) {
            path.add(current);
            current = parent.get(current);
        }
        Collections.reverse(path);

        return path;
    }
}
```

## Signature

```java
public List<String> findMaxScorePath(String[][] routes, String[][] checkpoints)
```

## Test cases

**Case 1**

```
Input:    routes = [["START", "3", "A"], ["A", "4", "B"], ["B", "5", "END_1"], ["A", "7", "END_2"], ["B", "2", "END_2"]]
Input:    checkpoints = [["A", "5"], ["B", "6"], ["END_1", "3"], ["END_2", "10"]]
Expected: ["START", "A", "B", "END_2"]
```

**Case 2**

```
Input:    routes = [["START", "2", "A"], ["A", "3", "END_1"]]
Input:    checkpoints = [["A", "8"], ["END_1", "5"]]
Expected: ["START", "A", "END_1"]
```

**Case 3**

```
Input:    routes = [["START", "1", "A"], ["START", "5", "B"], ["A", "2", "END_1"], ["B", "1", "END_2"], ["A", "4", "C"], ["C", "1", "END_3"]]
Input:    checkpoints = [["A", "3"], ["B", "2"], ["C", "8"], ["END_1", "4"], ["END_2", "6"], ["END_3", "12"]]
Expected: ["START", "A", "C", "END_3"]
```

**Case 4**

```
Input:    routes = [["START", "1", "A"], ["START", "2", "B"], ["A", "1", "C"], ["B", "1", "C"], ["A", "3", "D"], ["B", "2", "D"], ["C", "1", "END_1"], ["D", "1", "END_2"], ["C", "2", "E"], ["E", "1", "END_3"]]
Input:    checkpoints = [["A", "4"], ["B", "3"], ["C", "5"], ["D", "6"], ["E", "8"], ["END_1", "2"], ["END_2", "4"], ["END_3", "10"]]
Expected: ["START", "A", "C", "E", "END_3"]
```

**Case 5**

```
Input:    routes = [["START", "1", "END_1"], ["START", "5", "A"], ["A", "2", "END_1"]]
Input:    checkpoints = [["A", "10"], ["END_1", "8"]]
Expected: ["START", "A", "END_1"]
```

**Case 6**

```
Input:    routes = [["START", "10", "A"], ["START", "1", "B"], ["A", "1", "END_1"], ["B", "1", "END_2"]]
Input:    checkpoints = [["A", "20"], ["B", "5"], ["END_1", "5"], ["END_2", "3"]]
Expected: ["START", "A", "END_1"]
```

**Case 7**

```
Input:    routes = [["START", "2", "END_1"]]
Input:    checkpoints = [["START", "5"], ["END_1", "8"]]
Expected: ["START", "END_1"]
```
