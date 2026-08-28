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
