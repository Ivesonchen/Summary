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
