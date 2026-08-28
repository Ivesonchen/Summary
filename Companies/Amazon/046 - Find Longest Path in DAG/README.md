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
