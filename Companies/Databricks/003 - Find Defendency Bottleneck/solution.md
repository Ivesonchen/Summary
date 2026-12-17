# Find Defendency Bottleneck

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/684b54b44023c4f502877db8/practice?questionId=684ba2bf4023c4f502877de9 |

## Problem

Given `n` dependencies labeled from `0` to `n - 1`, and a list of acyclic edges `edges`, where each pair `[u, v]` indicates that dependency `v` depends on the build completion of dependency `u`, identify all **bottleneck** dependencies.

A dependency is considered a bottleneck if, at any time step, it is the **only one** being built. Each dependency takes exactly one time unit to build and can start immediately after all its prerequisites have been completed. Multiple dependencies may be built in parallel if they are ready.

Return a list of all dependencies that act as bottlenecks, and you may return the result in any order.

**Constraints:**

* 1 <= `n` <= 10⁵
* The dependencies are acyclic.

**Example 1:**

> <img src="https://res.cloudinary.com/algro/image/upload/v1749786540/production/post/684b54b44023c4f502877db8/maacg4vm7w5mxxglgscu.jpg" alt="" height="240" width="360" />
>
> **Input:** n = 5, edges = \[\[0, 1], \[0, 2], \[1, 3], \[1, 4]]
> **Output:** \[0]
> **Explanation:** Only dependency 0 must be built individually. Dependencies 1 and 2, as well as 3 and 4, can be built in parallel.

**Example 2:**

> **Input:** n = 4, edges = \[\[0, 1], \[1, 2], \[2, 3]]
> **Output:** \[0, 1, 2, 3]

**Example 3:**

> **Input:** n = 6, edges = \[\[0, 1], \[2, 3], \[4, 5]]
> **Output:** \[]

## 推荐算法

**按拓扑层模拟并行构建，记录只有一项的层**

入度表示还没完成的前置依赖数。每次先记下队列里已有多少项，这些任务可以在同一个时间单位内并行完成。处理中刚变为就绪的任务要留到下一轮，不能算进当前轮。

设有 n 个任务、m 条依赖边。每个任务出入队各一次，每条边处理一次，时间 O(n + m)，空间 O(n + m)。

## 伪代码

```text
对每条依赖 u 到 v，把 v 记入 u 的后继列表，给 v 的入度加一
让入度为零的任务全部入队
队列非空时，记下当前长度作为本轮任务数
    若本轮只有一项，把队首编号加入瓶颈列表
    只取出本轮开始时已有的这些任务
        每完成一项，给它的所有后继各减一个入度，恰好减到零的排入队尾
返回瓶颈列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> findBottlenecks(int n, int[][] edges) {
        // Build adjacency list and calculate in-degrees
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[n];

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            graph.get(u).add(v);
            inDegree[v]++;
        }

        // Initialize queue with tasks that have no dependencies
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> bottlenecks = new ArrayList<>();

        // Simulate execution time step by time step
        while (!queue.isEmpty()) {
            int currentLevelSize = queue.size();

            // If exactly one task is ready at this time step, it's a bottleneck
            if (currentLevelSize == 1) {
                bottlenecks.add(queue.peek());
            }

            // Process all tasks at current time step
            for (int i = 0; i < currentLevelSize; i++) {
                int task = queue.poll();

                // Update dependencies for all dependent tasks
                for (int dependent : graph.get(task)) {
                    inDegree[dependent]--;
                    if (inDegree[dependent] == 0) {
                        queue.offer(dependent);
                    }
                }
            }
        }

        return bottlenecks;
    }
}
```

## Signature

```java
public int[] findBottlenecks(int n, int[][] edges)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    edges = [[0, 1], [0, 2], [1, 3], [1, 4]]
Expected: [0]
```

**Case 2**

```
Input:    n = 4
Input:    edges = [[0, 1], [1, 2], [2, 3]]
Expected: [0, 1, 2, 3]
```

**Case 3**

```
Input:    n = 6
Input:    edges = [[0, 1], [2, 3], [4, 5]]
Expected: []
```

**Case 4**

```
Input:    n = 1
Input:    edges = []
Expected: [0]
```

**Case 5**

```
Input:    n = 7
Input:    edges = [[0, 1], [0, 2], [1, 3], [2, 4], [3, 5], [4, 5], [2, 3], [5, 6]]
Expected: [0, 5, 6]
```
