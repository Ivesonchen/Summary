# Roadway Segment Speed Query

| Field | Value |
| --- | --- |
| Company | Waymo |
| Difficulty | HARD |
| Topics | SEGMENT_TREE |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/waymo/coding-questions/69c1e00c21f6ab4226964e06/practice?questionId=69c1e01c21f6ab4226964e08 |

## Problem

You are building a simple traffic indicator system for a straight roadway represented as a number line starting at position `0` and extending to the right. Each speed report applies to a **half-open** segment `[start, end)`, meaning it affects every point `p` where `start ≤ p < end`. Multiple speed reports may overlap.
  
Implement a tracker that supports adding a speed report, removing a previously added report, and querying the average speed at a specific point.

Implement the `RoadwaySpeedTracker` class:
- `RoadwaySpeedTracker()`
  Initializes an empty tracker with no speed records.

- `void addRecord(int start, int end, int speed)`
  Adds one speed record for segment `[start, end)`, which affects every point `p` where `start ≤ p < end`, with speed `speed`.

- `void removeRecord(int start, int end, int speed)`
  Removes exactly one previously added record that matches the same `(start, end, speed)`.
  If the same record was added multiple times, each remove operation removes only one copy.

- `double getAverageSpeed(int point)`
  Returns the average speed at `point`, defined as the sum of all speeds from records that cover `point`, divided by the number of records that cover `point`. If no record covers `point`, return `0`.

- **Constraints:**
  - 0 ≤ `start` < `end` ≤ `$$10^9$$`
  - 1 ≤ `speed` ≤ `$$10^4$$`
  - 0 ≤ `point` ≤ `$$10^9$$`
  - The total number of method calls is at most `$$10^5$$`.
  - Each `removeRecord` call is guaranteed to match a record that was previously added and not fully deleted yet.

**Example:**
> **Input:**
> ["RoadwaySpeedTracker", "addRecord", "addRecord", "getAverageSpeed", "getAverageSpeed", "getAverageSpeed", "addRecord", "getAverageSpeed", "removeRecord", "getAverageSpeed"]
> [[], [5, 10, 20], [7, 15, 30], [6], [8], [25], [20, 30, 15], [25], [5, 10, 20], [6]]
>
> **Output:**
> [null, null, null, 20.0, 25.0, 0.0, null, 15.0, null, 0.0]
>
> **Explanation:** 
> - `RoadwaySpeedTracker tracker = new RoadwaySpeedTracker();` 
> - `tracker.addRecord(5, 10, 20);` 
> - `tracker.addRecord(7, 15, 30);` 
> - `tracker.getAverageSpeed(6);` // Returns 20.0. Only the first record covers point 6.
> - `tracker.getAverageSpeed(8);` // Returns 25.0. Two records cover point 8, so the average is (20 + 30) / 2.
> - `tracker.getAverageSpeed(25);` // Returns 0.0. No record covers point 25.
> - `tracker.addRecord(20, 30, 15);` 
> - `tracker.getAverageSpeed(25);` // Returns 15.0. Only the new record covers point 25.
> - `tracker.removeRecord(5, 10, 20);` 
> - `tracker.getAverageSpeed(6);` // Returns 0.0. Point 6 is no longer covered by any record.

## Signature

```java
public void addRecord(int start, int end, int speed)
public void removeRecord(int start, int end, int speed)
public double getAverageSpeed(int point)
```

## Test cases

**Case 1**

```
# RoadwaySpeedTracker
Expected: null
# addRecord
Input:    start = 5
Input:    end = 10
Input:    speed = 20
Expected: null
# addRecord
Input:    start = 7
Input:    end = 15
Input:    speed = 30
Expected: null
# getAverageSpeed
Input:    point = 6
Expected: 20
# getAverageSpeed
Input:    point = 8
Expected: 25
# getAverageSpeed
Input:    point = 25
Expected: 0
# addRecord
Input:    start = 20
Input:    end = 30
Input:    speed = 15
Expected: null
# getAverageSpeed
Input:    point = 25
Expected: 15
# removeRecord
Input:    start = 5
Input:    end = 10
Input:    speed = 20
Expected: null
# getAverageSpeed
Input:    point = 6
Expected: 0
```

**Case 2**

```
# RoadwaySpeedTracker
Expected: null
# addRecord
Input:    start = 0
Input:    end = 5
Input:    speed = 40
Expected: null
# getAverageSpeed
Input:    point = 2
Expected: 40
# addRecord
Input:    start = 2
Input:    end = 4
Input:    speed = 20
Expected: null
# getAverageSpeed
Input:    point = 3
Expected: 30
# removeRecord
Input:    start = 0
Input:    end = 5
Input:    speed = 40
Expected: null
# getAverageSpeed
Input:    point = 3
Expected: 20
# getAverageSpeed
Input:    point = 0
Expected: 0
```

**Case 3**

```
# RoadwaySpeedTracker
Expected: null
# addRecord
Input:    start = 10
Input:    end = 20
Input:    speed = 10
Expected: null
# addRecord
Input:    start = 15
Input:    end = 25
Input:    speed = 30
Expected: null
# getAverageSpeed
Input:    point = 16
Expected: 20
# removeRecord
Input:    start = 10
Input:    end = 20
Input:    speed = 10
Expected: null
# getAverageSpeed
Input:    point = 16
Expected: 30
# addRecord
Input:    start = 12
Input:    end = 18
Input:    speed = 50
Expected: null
# getAverageSpeed
Input:    point = 16
Expected: 40
# getAverageSpeed
Input:    point = 11
Expected: 0
```

**Case 4**

```
# RoadwaySpeedTracker
Expected: null
# getAverageSpeed
Input:    point = 0
Expected: 0
# getAverageSpeed
Input:    point = 1000000000
Expected: 0
# addRecord
Input:    start = 0
Input:    end = 1000000000
Input:    speed = 60
Expected: null
# getAverageSpeed
Input:    point = 0
Expected: 60
# getAverageSpeed
Input:    point = 999999999
Expected: 60
```

**Case 5**

```
# RoadwaySpeedTracker
Expected: null
# addRecord
Input:    start = 3
Input:    end = 8
Input:    speed = 20
Expected: null
# addRecord
Input:    start = 3
Input:    end = 8
Input:    speed = 20
Expected: null
# getAverageSpeed
Input:    point = 4
Expected: 20
# removeRecord
Input:    start = 3
Input:    end = 8
Input:    speed = 20
Expected: null
# getAverageSpeed
Input:    point = 4
Expected: 20
# removeRecord
Input:    start = 3
Input:    end = 8
Input:    speed = 20
Expected: null
# getAverageSpeed
Input:    point = 4
Expected: 0
# addRecord
Input:    start = 3
Input:    end = 8
Input:    speed = 50
Expected: null
# getAverageSpeed
Input:    point = 4
Expected: 50
```
