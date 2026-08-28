# Find Earliest Available Meeting Slot

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | STRING, ARRAY |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68f5628e577eec16d6b9c92a/practice?questionId=68fd342247bea664c0bba313 |

## Problem

*(This question is a variation of the LeetCode question [759. Employee Free Time](https://leetcode.com/problems/employee-free-time/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are building a meeting scheduler. You are given an array of strings, `events`, and an integer `k` representing a required meeting duration in minutes. Each string in `events` represents a person's busy schedule in the format `"<person_name> <action> <start_time> <end_time>"`.

Your goal is to find the **earliest** possible time slot of **at least** `k` minutes within a single day (from `"00:00"` to `"23:59"`) when all unique individuals are available. The busy period defined by `<start_time>` and `<end_time>` is inclusive.

Return the start time of this slot in `"HH:MM"` format. If no such time slot exists, return `""`.

**Constraints:**
- 1 ≤ `events.length` ≤ 1000
- 1 ≤ `k` ≤ 1440
- Time strings are valid and in the `"HH:MM"` format.
- For any given event, `start_time` will be less than or equal to `end_time`.

**Example 1:**
> **Input:** events = ["John Lunch 10:00 11:00", "Jane Work 12:00 13:00"], k = 30
> **Output:** "00:00"
> **Explanation:** John is busy from 10:00 to 11:00, and Jane is busy from 12:00 to 13:00. The earliest time slot where both are free for at least 30 minutes is at the start of the day.

**Example 2:**
> **Input:** events = ["A Task 00:00 08:59", "B Meeting 11:01 23:59"], k = 60
> **Output:** "09:00"

**Example 3:**
> **Input:** events = ["Peter OnCall 00:00 12:00", "Mary Standup 12:01 23:59"], k = 1
> **Output:** ""

## Signature

```java
public String findEarliestSlot(String[] events, int k)
```

## Test cases

**Case 1**

```
Input:    events = ["John Lunch 10:00 11:00", "Jane Work 12:00 13:00"]
Input:    k = 30
Expected: "00:00"
```

**Case 2**

```
Input:    events = ["A Task 00:00 08:59", "B Meeting 11:01 23:59"]
Input:    k = 60
Expected: "09:00"
```

**Case 3**

```
Input:    events = ["Peter OnCall 00:00 12:00", "Mary Standup 12:01 23:59"]
Input:    k = 1
Expected: ""
```

**Case 4**

```
Input:    events = ["A Task 08:00 09:00", "B Meeting 08:30 09:30", "C Review 09:15 10:00", "D Lunch 12:00 13:00"]
Input:    k = 120
Expected: "00:00"
```

**Case 5**

```
Input:    events = ["Alice Work 09:00 10:30", "Bob Project 10:00 11:00"]
Input:    k = 60
Expected: "00:00"
```

**Case 6**

```
Input:    events = ["A AllDay 00:00 22:59"]
Input:    k = 60
Expected: "23:00"
```

**Case 7**

```
Input:    events = ["Admin FullDayBlock 00:00 23:59"]
Input:    k = 1
Expected: ""
```

**Case 8**

```
Input:    events = ["Alice Morning 00:00 05:00", "Bob EarlyShift 00:00 06:00", "Charlie Brief 07:00 08:00", "David Meeting 10:00 11:00", "Eve Lunch 12:00 13:00"]
Input:    k = 60
Expected: "08:01"
```

**Case 9**

```
Input:    events = ["Person1 Block1 00:00 02:00", "Person2 Block2 01:00 03:00", "Person3 Block3 04:00 05:00", "Person4 Block4 06:00 07:00", "Person5 Block5 09:00 10:00", "Person6 Block6 11:00 12:00"]
Input:    k = 90
Expected: "07:01"
```
