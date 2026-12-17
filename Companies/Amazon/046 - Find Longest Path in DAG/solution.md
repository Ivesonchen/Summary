# Find Longest Path in DAG

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | MEMOIZATION, DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6775dd632c61a9f93e698b9f/practice?questionId=6775decc2c61a9f93e698ba0 |

## Problem

Given a Directed Acyclic Graph (DAG) represented as a list of directed edges, where each edge is a pair of strings indicating a connection from one node to another, determine the longest path in the graph. The output should be a list of node names representing the sequence of nodes along the longest path from the starting node to the ending node.

**Constraints:**
- The input graph is a DAG (no cycles).
- The number of edges is in the range [0, 10<sup>4</sup>].
- Node names are represented as uppercase strings with length between 1 and 5.

**Example 1:**
> **Input:** edges = [["NYC","SFO"], ["SFO","SEA"], ["SFO","JFK"], ["PDX","SEA"]]
**Output:** ["NYC", "SFO", "SEA"] or ["NYC", "SFO", "JFK"]
**Explanation:** The longest path starts at NYC, goes to SFO, and ends at SEA. ["NYC, "SFO", "JFK"] is also a valid answer.

**Example 2:**
> **Input:** edges = [["A","B"], ["C","D"], ["B","D"], ["E","F"]]
**Output:** ["A", "B", "D"]

**Example 3:**
> **Input:** edges = [["A","B"], ["B","C"], ["C","D"], ["B","E"], ["E","F"], ["F","D"], ["C","F"]]
**Output:** ["A", "B", "C", "F", "D"] or  ["A", "B", "E", "F", "D"]

## 推荐算法

**拓扑排序求最长路径，记录前驱还原节点**

一条到达 v 的路径，最后一步必定从某个前驱走来。等所有入边都处理完，最长的候选就不会再变。每次严格变长时记下前驱，最后便能沿这些记录还原一条最长路径，也不用递归走很深的链。

节点数 V，边数 E。哈希表操作按平均常数时间计，时间 O(V + E)，空间 O(V + E)。

## 伪代码

```text
按边建立出边表，并为所有端点统计入度
把入度为 0 的点加入队列，路径长度记为 1
队列非空时取出点 u，若它的路径更长，就更新最佳终点
    对 u 的每个后继 v
        若 u 的长度加 1 更大，更新 v 的长度并把前驱记成 u
        将 v 的入度减 1，降到 0 时入队
从最佳终点沿前驱取出节点，反转后返回
并列时保留先找到的路径，没有边就返回空列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<String> longestPath(String[][] edges) {
        Map<String, List<String>> out = new HashMap<>();
        Map<String, Integer> degree = new HashMap<>();
        for (String[] e : edges) {
            out.computeIfAbsent(e[0], key -> new ArrayList<>()).add(e[1]);
            degree.putIfAbsent(e[0], 0);
            degree.merge(e[1], 1, Integer::sum);
        }

        Queue<String> ready = new ArrayDeque<>();
        Map<String, Integer> length = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        for (String v : degree.keySet()) {
            if (degree.get(v) == 0) {
                ready.add(v);
                length.put(v, 1);
            }
        }

        String last = null;
        while (!ready.isEmpty()) {
            String u = ready.remove();
            if (last == null || length.get(u) > length.get(last)) last = u;
            for (String v : out.getOrDefault(u, List.of())) {
                int candidate = length.get(u) + 1;
                if (candidate > length.getOrDefault(v, 0)) {
                    length.put(v, candidate);
                    previous.put(v, u);
                }
                if (degree.merge(v, -1, Integer::sum) == 0) ready.add(v);
            }
        }

        List<String> path = new ArrayList<>();
        for (String v = last; v != null; v = previous.get(v)) path.add(v);
        Collections.reverse(path);
        return path;
    }
}
```

## Signature

```java
public List<String> longestPath(String[][] edges)
```

## Test cases

**Case 1**

```
Input:    edges = [["NYC", "SFO"], ["SFO", "SEA"], ["SFO", "JFK"], ["PDX", "SEA"]]
Expected: [["NYC", "SFO", "SEA"], ["NYC", "SFO", "JFK"]]
```

**Case 2**

```
Input:    edges = [["A", "B"], ["C", "D"], ["B", "D"], ["E", "F"]]
Expected: [["A", "B", "D"]]
```

**Case 3**

```
Input:    edges = [["A", "B"], ["B", "C"], ["C", "D"], ["B", "E"], ["E", "F"], ["F", "D"], ["C", "F"]]
Expected: [["A", "B", "C", "F", "D"], ["A", "B", "E", "F", "D"]]
```
