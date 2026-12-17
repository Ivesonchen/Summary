# Find Destination Node

| Field | Value |
| --- | --- |
| Company | Yelp |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | SCREENING, ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/yelp/coding-questions/67fab1d5ba41b3368f4e585f/practice?questionId=67fab475ba41b3368f4e5861 |

## Problem

Given a list of directed edges `edges` representing one-way connections between nodes in a graph, and a starting node `start`. Each edge is given as a two-element array `[u, v]` where `u` is the source node and `v` is the target node. Your task is to find the **destination node** (a node without outgoing edges) by traveling from the starting node along these directed edges until you reach the destination.

Note that the graph might have multiple disconnected components, but it is guaranteed that for the given input, there is a unique destination and no cycles exist in the graph.

**Constraints:**
- All nodes are represented by unique strings.
- The graph is acyclic.
- There is exactly one unique destination for the given starting node.

**Example 1:**
> **Input:** edges = [["B","C"], ["D","B"], ["C","A"], ["E","F"]], start = "D"
> **Output:** "A"
> **Explanation:** Beginning at node "D", the traversal follows the path D → B → C → A, making "A" the final destination.

**Example 2:**
> **Input:** edges = [["A","B"], ["B","C"], ["C","D"], ["D","E"], ["E","F"], ["F","G"]], start = "A"
> **Output:** "G"

**Example 3:**
> **Input:** edges = [["A","D"], ["B","D"], ["C","D"], ["D","E"], ["F","G"], ["G","E"]], start = "F"
> **Output:** "E"

## 推荐算法

**用后继表从起点沿任一出边走到终点**

图无环且从给定起点只能到达一个终点，因此即使某个点有多条出边，沿任一条走到底也会到达同一终点。每个起点只保留最后读到的后继即可，其他连通分量不会影响结果。

有 e 条边，实际走过 h 步。节点名长度有界时，平均时间 O(e + h + 1)，额外空间 O(e + 1)。

## 伪代码

```text
准备从节点名到一个后继节点名的哈希表
逐条读入有向边，把终点写到起点对应的条目，已有条目则覆盖
将当前位置设为给定起点
只要当前位置在后继表里
    就移动到它记录的后继节点
返回第一个没有后继的节点，起点无出边时返回起点自身
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public String findDestination(String[][] edges, String start) {
        Map<String, String> graph = new HashMap<>();
        for (String[] edge : edges) {
            graph.put(edge[0], edge[1]);
        }

        String current = start;
        while (graph.containsKey(current)) {
            current = graph.get(current);
        }

        return current;
    }
}
```

## Signature

```java
public String findDestination(String[][] edges, String start)
```

## Test cases

**Case 1**

```
Input:    edges = [["B", "C"], ["D", "B"], ["C", "A"], ["E", "F"]]
Input:    start = "D"
Expected: "A"
```

**Case 2**

```
Input:    edges = [["A", "B"], ["B", "C"], ["C", "D"], ["D", "E"], ["E", "F"], ["F", "G"]]
Input:    start = "A"
Expected: "G"
```

**Case 3**

```
Input:    edges = [["A", "D"], ["B", "D"], ["C", "D"], ["D", "E"], ["F", "G"], ["G", "E"]]
Input:    start = "F"
Expected: "E"
```

**Case 4**

```
Input:    edges = [["A", "B"], ["B", "C"], ["X", "Y"], ["Y", "Z"], ["M", "N"]]
Input:    start = "X"
Expected: "Z"
```

**Case 5**

```
Input:    edges = [["A", "B"], ["A", "C"], ["B", "D"], ["C", "D"], ["D", "E"]]
Input:    start = "C"
Expected: "E"
```
