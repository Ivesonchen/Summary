# Design Squirrel Nut Tracker

| Field | Value |
| --- | --- |
| Company | Optiver |
| Difficulty | HARD |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/optiver/coding-questions/696bebbc6b040fa4d120bb79/practice?questionId=696bebd76b040fa4d120bb7a |

## Problem

Researchers are observing squirrels that hide nuts in underground storage locations and later retrieve them. You need to implement a tracker `SquirrelResearch` to simulate these actions.

The system manages a set of **storage locations**. Each location consists of multiple **levels**, indexed from `0` (deepest) upward. The capacity of each level follows the [Fibonacci sequence](https://en.wikipedia.org/wiki/Fibonacci_sequence) (`0, 1, 1, 2, 3, ...`) starting from the 3rd value:
- Level 0 (deepest): capacity 1
- Level 1: capacity 2
- Level 2: capacity 3
- Level 3: capacity 5
- Level 4: capacity 8
- ... and so on

Implement the `SquirrelResearch` class:

- `SquirrelResearch(List<String> locationIds, List<Integer> locationLevels)`
  Initializes the system with the given locations.
  - `locationIds` is a list of strings representing the IDs of the locations.
  - `locationLevels` is a list of integers where `locationLevels[i]` is the number of levels for `locationIds[i]`.

- `boolean HideNut(double timestamp, String locationId, String nutId, double nutWeight, double timeToExpire)`   Attempts to store a nut in the specified location. Returns `true` if successful, or `false` otherwise.
  - Locations are filled from the **deepest** level upward. A higher level is used only when all deeper levels are full.
  - Fails to store if:
    - The location ID is invalid or the location is completely full.
    - `nutId` already exists.
  - A nut expires strictly after `timestamp + timeToExpire`.

- `List<String> RetrieveNuts(double timestamp, String locationId, int maxCapacity)`  Retrieves up to `maxCapacity` nuts from a location,  and returns a list of retrieved `nutIds`  by following the rules below:
  - Nuts are retrieved starting from the **topmost non-empty level**.
  - Within a level, retrieve the **heaviest** nut first. Break ties with the lexicographically smaller `nutId`.
  - **50% Rule**: If the current topmost level is **strictly less than 50% full**, the squirrel can peek at the next lower level. If the lower level contains a nut **heavier** than the best nut in the topmost level, the squirrel retrieves from the lower level instead.
  - **Falling Nut Rule**: If a nut is removed from a level that is **not** the current topmost non-empty level (due to the 50% rule), the **lightest** nut from the level immediately above falls down to fill the empty slot.
  - Expired nuts are discarded immediately upon retrieval attempt and do not count toward `maxCapacity`.

**Constraints:**
- 1 ≤ `levels` < 32
- 1 ≤ `locations.length` < `$$2^{20}$$`
- All timestamps are floating-point and strictly increasing.
- 0 < `nutWeight` < 20

**Example 1:**
> **Input:**
> ["SquirrelResearch", "HideNut", "HideNut", "HideNut", "HideNut", "HideNut", "HideNut", "HideNut", "HideNut", "RetrieveNuts", "RetrieveNuts"]
> [[["locB"], [4]], [10, "locB", "n1", 10.0, 999], [10, "locB", "n2", 10.0, 999], [10, "locB", "n3", 10.0, 999], [10, "locB", "n4", 10.0, 999], [10, "locB", "n5", 10.0, 999], [10, "locB", "n6", 10.0, 999], [10, "locB", "n7", 2.0, 999], [10, "locB", "n8", 20.0, 5], [20, "locB", 1], [20, "locB", 1]]
>
> **Output:**
> [null, true, true, true, true, true, true, true, true, ["n4"], ["n5"]]
>
> **Explanation:**
> - `SquirrelResearch tracker = new SquirrelResearch(["locB"], [4]);` // Returns null. Initializes locB with 4 levels (capacities 1, 2, 3, 5).
> - `tracker.HideNut(10, "locB", "n1", 10.0, 999);` // Returns true. Fills Level 0 (full).
> - `tracker.HideNut(10, "locB", "n2", 10.0, 999);` // Returns true. Fills Level 1.
> - `tracker.HideNut(10, "locB", "n3", 10.0, 999);` // Returns true. Fills Level 1 (full).
> - `tracker.HideNut(10, "locB", "n4", 10.0, 999);` // Returns true. Fills Level 2.
> - `tracker.HideNut(10, "locB", "n5", 10.0, 999);` // Returns true. Fills Level 2.
> - `tracker.HideNut(10, "locB", "n6", 10.0, 999);` // Returns true. Fills Level 2 (full).
> - `tracker.HideNut(10, "locB", "n7", 2.0, 999);` // Returns true. Fills Level 3.
> - `tracker.HideNut(10, "locB", "n8", 20.0, 5);` // Returns true. Fills Level 3. "n8" expires at timestamp 15.
> - `tracker.RetrieveNuts(20, "locB", 1);` // Returns ["n4"]. "n8" (best in top level) is expired and discarded. Then Level 3 has only "n7". 50% rule applies (1 < 2.5), so we peek Level 2. Since "n4" (10g) > "n7" (2g), so "n4" is retrieved. And "n7" falls to Level 2.
> - `tracker.RetrieveNuts(20, "locB", 1);` // Returns ["n5"].  Level 2 contains "n5", "n6", "n7". "n5" is the heaviest/lexicographically first.

## Signature

```java
public boolean HideNut(double timestamp, String locationId, String nutId, double nutWeight, double timeToExpire)
public List<String> RetrieveNuts(double timestamp, String locationId, int maxCapacity)
```

## Test cases

**Case 1**

```
# SquirrelResearch
Input:    arg0 = ["locB"]
Input:    arg1 = [4]
Expected: null
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n1"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n2"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n3"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n4"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n5"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n6"
Input:    nutWeight = 10
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n7"
Input:    nutWeight = 2
Input:    timeToExpire = 999
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locB"
Input:    nutId = "n8"
Input:    nutWeight = 20
Input:    timeToExpire = 5
Expected: true
# RetrieveNuts
Input:    timestamp = 20
Input:    locationId = "locB"
Input:    maxCapacity = 1
Expected: ["n4"]
# RetrieveNuts
Input:    timestamp = 20
Input:    locationId = "locB"
Input:    maxCapacity = 1
Expected: ["n5"]
```

**Case 2**

```
# SquirrelResearch
Input:    arg0 = ["locA"]
Input:    arg1 = [3]
Expected: null
# HideNut
Input:    timestamp = 100
Input:    locationId = "locA"
Input:    nutId = "n1"
Input:    nutWeight = 10
Input:    timeToExpire = 1000
Expected: true
# HideNut
Input:    timestamp = 101
Input:    locationId = "locA"
Input:    nutId = "n2"
Input:    nutWeight = 20
Input:    timeToExpire = 1000
Expected: true
# HideNut
Input:    timestamp = 102
Input:    locationId = "locA"
Input:    nutId = "n3"
Input:    nutWeight = 15
Input:    timeToExpire = 1000
Expected: true
# RetrieveNuts
Input:    timestamp = 200
Input:    locationId = "locA"
Input:    maxCapacity = 1
Expected: ["n2"]
```

**Case 3**

```
# SquirrelResearch
Input:    arg0 = ["locC"]
Input:    arg1 = [2]
Expected: null
# HideNut
Input:    timestamp = 100
Input:    locationId = "locC"
Input:    nutId = "n1"
Input:    nutWeight = 10
Input:    timeToExpire = 50
Expected: true
# RetrieveNuts
Input:    timestamp = 151
Input:    locationId = "locC"
Input:    maxCapacity = 1
Expected: []
```

**Case 4**

```
# SquirrelResearch
Input:    arg0 = ["locD"]
Input:    arg1 = [2]
Expected: null
# HideNut
Input:    timestamp = 10
Input:    locationId = "locD"
Input:    nutId = "nA"
Input:    nutWeight = 10
Input:    timeToExpire = 100
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locD"
Input:    nutId = "nC"
Input:    nutWeight = 20
Input:    timeToExpire = 100
Expected: true
# HideNut
Input:    timestamp = 10
Input:    locationId = "locD"
Input:    nutId = "nB"
Input:    nutWeight = 20
Input:    timeToExpire = 100
Expected: true
# RetrieveNuts
Input:    timestamp = 20
Input:    locationId = "locD"
Input:    maxCapacity = 1
Expected: ["nB"]
```

**Case 5**

```
# SquirrelResearch
Input:    arg0 = ["locE"]
Input:    arg1 = [3]
Expected: null
# HideNut
Input:    timestamp = 0
Input:    locationId = "locE"
Input:    nutId = "n1"
Input:    nutWeight = 10
Input:    timeToExpire = 100
Expected: true
# HideNut
Input:    timestamp = 0
Input:    locationId = "locE"
Input:    nutId = "n2"
Input:    nutWeight = 20
Input:    timeToExpire = 100
Expected: true
# HideNut
Input:    timestamp = 0
Input:    locationId = "locE"
Input:    nutId = "n3"
Input:    nutWeight = 20
Input:    timeToExpire = 100
Expected: true
# HideNut
Input:    timestamp = 0
Input:    locationId = "locE"
Input:    nutId = "n4"
Input:    nutWeight = 1
Input:    timeToExpire = 100
Expected: true
# RetrieveNuts
Input:    timestamp = 10
Input:    locationId = "locE"
Input:    maxCapacity = 1
Expected: ["n2"]
# RetrieveNuts
Input:    timestamp = 10
Input:    locationId = "locE"
Input:    maxCapacity = 1
Expected: ["n3"]
```
