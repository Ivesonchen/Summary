# Non-Consecutive Process Scheduling

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | EASY |
| Topics | MATH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68f562c3577eec16d6b9c92b/practice?questionId=68fd382047bea664c0bba31e |

## Problem

*(This question is a variation of the LeetCode question [276. Paint Fence](https://leetcode.com/problems/paint-fence/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are a scheduler for a computing cluster. You need to assign `nProcesses` distinct processes to `nIntervals` available time slots.

A valid schedule must follow one critical rule: no single process can be assigned to two consecutive time slots.

Your task is to calculate the total number of valid scheduling arrangements. Since the answer can be very large, you must return the result **modulo** 10<sup>9</sup> + 7.

**Constraints:**
- 1 ≤ `nIntervals` ≤ 10<sup>9</sup>
- 1 ≤ `nProcesses` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** nProcesses = 2, nIntervals = 3
> **Output:** 2
> **Explanation:** Let the two processes be P1 and P2, the valid schedules are (P1, P2, P1) and (P2, P1, P2).

**Example 2:**
> **Input:** nProcesses = 3, nIntervals = 2
> **Output:** 6

**Example 3:**
> **Input:** nProcesses = 1, nIntervals = 2
> **Output:** 0

## Signature

```java
public int countValidSchedules(int nProcesses, int nIntervals)
```

## Test cases

**Case 1**

```
Input:    nProcesses = 2
Input:    nIntervals = 3
Expected: 2
```

**Case 2**

```
Input:    nProcesses = 3
Input:    nIntervals = 2
Expected: 6
```

**Case 3**

```
Input:    nProcesses = 1
Input:    nIntervals = 2
Expected: 0
```

**Case 4**

```
Input:    nProcesses = 1
Input:    nIntervals = 1
Expected: 1
```

**Case 5**

```
Input:    nProcesses = 5
Input:    nIntervals = 1
Expected: 5
```

**Case 6**

```
Input:    nProcesses = 1000
Input:    nIntervals = 1000
Expected: 74695680
```

**Case 7**

```
Input:    nProcesses = 1000000000
Input:    nIntervals = 1000000000
Expected: 137450696
```

**Case 8**

```
Input:    nProcesses = 1000000007
Input:    nIntervals = 2
Expected: 0
```
