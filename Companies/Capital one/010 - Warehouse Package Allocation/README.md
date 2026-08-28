# Warehouse Package Allocation

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | MEDIUM |
| Topics | ARRAY, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/699926b86e73e4abccc9a375/practice?questionId=699926ca6e73e4abccc9a376 |

## Problem

A logistics company operates a network of fulfillment centers, each with a fixed package-handling capacity. Packages arrive as a stream of daily operations and must be assigned to centers in a round-robin fashion.

You are given `centerCapacity`, an integer array where `centerCapacity[i]` is the **maximum** number of packages center `i` can handle, and `dailyLog`, a string array of operations where each entry is either `"PACKAGE"` (a package needs to be assigned) or `"CLOSURE i"` (center `i` is **permanently** closed).

Packages are assigned in round-robin order starting from center `0`. When assigning a package, skip any center that is closed or already at capacity. If a complete round-robin cycle finds **no** available center (all non-closed centers are full), a **reset** occurs: all non-closed centers have their current load cleared back to `0`, and assignment restarts from center `0`. Closed centers remain closed after a reset.

Return the index of the center that handled the **most** packages in total across all rounds. If multiple centers are tied, return the **largest** such index.

**Constraints:**

- 1 ≤ `centerCapacity.length` ≤ `$$10^4$$`
- 1 ≤ `dailyLog.length` ≤ `$$10^5$$`
- `centerCapacity[i]` ≥ 1
- All `CLOSURE i` entries reference valid indices in range [0, `centerCapacity.length` - 1]
- Each center is closed at most once
- At least one center is never closed

**Example 1:**

> **Input:** centerCapacity = [1, 2, 1, 2, 1], dailyLog = ["PACKAGE", "PACKAGE", "CLOSURE 2", "PACKAGE", "CLOSURE 3", "PACKAGE", "PACKAGE"]
> **Output:** 1
> **Explanation:**
>
> - The first two packages are assigned to centers 0 and 1. Center 2 is then permanently closed.
> - The next package goes to center 3 (center 2 is skipped). Center 3 is then permanently closed.
> - The next package goes to center 4. For the final package, center 0 is full (1/1), so it is skipped; center 1 still has room (1/2) and receives the package.
> - Final totals: center 0 → 1, center 1 → 2, center 4 → 1. The maximum is 2 at index 1.

**Example 2:**

> **Input:** centerCapacity = [3], dailyLog = ["PACKAGE", "PACKAGE", "PACKAGE"]
> **Output:** 0

**Example 3:**

> **Input:** centerCapacity = [1, 1], dailyLog = ["PACKAGE", "PACKAGE", "PACKAGE"]
> **Output:** 0

## Signature

```java
public int findBusiestCenter(int[] centerCapacity, String[] dailyLog)
```

## Test cases

**Case 1**

```
Input:    centerCapacity = [1, 2, 1, 2, 1]
Input:    dailyLog = ["PACKAGE", "PACKAGE", "CLOSURE 2", "PACKAGE", "CLOSURE 3", "PACKAGE", "PACKAGE"]
Expected: 1
```

**Case 2**

```
Input:    centerCapacity = [3]
Input:    dailyLog = ["PACKAGE", "PACKAGE", "PACKAGE"]
Expected: 0
```

**Case 3**

```
Input:    centerCapacity = [1, 1]
Input:    dailyLog = ["PACKAGE", "PACKAGE", "PACKAGE"]
Expected: 0
```

**Case 4**

```
Input:    centerCapacity = [2, 2, 2]
Input:    dailyLog = ["CLOSURE 0", "CLOSURE 1", "PACKAGE", "PACKAGE"]
Expected: 2
```

**Case 5**

```
Input:    centerCapacity = [2, 2]
Input:    dailyLog = ["PACKAGE", "PACKAGE"]
Expected: 1
```

**Case 6**

```
Input:    centerCapacity = [1, 1, 1]
Input:    dailyLog = ["PACKAGE", "PACKAGE", "PACKAGE", "CLOSURE 0", "PACKAGE"]
Expected: 1
```

**Case 7**

```
Input:    centerCapacity = [5, 5, 5]
Input:    dailyLog = ["CLOSURE 0", "CLOSURE 2", "PACKAGE", "PACKAGE", "PACKAGE"]
Expected: 1
```

**Case 8**

```
Input:    centerCapacity = [1, 1]
Input:    dailyLog = ["PACKAGE", "PACKAGE", "CLOSURE 0", "PACKAGE", "PACKAGE"]
Expected: 1
```
