# Highest Earning Experience Tracker

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/6a038bff2608e589a944ac92/practice?questionId=6a038c052608e589a944ac93 |

## Problem

You are building a component that tracks the cumulative earnings of named experiences (games, features, or events) on a large online platform. 

The component processes two types of operations: an **update** adjusts the cumulative earnings of one experience, and a **query** returns the name of the experience with the highest total earnings at that moment.

You receive three arrays of equal length `n`: `operations`, `experiences`, and `deltas`. Each element of `operations` is either `"U"` (update) or `"Q"` (query).

- For each **update** at index `i`, add `deltas[i]` to the cumulative earnings of `experiences[i]`, starting from `0` if it has not been seen before.

- For each **query** at index `i`, return the name of the highest-earning experience among those that have been updated at least once; if multiple experiences are tied, return the one that comes first in **lexicographic (alphabetical) order**. The fields `experiences[i]` and `deltas[i]` are unused for query operations.

Process all operations in order and return a list containing the top-earning experience name for every query, in the order the queries appear.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 1 ≤ `experiences[i].length` ≤ 50
- `$$-10^4$$` ≤ `deltas[i]` ≤ `$$10^4$$`
- `operations[i]` is either `"U"` or `"Q"`
- At least one Update operation precedes the first Query
- String comparisons for experience names are case-sensitive

**Example 1:**
> **Input:** operations = ["U", "U", "Q", "U", "Q"], experiences = ["gameA", "gameA", "unused", "gameB", "unused"], deltas = [100, 50, 0, 200, 0]
> **Output:** ["gameA", "gameB"]
> **Explanation:** The cumulative earnings are tracked and queried as follows:
> - Op 0 (Update): gameA gains 100 → earnings: gameA = 100
> - Op 1 (Update): gameA gains 50 → earnings: gameA = 150
> - Op 2 (Query): gameA leads with 150 → record "gameA"
> - Op 3 (Update): gameB gains 200 → earnings: gameA = 150, gameB = 200
> - Op 4 (Query): gameB leads with 200 → record "gameB"
> - Result: ["gameA", "gameB"]

**Example 2:**
> **Input:** operations = ["U", "Q"], experiences = ["solo", "x"], deltas = [500, 0]
> **Output:** ["solo"]

**Example 3:**
> **Input:** operations = ["U", "Q", "U", "Q", "U", "Q"], experiences = ["a", "x", "b", "x", "a", "x"], deltas = [10, 0, 20, 0, 5, 0]
> **Output:** ["a", "b", "b"]

## Signature

```java
public List<String> processOperations(String[] operations, String[] experiences, int[] deltas)
```

## Test cases

**Case 1**

```
Input:    operations = ["U", "U", "Q", "U", "Q"]
Input:    experiences = ["gameA", "gameA", "unused", "gameB", "unused"]
Input:    deltas = [100, 50, 0, 200, 0]
Expected: ["gameA", "gameB"]
```

**Case 2**

```
Input:    operations = ["U", "Q"]
Input:    experiences = ["solo", "x"]
Input:    deltas = [500, 0]
Expected: ["solo"]
```

**Case 3**

```
Input:    operations = ["U", "Q", "U", "Q", "U", "Q"]
Input:    experiences = ["a", "x", "b", "x", "a", "x"]
Input:    deltas = [10, 0, 20, 0, 5, 0]
Expected: ["a", "b", "b"]
```

**Case 4**

```
Input:    operations = ["U", "U", "Q", "U", "Q"]
Input:    experiences = ["x", "y", "x", "x", "x"]
Input:    deltas = [100, 50, 0, -60, 0]
Expected: ["x", "y"]
```

**Case 5**

```
Input:    operations = ["U", "U", "U", "Q", "U", "Q", "U", "Q"]
Input:    experiences = ["alpha", "beta", "gamma", "x", "alpha", "x", "beta", "x"]
Input:    deltas = [500, 300, 200, 0, -400, 0, -250, 0]
Expected: ["alpha", "beta", "gamma"]
```

**Case 6**

```
Input:    operations = ["U", "U", "Q"]
Input:    experiences = ["zebra", "apple", "x"]
Input:    deltas = [50, 50, 0]
Expected: ["apple"]
```

**Case 7**

```
Input:    operations = ["U", "Q", "Q", "Q"]
Input:    experiences = ["onlyOne", "x", "x", "x"]
Input:    deltas = [999, 0, 0, 0]
Expected: ["onlyOne", "onlyOne", "onlyOne"]
```

**Case 8**

```
Input:    operations = ["U", "U", "U", "U", "U", "U", "U", "U", "Q", "Q"]
Input:    experiences = ["game", "game", "game", "rival", "rival", "sport", "sport", "sport", "x", "x"]
Input:    deltas = [300, 300, 300, 400, 400, 200, 200, 200, 0, 0]
Expected: ["game", "game"]
```
