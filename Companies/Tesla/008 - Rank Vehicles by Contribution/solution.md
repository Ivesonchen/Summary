# Rank Vehicles by Contribution

| Field | Value |
| --- | --- |
| Company | Tesla |
| Difficulty | MEDIUM |
| Topics | GRAPH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tesla/coding-questions/699f79396e73e4abccc9b556/practice?questionId=699f7bb56e73e4abccc9b565 |

## Problem

An EV company distributes over-the-air software updates in fixed-size 10 MB chunks. To reduce cellular network costs, vehicles can share chunks with nearby vehicles over peer-to-peer WiFi connections.

You are given `events`, a list of successful transfer events. Each event is a list of three strings `[from, chunkList, to]`:

- `from`: the ID of the vehicle (or `"server"`, the distribution origin) sending the data
- `chunkList`: a space-separated string of chunk IDs being transferred
- `to`: the ID of the vehicle receiving the data

Each chunk transfer is worth **exactly 10 MB**. A vehicle's **contribution score** is the total data in MB it helped propagate:

- **Direct credit**: for every chunk it directly sends to another vehicle, it earns 10 MB.
- **Indirect credit**: if vehicle `X` helped a chunk reach vehicle `Y` through one or more hops, then whenever `Y` sends that same chunk onward, `X` also earns 10 MB for that transfer.

This means a vehicle earns credit not only for its own transfers, but also for all subsequent transfers of chunks it helped propagate through the network.

Implement a method that takes `events` and returns all vehicles that appear in `events` (as sender or receiver), excluding `"server"`, and sorted by **descending contribution score** and, if scores are tied, by lexicographical order of vehicle ID.

**Constraints:**
- 1 ≤ `events.length` ≤ 10<sup>5</sup>
- For each `chunkId`, the propagation graph is guaranteed to be **acyclic**
- For each `chunkId`, no duplicate transfer happens between the same pair `from` , `to`
- For each `chunkId`, a vehicle can receive that chunk from at most one other vehicle.

**Example 1:**
> **Input:** events = [["server", "1 2", "A"], ["server", "3 4", "C"], ["A", "1 2", "B"], ["A", "1", "C"], ["C", "4", "D"], ["C", "3", "B"], ["B", "3", "D"], ["D", "3", "A"]]
> **Output:** ["C", "A", "B", "D"]
> **Explanation:** The contribution scores are computed by tracing each chunk's propagation path as follows:
> - **Chunk 4:** C → D. C earns 10 MB for directly sending chunk 4 to D.
> - **Chunk 3:** C → B → D → A.
>   - C → B: C earns 10 MB.
>   - B → D: B earns 10 MB directly; C earns 10 MB as an upstream contributor.
>   - D → A: D earns 10 MB directly; both B and C earn 10 MB each as upstream contributors.
> - **Chunk 1:** A → B and A → C. A earns 10 MB for each direct send (20 MB total).
> - **Chunk 2:** A → B. A earns 10 MB.
>
> Final scores: C = 40 MB, A = 30 MB, B = 20 MB, D = 10 MB.

**Example 2:**
> **Input:** events = [["server", "1", "A"], ["A", "1", "B"]]
> **Output:** ["A", "B"]

**Example 3:**
> **Input:** events = [["server", "1", "A"], ["server", "2", "B"], ["server", "3", "C"]]
> **Output:** ["A", "B", "C"]

## 推荐算法

**按数据块建传播图，从末端反向累计转发次数**

同一数据块的传播无环，每辆车至多有一个上游。不同下游分支不会汇合，所以上游可以直接累加每条发送边及其后续转发数。不同块要分开算，不能把另一块的转发算进来。

拆分后有 e 次单块传输、v 个不同参与方，编号长度有界。建图与逆拓扑统计平均时间 O(e)，总时间 O(e + v log v)，空间 O(e + v)。

## 伪代码

```text
收集每次事件的收发双方，为所有参与方初始化零分
将事件中的块编号拆开，逐块记录发送边、反向上游表和各点出度
对每个块，把出度为 0 的点入队，所有点的后续传输数置零
    每次出队一个已算完的点
        对它的上游，累加「1 + 本点后续传输数」，并将未处理出度减一
        上游出度降至 0 时入队
    将各点后续传输数乘 10 MB，加到各自的总贡献
排除 server，保留零分车辆，按总分降序、同分编号字典序升序返回
```

## Solution

```java
import java.util.*;

public class Solution {
    public List<String> rankVehicles(List<List<String>> events) {
        Map<String, Map<String, List<String>>> graphs = new HashMap<>(); // chunkId -> fromVehicle -> list of toVehicles
        Map<String, Map<String, List<String>>> reverseGraphs = new HashMap<>(); // chunkId -> toVehicle -> list of fromVehicles
        Map<String, Map<String, Integer>> outDegrees = new HashMap<>(); // chunkId -> vehicle -> outgoing edge count
        Set<String> allVehicles = new HashSet<>(); // all vehicle IDs seen in events

        for (List<String> event : events) {
            String from = event.get(0);
            String to = event.get(2);
            String[] chunks = event.get(1).split(" ");

            allVehicles.add(from);
            allVehicles.add(to);

            for (String chunk : chunks) {
                if (!graphs.containsKey(chunk)) {
                    graphs.put(chunk, new HashMap<>());
                }
                if (!reverseGraphs.containsKey(chunk)) {
                    reverseGraphs.put(chunk, new HashMap<>());
                }
                if (!outDegrees.containsKey(chunk)) {
                    outDegrees.put(chunk, new HashMap<>());
                }

                Map<String, List<String>> graph = graphs.get(chunk);
                Map<String, List<String>> reverse = reverseGraphs.get(chunk);
                Map<String, Integer> degree = outDegrees.get(chunk);

                if (!graph.containsKey(from)) {
                    graph.put(from, new ArrayList<>());
                }
                graph.get(from).add(to);

                if (!reverse.containsKey(to)) {
                    reverse.put(to, new ArrayList<>());
                }
                reverse.get(to).add(from);

                degree.put(from, degree.getOrDefault(from, 0) + 1);

                if (!graph.containsKey(to)) {
                    graph.put(to, new ArrayList<>());
                }
                if (!reverse.containsKey(from)) {
                    reverse.put(from, new ArrayList<>());
                }
                if (!degree.containsKey(to)) {
                    degree.put(to, 0);
                }
            }
        }

        Map<String, Integer> scores = new HashMap<>();
        for (String vehicle : allVehicles) {
            scores.put(vehicle, 0);
        }

        // Process each chunk with Dynamic Programming + reverse topological sort
        for (String chunk : graphs.keySet()) {
            Map<String, List<String>> reverse = reverseGraphs.get(chunk);
            Map<String, Integer> degree = outDegrees.get(chunk);
            Map<String, Integer> dp = new HashMap<>();
            Queue<String> queue = new LinkedList<>();

            for (String node : degree.keySet()) {
                dp.put(node, 0);
                if (degree.get(node) == 0) {
                    queue.offer(node);
                }
            }

            while (!queue.isEmpty()) {
                String curr = queue.poll();

                if (!reverse.containsKey(curr)) {
                    continue;
                }

                for (String parent : reverse.get(curr)) {
                    // parent->curr contributes: 1 (direct) + dp[curr] (indirect)
                    dp.put(parent, dp.get(parent) + 1 + dp.get(curr));

                    int newDegree = degree.get(parent) - 1;
                    degree.put(parent, newDegree);

                    if (newDegree == 0) {
                        queue.offer(parent);
                    }
                }
            }

            for (String node : dp.keySet()) {
                scores.put(node, scores.get(node) + dp.get(node) * 10);
            }
        }

        List<String> result = new ArrayList<>();
        for (String vehicle : allVehicles) {
            if (!vehicle.equals("server")) {
                result.add(vehicle);
            }
        }

        result.sort((a, b) -> {
            int diff = scores.get(b) - scores.get(a);
            if (diff != 0) {
                return diff;
            }
            return a.compareTo(b);
        });

        return result;
    }
}
```

## Signature

```java
public List<String> rankVehicles(List<List<String>> events)
```

## Test cases

**Case 1**

```
Input:    events = [["server", "1 2", "A"], ["server", "3 4", "C"], ["A", "1 2", "B"], ["A", "1", "C"], ["C", "4", "D"], ["C", "3", "B"], ["B", "3", "D"], ["D", "3", "A"]]
Expected: ["C", "A", "B", "D"]
```

**Case 2**

```
Input:    events = [["server", "1", "A"], ["A", "1", "B"]]
Expected: ["A", "B"]
```

**Case 3**

```
Input:    events = [["server", "1", "A"], ["server", "2", "B"], ["server", "3", "C"]]
Expected: ["A", "B", "C"]
```

**Case 4**

```
Input:    events = [["server", "1", "A"], ["A", "1", "B"], ["B", "1", "C"], ["C", "1", "D"]]
Expected: ["A", "B", "C", "D"]
```

**Case 5**

```
Input:    events = [["server", "1", "A"], ["A", "1", "B"], ["A", "1", "C"], ["A", "1", "D"]]
Expected: ["A", "B", "C", "D"]
```

**Case 6**

```
Input:    events = [["server", "1 2 3", "A"]]
Expected: ["A"]
```

**Case 7**

```
Input:    events = [["A", "1", "B"], ["A", "2", "C"]]
Expected: ["A", "B", "C"]
```

**Case 8**

```
Input:    events = [["server", "1", "X"], ["server", "2", "Y"], ["server", "3", "Z"]]
Expected: ["X", "Y", "Z"]
```

**Case 9**

```
Input:    events = [["server", "1", "A"], ["A", "1", "B"], ["A", "1", "C"], ["B", "1", "D"], ["C", "1", "D"], ["D", "1", "E"]]
Expected: ["A", "B", "C", "D", "E"]
```
