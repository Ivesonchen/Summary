# Shard Rebalancing

| Field | Value |
| --- | --- |
| Company | Openai |
| Difficulty | MEDIUM |
| Topics | SORTING |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/openai/coding-questions/69a3c4396e73e4abccc9c14c/practice?questionId=69a3c6546e73e4abccc9c150 |

## Problem

You are implementing a shard management system for a distributed key-value store. The system distributes data across multiple `shards` given in the format `"<id>:<start>:<end>"`. Each shard is responsible for a contiguous range of integer keys, represented by an inclusive interval `[start, end]`.

To balance the load effectively, the system enforces a `limit` on the **maximum** number of shards that can cover any single key. Your task is to implement the `rebalance(limit, shards)` method, which resolves overlapping intervals that exceed the `limit` and fills any gaps between the overall covered ranges.

To **minimize** data movement across the distributed system, you must follow these deterministic rules during rebalancing:

-  **Processing Order:** Iterate through the existing shards sorted primarily by their `start` boundary (**ascending**) and secondarily by their `end` boundary (**ascending**).
-  **Resolve Overlaps (Shift):** If a key is already covered by `limit` active shards, any subsequent shard attempting to cover this key must have its `start` boundary shifted to the right. It should start at the earliest possible key where the coverage is **strictly less** than `limit`.
-  **Delete Excess (Drop):** If shifting a shard's `start` boundary to the right causes its `start` to be **strictly greater** than its original `end`, the shard is completely eclipsed and must be **deleted** from the system.
-  **Fill Gaps (Extend):** The global coverage of keys must remain continuous from the **absolute minimum** `start` to the **absolute maximum** `end` of the initial shards. If a gap exists between the current contiguous coverage and the next shard's `start`, extend the `end` boundary of the **most recently processed** active shard to bridge the gap.

Return the updated internal state of the shards based on these rules. You may return the result in any order.

**Constraints:**
- 0 ≤ `limit` ≤ 10<sup>5</sup>
- 0 ≤ `shards.length` ≤ 10<sup>4</sup>
- -10<sup>9</sup> ≤ `start`, `end` ≤ 10<sup>9</sup>
- `start` ≤ `end`
- Identifiers are distinct and contain no colons.

**Example 1:**
> **Input:** limit = 2, shards = ["A:0:100", "B:40:110", "C:80:200", "D:210:300"]
> **Output:** ["A:0:100", "B:40:110", "C:101:209", "D:210:300"]
> **Explanation:** Keys [0, 100] are covered by A and B. Shard C overlaps keys [80, 100] which are already at capacity, so its start shifts to 101. A gap exists between C (ending at 200) and D (starting at 210), so C is extended to 209.

**Example 2:**
> **Input:** limit = 1, shards = ["A:0:100", "B:80:180"]
> **Output:** ["A:0:100", "B:101:180"]

**Example 3:**
> **Input:** limit = 2, shards = ["A:0:30", "B:0:31", "C:0:32", "D:0:100"]
> **Output:** ["A:0:30", "B:0:31", "C:31:32", "D:32:100"]

## Signature

```java
public List<String> rebalance(int limit, List<String> input)
```

## Test cases

**Case 1**

```
Input:    limit = 2
Input:    input = ["A:0:100", "B:40:110", "C:80:200", "D:210:300"]
Expected: ["A:0:100", "B:40:110", "C:101:209", "D:210:300"]
```

**Case 2**

```
Input:    limit = 1
Input:    input = ["A:0:100", "B:80:180"]
Expected: ["A:0:100", "B:101:180"]
```

**Case 3**

```
Input:    limit = 2
Input:    input = ["A:0:30", "B:0:31", "C:0:32", "D:0:100"]
Expected: ["A:0:30", "B:0:31", "C:31:32", "D:32:100"]
```

**Case 4**

```
Input:    limit = 1
Input:    input = ["A:10:20", "B:15:18"]
Expected: ["A:10:20"]
```

**Case 5**

```
Input:    limit = 2
Input:    input = ["A:0:50", "B:100:200"]
Expected: ["A:0:99", "B:100:200"]
```

**Case 6**

```
Input:    limit = 1
Input:    input = ["A:0:10", "B:20:30", "C:50:100"]
Expected: ["A:0:19", "B:20:49", "C:50:100"]
```

**Case 7**

```
Input:    limit = 2
Input:    input = []
Expected: []
```

**Case 8**

```
Input:    limit = 2
Input:    input = ["A:0:50", "B:10:60", "C:20:70", "D:30:40", "E:80:120", "F:200:300"]
Expected: ["A:0:50", "B:10:60", "C:51:79", "E:80:199", "F:200:300"]
```
