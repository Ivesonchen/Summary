# Find Valid Tile Moves

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/6a21c264d5c5b3e5f9c34545/practice?questionId=6a21c269d5c5b3e5f9c34546 |

## Problem

You are given a one-dimensional board represented as an array of tiles `start`. Each tile is one of three values: `"R"` (red), `"B"` (black), or `"_"` (empty). Red tiles can only move to the **right**; black tiles can only move to the **left**. In a single move, a tile can either:

1. **Slide** into an adjacent empty space in its allowed direction, or
2. **Jump** over exactly one tile of the opposite color into an empty space in its allowed direction.

Given a `start` configuration and an `end` configuration of the same length, return **the shortest** sequence of board states that transforms `start` into `end`. The sequence must include both `start` and `end`, and each consecutive pair of states must differ by exactly one valid move. 

If no valid sequence exists, return an empty list. If multiple valid shortest sequences exist, any one of them may be returned.

**Constraints:**
- 1 ≤ `start.size()` ≤ 20
- Each element of `start` and `end` is one of `"R"`, `"B"`, `"_"`.

**Example 1:**

> **Input:** start = ["R", "\_", "B", "B"], end = ["B", "\_", "B", "R"]
> **Output:** [["R","\_","B","B"], ["\_","R","B","B"], ["B","R","\_","B"], ["B","R","B","\_"], ["B","\_","B","R"]]
> **Explanation:** Starting from ["R", "_", "B", "B"], the shortest path uses 4 moves:
> - "R" at index 0 slides right to index 1: ["_", "R", "B", "B"]
> - "B" at index 2 jumps left over "R" at index 1 to index 0: ["B", "R", "_", "B"]
> - "B" at index 3 slides left to index 2: ["B", "R", "B", "_"]
> - "R" at index 1 jumps right over "B" at index 2 to index 3: ["B", "_", "B", "R"]

**Example 2:**

> **Input:** start = ["R", "R", "\_", "\_"], end = ["\_", "\_", "R", "R"]
> **Output:** [["R","R","\_","\_"], ["R","\_","R","\_"], ["\_","R","R","\_"], ["\_","R","\_","R"], ["\_","\_","R","R"]] or [["R","R","\_","\_"], ["R","\_","R","\_"], ["R","\_","\_","R"], ["\_","R","\_","R"], ["\_","\_","R","R"]]

**Example 3:**

> **Input:** start = ["\_", "B", "B"], end = ["B", "B", "\_"]
> **Output:** [["\_", "B", "B"], ["B", "\_", "B"], ["B", "B", "\_"]]

## Signature

```java
public List<List<String>> findValidTileMoves(List<String> start, List<String> end)
```

## Test cases

**Case 1**

```
Input:    start = ["R", "_", "B", "B"]
Input:    end = ["B", "_", "B", "R"]
Expected: [[["R", "_", "B", "B"], ["_", "R", "B", "B"], ["B", "R", "_", "B"], ["B", "R", "B", "_"], ["B", "_", "B", "R"]]]
```

**Case 2**

```
Input:    start = ["R", "R", "_", "_"]
Input:    end = ["_", "_", "R", "R"]
Expected: [[["R", "R", "_", "_"], ["R", "_", "R", "_"], ["_", "R", "R", "_"], ["_", "R", "_", "R"], ["_", "_", "R", "R"]], [["R", "R", "_", "_"], ["R", "_", "R", "_"], ["R", "_", "_", "R"], ["_", "R", "_", "R"], ["_", "_", "R", "R"]]]
```

**Case 3**

```
Input:    start = ["_", "B", "B"]
Input:    end = ["B", "B", "_"]
Expected: [[["_", "B", "B"], ["B", "_", "B"], ["B", "B", "_"]]]
```

**Case 4**

```
Input:    start = ["R", "_", "B", "_", "B"]
Input:    end = ["_", "B", "B", "_", "R"]
Expected: [[["R", "_", "B", "_", "B"], ["_", "R", "B", "_", "B"], ["_", "_", "B", "R", "B"], ["_", "B", "_", "R", "B"], ["_", "B", "B", "R", "_"], ["_", "B", "B", "_", "R"]], [["R", "_", "B", "_", "B"], ["R", "B", "_", "_", "B"], ["_", "B", "R", "_", "B"], ["_", "B", "_", "R", "B"], ["_", "B", "B", "R", "_"], ["_", "B", "B", "_", "R"]], [["R", "_", "B", "_", "B"], ["R", "B", "_", "_", "B"], ["_", "B", "R", "_", "B"], ["_", "B", "R", "B", "_"], ["_", "B", "_", "B", "R"], ["_", "B", "B", "_", "R"]], [["R", "_", "B", "_", "B"], ["R", "B", "_", "_", "B"], ["R", "B", "_", "B", "_"], ["_", "B", "R", "B", "_"], ["_", "B", "_", "B", "R"], ["_", "B", "B", "_", "R"]], [["R", "_", "B", "_", "B"], ["R", "_", "B", "B", "_"], ["R", "B", "_", "B", "_"], ["_", "B", "R", "B", "_"], ["_", "B", "_", "B", "R"], ["_", "B", "B", "_", "R"]]]
```

**Case 5**

```
Input:    start = ["R", "_", "_", "B"]
Input:    end = ["R", "B", "_", "_"]
Expected: [[["R", "_", "_", "B"], ["R", "_", "B", "_"], ["R", "B", "_", "_"]]]
```

**Case 6**

```
Input:    start = ["R", "_", "B"]
Input:    end = ["R", "_", "B"]
Expected: [[["R", "_", "B"]]]
```

**Case 7**

```
Input:    start = ["_", "R", "R", "B"]
Input:    end = ["B", "R", "R", "_"]
Expected: [[]]
```
