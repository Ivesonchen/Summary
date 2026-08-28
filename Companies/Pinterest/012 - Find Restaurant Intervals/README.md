# Find Restaurant Intervals

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/6833ebf4c7e9643eccb00bf3/practice?questionId=6833f407c7e9643eccb00bf5 |

## Problem

A restaurant operates daily from a specified opening time (`open`) to closing time (`close`) with a fixed seating capacity (`capacity`). 

Given a list of existing reservations **sorted** by reservation start time, where each reservation is represented as `[<reservation_start>, <reservation_end>, <seats>]` triple, indicating the reservation period and number of seats reserved.

Return all contiguous time intervals with available seat numbers within the restaurant's operating hours chronologically. Your result should be formatted as a list of `[<interval_start>, <interval_end>, <seats>]` triples.

**Constraints:**

* Times are in "HH:MM" 24‑hour format.
* 1 ≤ `capacity` ≤ `$$10^3$$`.
* 0 ≤ `reservations.length` ≤ `$$10^5$$`.

**Example 1:**

> **Input:** open = "08:00", close = "21:00", capacity = 5, reservations = [["09:00","09:30","3"]]
> **Output:** [["08:00","09:00","5"],["09:00","09:30","2"],["09:30","21:00","5"]]
> **Explanation:** All available intervals are as follows:
> - 08:00 - 09:00: no one has arrived ⇒ occupied seats = 0 ⇒ available seats = 5.
> - 09:00 - 09:30: 3 seats reserved ⇒ occupied seats = 3 ⇒ available seats = 5 − 3 = 2.
> - 09:30 - 21:00: reservation ends ⇒ occupied seats = 0 ⇒ available seats = 5.

**Example 2:**

> **Input:** open = "08:00", close = "21:00", capacity = 5, reservations = [["09:00","09:30","3"],["09:15","09:45","2"]]
> **Output:** [["08:00","09:00","5"],["09:00","09:15","2"],["09:15","09:30","0"],["09:30","09:45","3"],["09:45","21:00","5"]]

**Example 3:**

> **Input:** open = "08:00", close = "10:00", capacity = 10, reservations = []
> **Output:** [["08:00","10:00","10"]]

## Signature

```java
public List<List<String>> getAvailableIntervals(String open, String close, int capacity, List<List<String>> reservations)
```

## Test cases

**Case 1**

```
Input:    open = "08:00"
Input:    close = "21:00"
Input:    capacity = 5
Input:    reservations = [["09:00", "09:30", "3"]]
Expected: [["08:00", "09:00", "5"], ["09:00", "09:30", "2"], ["09:30", "21:00", "5"]]
```

**Case 2**

```
Input:    open = "08:00"
Input:    close = "21:00"
Input:    capacity = 5
Input:    reservations = [["09:00", "09:30", "3"], ["09:15", "09:45", "2"]]
Expected: [["08:00", "09:00", "5"], ["09:00", "09:15", "2"], ["09:15", "09:30", "0"], ["09:30", "09:45", "3"], ["09:45", "21:00", "5"]]
```

**Case 3**

```
Input:    open = "08:00"
Input:    close = "10:00"
Input:    capacity = 10
Input:    reservations = []
Expected: [["08:00", "10:00", "10"]]
```

**Case 4**

```
Input:    open = "10:00"
Input:    close = "14:00"
Input:    capacity = 5
Input:    reservations = [["10:00", "11:00", "2"], ["11:00", "12:30", "5"], ["12:30", "14:00", "3"]]
Expected: [["10:00", "11:00", "3"], ["11:00", "12:30", "0"], ["12:30", "14:00", "2"]]
```

**Case 5**

```
Input:    open = "08:00"
Input:    close = "20:00"
Input:    capacity = 10
Input:    reservations = [["08:30", "09:30", "3"], ["09:00", "10:00", "4"], ["09:15", "09:45", "2"], ["11:00", "12:00", "6"]]
Expected: [["08:00", "08:30", "10"], ["08:30", "09:00", "7"], ["09:00", "09:15", "3"], ["09:15", "09:30", "1"], ["09:30", "09:45", "4"], ["09:45", "10:00", "6"], ["10:00", "11:00", "10"], ["11:00", "12:00", "4"], ["12:00", "20:00", "10"]]
```
