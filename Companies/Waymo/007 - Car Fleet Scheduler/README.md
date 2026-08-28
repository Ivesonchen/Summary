# Car Fleet Scheduler

| Field | Value |
| --- | --- |
| Company | Waymo |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/waymo/coding-questions/69b784bf8a0eeb9897a8d235/practice?questionId=69b7856c8a0eeb9897a8d239 |

## Problem

*(This question is a variation of the LeetCode question [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given `leases`, an array of car lease reservations. Each reservation uses one car during the half-open time interval `[start, end)`, which means the car is occupied from `start` (inclusive) to `end` (exclusive).

Assign a car ID to every reservation with the following rules:

- Car IDs start from `1`.
- A car can be reused by a reservation that starts at time `t` only if the car's previous reservation ended at time `end` with `t ≥ end`.
- If multiple cars are available at the start time, you must choose the available car with the **smallest** ID.
- If no existing car is available, introduce a new car with the next unused ID.

Return an array `result` where `result[i]` is the assigned car ID for `leases[i]`  .

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`, where `n` is the number of reservations in `leases`
- 0 ≤ `start` < `end` ≤ `$$10^9$$` for each reservation
- The reservations in `leases` are not necessarily sorted

**Example 1:**
> **Input:** leases = [[0, 2], [1, 3], [3, 5], [4, 6]]
> **Output:** [1, 2, 1, 2]
> **Explanation:** 
> - Car 1 is assigned to the first reservation. 
> - The second reservation overlaps with it, so it receives car 2. 
> - When the third reservation starts at time 3, car 1 is already available again, so it is reused. 
> - When the fourth reservation starts at time 4, car 1 is still busy, but car 2 is available, so car 2 is assigned.

**Example 2:**
> **Input:** leases = [[0, 2], [3, 5]]
> **Output:** [1, 1]

**Example 3:**
> **Input:** leases = [[0, 5], [0, 5], [0, 5]]
> **Output:** [1, 2, 3]

## Signature

```java
public int[] assignCars(int[][] leases)
```

## Test cases

**Case 1**

```
Input:    leases = [[0, 2], [1, 3], [3, 5], [4, 6]]
Expected: [1, 2, 1, 2]
```

**Case 2**

```
Input:    leases = [[0, 2], [3, 5]]
Expected: [1, 1]
```

**Case 3**

```
Input:    leases = [[0, 5], [0, 5], [0, 5]]
Expected: [1, 2, 3]
```

**Case 4**

```
Input:    leases = [[0, 2], [2, 4], [4, 6]]
Expected: [1, 1, 1]
```

**Case 5**

```
Input:    leases = [[3, 5], [0, 2]]
Expected: [1, 1]
```

**Case 6**

```
Input:    leases = [[0, 1], [0, 1], [2, 3]]
Expected: [1, 2, 1]
```

**Case 7**

```
Input:    leases = [[0, 1000000000]]
Expected: [1]
```

**Case 8**

```
Input:    leases = [[0, 3], [0, 3], [1, 2], [4, 6]]
Expected: [1, 2, 3, 1]
```
