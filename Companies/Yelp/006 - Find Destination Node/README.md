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
