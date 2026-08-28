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
