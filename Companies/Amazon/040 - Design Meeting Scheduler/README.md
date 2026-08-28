# Design Meeting Scheduler

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, BINARY_SEARCH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67881198e20f8f324213c29d/practice?questionId=678811c9e20f8f324213c29e |

## Problem

Design a meeting room scheduler for a predefined set of meeting rooms identified by their **unique** room IDs (e.g., ["roomA", "roomB", ...]). 

Implement the `MeetingScheduler` class:

- `MeetingScheduler(List<String> roomList)` Initializes the scheduler system with the given list of room IDs.
  
- `String schedule(int start, int end)` Schedule a meeting in one of the available rooms between the `start` and `end` time. 
  - If multiple rooms are available, assign the room with the **lexicographically smallest** room ID.
  - If no rooms are available for the specified time slot, return an empty string.

**Constraints:**
- The number of rooms will be between 1 and 10<sup>4</sup>.
- `start` and `end`  times are integers where 0 ≤ `start` < `end` ≤ 10<sup>9</sup>.
- The number of `schedule` calls will not exceed 10<sup>5</sup>.

**Example 1:**
> **Input:** 
["MeetingScheduler", "schedule", "schedule", "schedule", "schedule", "schedule", "schedule"]
[["roomB", "roomA", "roomC"], [1, 5], [1, 5], [2, 6], [2, 3], [5, 10], [8, 10]]
>
> **Output:**
> [null ,"roomA", "roomB", "roomC", "", "roomA", "roomB"]
>
> **Explanation:** 
> - `MeetingScheduler scheduler = new MeetingScheduler(rooms)` // Initialize with rooms ["roomB", "roomA", "roomC"].
> - `scheduler.schedule(1, 5)` // Return "roomA", because "roomA" is available and alphabetically first.  
> - `scheduler.schedule(1, 5)` // Return "roomB".
> - `scheduler.schedule(2, 6)` // Return "roomC".
> - `scheduler.schedule(2, 3)` // Return "", since no rooms are available.
> - `scheduler.schedule(5, 10)` // Return "roomA" as its previous meeting has ended, making it available again.
> - `scheduler.schedule(8, 10)`  // Return "roomB".

**Example 2:**
> **Input:** 
["MeetingScheduler", "schedule", "schedule", "schedule", "schedule"]
[["roomA"], [1, 5], [1, 5], [5, 10], [2, 6]]  
**Output:** 
[null, "roomA", "",  "roomA", ""]

**Example 3:**
> **Input:** 
["MeetingScheduler", "schedule", "schedule", "schedule", "schedule", "schedule", "schedule"]
[["roomA", "roomB"], [1, 3], [2, 4], [3, 5], [1, 2], [4, 6], [8, 10]]  
**Output:**
[null, "roomA", "roomB", "roomA", "roomB", "roomB", "roomA"]

## Signature

```java
public String schedule(int start, int end)
```

## Test cases

**Case 1**

```
# MeetingScheduler
Input:    arg0 = ["roomB", "roomA", "roomC"]
Expected: null
# schedule
Input:    start = 1
Input:    end = 5
Expected: "roomA"
# schedule
Input:    start = 1
Input:    end = 5
Expected: "roomB"
# schedule
Input:    start = 2
Input:    end = 6
Expected: "roomC"
# schedule
Input:    start = 2
Input:    end = 3
Expected: ""
# schedule
Input:    start = 5
Input:    end = 10
Expected: "roomA"
# schedule
Input:    start = 8
Input:    end = 10
Expected: "roomB"
```

**Case 2**

```
# MeetingScheduler
Input:    arg0 = ["roomA"]
Expected: null
# schedule
Input:    start = 1
Input:    end = 5
Expected: "roomA"
# schedule
Input:    start = 1
Input:    end = 5
Expected: ""
# schedule
Input:    start = 5
Input:    end = 10
Expected: "roomA"
# schedule
Input:    start = 2
Input:    end = 6
Expected: ""
```

**Case 3**

```
# MeetingScheduler
Input:    arg0 = ["roomA", "roomB"]
Expected: null
# schedule
Input:    start = 1
Input:    end = 3
Expected: "roomA"
# schedule
Input:    start = 2
Input:    end = 4
Expected: "roomB"
# schedule
Input:    start = 3
Input:    end = 5
Expected: "roomA"
# schedule
Input:    start = 1
Input:    end = 2
Expected: "roomB"
# schedule
Input:    start = 4
Input:    end = 6
Expected: "roomB"
# schedule
Input:    start = 8
Input:    end = 10
Expected: "roomA"
```
