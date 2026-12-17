# Find Complete Flight Path

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | GRAPH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68fe46fd7e1bd8f9501bf144/practice?questionId=690416e84845d25b8e994885 |

## Problem

*(This question is a variation of the LeetCode question [332. Reconstruct Itinerary](https://leetcode.com/problems/reconstruct-itinerary/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a list of airline `tickets` where each `tickets[i] = [from_i, to_i]` represents a single-use flight ticket from airport `from_i` to airport `to_i`.

Your task is to reconstruct a complete itinerary that uses **every ticket exactly once**. The starting airport is not provided in the input; you must deduce it from the list of tickets. If multiple valid itineraries exist, you must return the one that is **lexicographically the smallest** when read as a single sequence.

You can assume that a valid itinerary that uses all tickets is always possible.

**Constraints:**
- 1 ≤ `tickets.length` ≤ 100
- `tickets[i].length` == 2
- `from_i` and `to_i` always consist of three uppercase English letters.
- All tickets form at least one valid itinerary.

**Example 1:**
> **Input:** tickets = [["MUC", "LHR"], ["JFK", "MUC"], ["SFO", "SJC"], ["LHR", "SFO"]]
> **Output:** ["JFK", "MUC", "LHR", "SFO", "SJC"]
> **Explanation:** We need to use all four tickets exactly once. By analyzing the airports, "JFK" is the only solid starting point. The valid path must be "JFK" → "MUC" → "LHR" → "SFO" → "SJC", which uses all tickets in order.

**Example 2:**
> **Input:** tickets = [["JFK", "SFO"], ["JFK", "ATL"], ["SFO", "ATL"], ["ATL", "JFK"], ["ATL", "SFO"]]
> **Output:** ["JFK", "ATL", "JFK", "SFO", "ATL", "SFO"]

**Example 3:**
> **Input:** tickets = [["SFO", "JFK"], ["JFK", "LAX"], ["LAX", "SFO"]]
> **Output:** ["JFK", "LAX", "SFO", "JFK"]

## 推荐算法

**由出入度确定起点，按字典序取边并在回溯时记录机场**

用完每张票一次就是走一条欧拉通路。若起终点不同，起点必比入边多一条出边；若能绕回起点，就选名字最小的机场。每次优先用较小的目的地，但要等出边耗尽才把机场写入逆序行程，避免过早走到终点后漏票。

机票数 n，机场名长度固定。每张票入堆、出堆各一次，时间 O(n log(n + 1))，图、递归栈和行程共占空间 O(n)。

## 伪代码

```text
为每张票的出发机场加入一个目的地到小根堆，重复票也要保留
同时统计各机场的出度、入度，并收集全部机场
若有出度比入度多 1 的机场就选它为起点，否则选字典序最小的机场
从起点开始访问，每到一个机场
    只要还有出发票，就取出目的地最小的一张，递归访问该目的地
    所有出发票都用完后，把当前机场追加到逆序行程
反转行程后返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    private Map<String, PriorityQueue<String>> graph;
    private List<String> itinerary;

    private void dfs(String airport) {
        PriorityQueue<String> heap = graph.get(airport);
        while (heap != null && !heap.isEmpty()) {
            String nxt = heap.poll();
            dfs(nxt);
        }
        itinerary.add(airport);
    }

    public List<String> findItinerary(List<List<String>> tickets) {
        // Reset per call to avoid state leaking across runs
        graph = new HashMap<>();
        itinerary = new ArrayList<>();

        Map<String, Integer> indeg = new HashMap<>();
        Map<String, Integer> outdeg = new HashMap<>();
        Set<String> nodes = new HashSet<>();

        // Build graph + degree counts
        for (List<String> ticket : tickets) {
            String src = ticket.get(0);
            String dst = ticket.get(1);

            graph.computeIfAbsent(src, k -> new PriorityQueue<>()).add(dst);
            outdeg.put(src, outdeg.getOrDefault(src, 0) + 1);
            indeg.put(dst, indeg.getOrDefault(dst, 0) + 1);
            nodes.add(src);
            nodes.add(dst);
        }

        // Deduce start node
        String start = null;
        for (String node : nodes) {
            if (outdeg.getOrDefault(node, 0) - indeg.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        if (start == null) {
            start = Collections.min(nodes);
        }

        dfs(start);
        Collections.reverse(itinerary);
        return itinerary;
    }
}
```

## Signature

```java
public List<String> findItinerary(List<List<String>> tickets)
```

## Test cases

**Case 1**

```
Input:    tickets = [["MUC", "LHR"], ["JFK", "MUC"], ["SFO", "SJC"], ["LHR", "SFO"]]
Expected: ["JFK", "MUC", "LHR", "SFO", "SJC"]
```

**Case 2**

```
Input:    tickets = [["JFK", "SFO"], ["JFK", "ATL"], ["SFO", "ATL"], ["ATL", "JFK"], ["ATL", "SFO"]]
Expected: ["JFK", "ATL", "JFK", "SFO", "ATL", "SFO"]
```

**Case 3**

```
Input:    tickets = [["SFO", "JFK"], ["JFK", "LAX"], ["LAX", "SFO"]]
Expected: ["JFK", "LAX", "SFO", "JFK"]
```

**Case 4**

```
Input:    tickets = [["JFK", "KUL"], ["JFK", "NRT"], ["NRT", "JFK"]]
Expected: ["JFK", "NRT", "JFK", "KUL"]
```

**Case 5**

```
Input:    tickets = [["EZE", "AXA"], ["TIA", "ANU"], ["ANU", "JFK"], ["JFK", "ANU"], ["ANU", "EZE"], ["TIA", "ANU"], ["AXA", "TIA"], ["TIA", "JFK"], ["ANU", "TIA"], ["JFK", "TIA"]]
Expected: ["ANU", "EZE", "AXA", "TIA", "ANU", "JFK", "ANU", "TIA", "JFK", "TIA", "ANU"]
```

**Case 6**

```
Input:    tickets = [["JFK", "LAX"], ["LAX", "JFK"]]
Expected: ["JFK", "LAX", "JFK"]
```

**Case 7**

```
Input:    tickets = [["JFK", "ATL"], ["ATL", "JFK"], ["JFK", "SFO"], ["SFO", "ATL"], ["ATL", "SFO"]]
Expected: ["JFK", "ATL", "JFK", "SFO", "ATL", "SFO"]
```

**Case 8**

```
Input:    tickets = [["JFK", "SFO"]]
Expected: ["JFK", "SFO"]
```
